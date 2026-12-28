package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import com.mojang.blaze3d.platform.NativeImage;
import com.perigrine3.createcybernetics.CreateCybernetics;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RenderFrameEvent;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.BitSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.perigrine3.styleoversubstance.styleoversubstance.client.skin.SkinModifier.OverlayPart.*;

@EventBusSubscriber(modid = Styleoversubstance.MODID, value = Dist.CLIENT)
public final class ClothingPixelMask {
    private static final int SKIN_SIZE = 64;
    private static final int CACHE_LIMIT = 128;
    private static final Map<ResourceLocation, int[]> CLOTHING_ALPHA = new HashMap<>();
    private static final Map<MaskedTexture, ResourceLocation> MASKED_TEXTURES = new LinkedHashMap<>(16, 0.75F, true);
    private static final ArrayDeque<ResourceLocation> FREE_TEXTURE_IDS = new ArrayDeque<>();
    private static final Map<ResourceLocation, ResourceLocation> TANK_TOP_DECALS = new HashMap<>();
    private static int nextTextureId;

    // The inner and outer cubes use matching unfolded faces at different atlas offsets.
    private static final SkinRegion[] REGIONS = {
            new SkinRegion(HEAD, HAT, PlayerModelPart.HAT, 0, 0, 32, 0, 8, 8, 8),
            new SkinRegion(BODY, JACKET, PlayerModelPart.JACKET, 16, 16, 16, 32, 8, 12, 4),
            new SkinRegion(RIGHT_ARM, RIGHT_SLEEVE, PlayerModelPart.RIGHT_SLEEVE, 40, 16, 40, 32, 4, 12, 4),
            new SkinRegion(LEFT_ARM, LEFT_SLEEVE, PlayerModelPart.LEFT_SLEEVE, 32, 48, 48, 48, 4, 12, 4),
            new SkinRegion(RIGHT_LEG, RIGHT_PANTS, PlayerModelPart.RIGHT_PANTS_LEG, 0, 16, 0, 32, 4, 12, 4),
            new SkinRegion(LEFT_LEG, LEFT_PANTS, PlayerModelPart.LEFT_PANTS_LEG, 16, 48, 0, 48, 4, 12, 4)
    };

    private ClothingPixelMask() {}

    public static BitSet forPlayer(AbstractClientPlayer player, PlayerSkin.Model model) {
        return forPlayer(player, model, SkinModifierManager.getPlayerSkinState(player));
    }

    public static BitSet forPlayer(AbstractClientPlayer player, PlayerSkin.Model model, SkinModifierState state) {
        return state == null ? new BitSet() : buildCoverage(player, model, state.getModifiers(), List.of(), false);
    }

    private static BitSet forJacketCoverage(LivingEntity player, PlayerSkin.Model model, SkinModifierState state) {
        return buildCoverage(player, model, state.getJacketModifiers(), state.getJacketHighlights(), false);
    }

    private static BitSet forPants(LivingEntity player, PlayerSkin.Model model, SkinModifierState state) {
        return buildCoverage(player, model, state.getPantsCoveringModifiers(), state.getJacketHighlights(), false);
    }

    static final class LayerMasks {
        private final LivingEntity player;
        private final PlayerSkin.Model model;
        private final SkinModifierState state;
        private BitSet bodysuit;
        private BitSet pants;
        private BitSet jacket;
        private BitSet vest;
        private BitSet tie;
        private BitSet bracelets;
        private BitSet overJacketBracelets;

        LayerMasks(LivingEntity player, PlayerSkin.Model model, SkinModifierState state) {
            this.player = player;
            this.model = model;
            this.state = state;
        }

        ResourceLocation texture(SkinModifier modifier) {
            ResourceLocation texture = modifier.getTexture(model);
            if (modifier instanceof GloveSkinModifier) {
                if (bracelets == null) {
                    var layers = state.getModifiers().stream()
                            .filter(BraceletSkinModifier.class::isInstance)
                            .toList();
                    bracelets = buildCoverage(player, model, layers, List.of(), false);
                }
                return mask(texture, bracelets);
            }
            if (modifier instanceof BodysuitSkinModifier) {
                if (bodysuit == null) bodysuit = bodysuitCoverage();
                return mask(texture, bodysuit);
            }
            if (state.isNecklaceModifier(modifier)
                    || modifier instanceof BraceletSkinModifier bracelet && !bracelet.overJacket()) {
                if (jacket == null) jacket = forJacketCoverage(player, model, state);
                if (state.getTieModifiers().contains(modifier) && state.getVestTieMask() != null) {
                    if (tie == null) {
                        tie = (BitSet) jacket.clone();
                        tie.or(vestCoverage());
                    }
                    return mask(texture, tie);
                }
                return mask(texture, jacket);
            }
            if (state.isPantsModifier(modifier)) {
                if (pants == null) pants = forPants(player, model, state);
                return mask(texture, pants);
            }
            return state.getJacketModifiers().contains(modifier) ? mask(texture, overJacketBracelets()) : texture;
        }

        ResourceLocation texture(SkinHighlight highlight) {
            ResourceLocation texture = highlight.getTexture(model);
            return state.getJacketHighlights().contains(highlight) ? mask(texture, overJacketBracelets()) : texture;
        }

        private BitSet vestCoverage() {
            if (vest == null) {
                vest = buildCoverage(player, model, List.of(state.getVestTieMask()), List.of(), false);
            }
            return vest;
        }

        private BitSet bodysuitCoverage() {
            var ties = state.getTieModifiers();
            if (ties.isEmpty() || state.getVestTieMask() == null) {
                return buildCoverage(player, model, state.getModifiers(), state.getHighlights(), true);
            }

            // Tie pixels hidden by the vest must not cut holes in the shirt or vest layers.
            var otherModifiers = state.getModifiers().stream().filter(modifier -> !ties.contains(modifier)).toList();
            var covered = buildCoverage(player, model, otherModifiers, state.getHighlights(), true);
            var visibleTie = buildCoverage(player, model, ties, List.of(), false);
            visibleTie.andNot(vestCoverage());
            covered.or(visibleTie);
            return covered;
        }

        private BitSet overJacketBracelets() {
            if (overJacketBracelets == null) {
                List<SkinModifier> bracelets = state.getModifiers().stream()
                        .filter(modifier -> modifier instanceof BraceletSkinModifier bracelet && bracelet.overJacket())
                        .toList();
                overJacketBracelets = buildCoverage(player, model, bracelets, List.of(), false);
            }
            return overJacketBracelets;
        }
    }

    private static BitSet buildCoverage(LivingEntity player, PlayerSkin.Model model,
                                        List<SkinModifier> modifiers, List<SkinHighlight> highlights,
                                        boolean excludeBodysuits) {
        BitSet covered = new BitSet();

        for (SkinModifier modifier : modifiers) {
            if (modifier == null || modifier instanceof PlasticCasingSkinModifier
                    || (excludeBodysuits && modifier instanceof BodysuitSkinModifier)) continue;

            int opacity = modifier.getColor() >>> 24;
            if (opacity < 26) continue;
            ResourceLocation texture = modifier.getTexture(model);
            int[] alpha = CLOTHING_ALPHA.computeIfAbsent(texture, ClothingPixelMask::readClothingAlpha);
            if (alpha.length == 0) continue;

            for (SkinRegion region : REGIONS) {
                boolean inner = modifier.rendersOverlayPart(region.inner());
                boolean outer = modifier.rendersOverlayPart(region.outer())
                        && (!(player instanceof Player wearer) || SkinVanillaWearVisibility.isModelPartShownNow(wearer, region.wearPart()));
                if (inner || outer) {
                    region.addCoverage(covered, alpha, opacity, inner, outer, model);
                }
            }
        }
        for (SkinHighlight highlight : highlights) {
            int opacity = highlight.isEmissive() && !highlight.tintOnEmissive() ? 255 : highlight.getColor() >>> 24;
            int[] alpha = CLOTHING_ALPHA.computeIfAbsent(highlight.getTexture(model), ClothingPixelMask::readClothingAlpha);
            if (alpha.length == 0 || opacity < 26) continue;

            for (SkinRegion region : REGIONS) {
                boolean outer = (!(player instanceof Player wearer) || SkinVanillaWearVisibility.isModelPartShownNow(wearer, region.wearPart()));
                region.addCoverage(covered, alpha, opacity, true, outer, model);
            }
        }
        return covered;
    }

    public static ResourceLocation apply(ResourceLocation source, BitSet covered) {
        return source.getNamespace().equals(CreateCybernetics.MODID) ? mask(source, covered) : source;
    }

    public static ResourceLocation mask(ResourceLocation source, BitSet covered) {
        if (covered.isEmpty()) return source;

        var texture = Minecraft.getInstance().getTextureManager().getTexture(source, null);
        if (texture instanceof DynamicTexture dynamic && dynamic.getPixels() != null) {
            NativeImage pixels = dynamic.getPixels();
            var key = new MaskedTexture(source, covered, visiblePixelsHash(pixels, covered));
            return MASKED_TEXTURES.computeIfAbsent(key, entry -> createMaskedTexture(entry, pixels));
        }

        MaskedTexture key = new MaskedTexture(source, covered, 0);
        return MASKED_TEXTURES.computeIfAbsent(key, ClothingPixelMask::createMaskedTexture);
    }

    private static int[] readClothingAlpha(ResourceLocation texture) {
        try (NativeImage image = readTexture(texture)) {
            return clothingAlpha(image);
        } catch (IOException ignored) {
            return new int[0];
        }
    }

    static ResourceLocation tankTopDecal(ResourceLocation decal) {
        return TANK_TOP_DECALS.computeIfAbsent(decal, source -> {
            try (NativeImage image = readTexture(source)) {
                // Shift before masking so coverage and rendering use the same pixels.
                int offset = 2 * image.getHeight() / SKIN_SIZE;
                for (int y = image.getHeight() - 1; y >= 0; y--) {
                    for (int x = 0; x < image.getWidth(); x++) {
                        image.setPixelRGBA(x, y, y < offset ? 0 : image.getPixelRGBA(x, y - offset));
                    }
                }
                ResourceLocation id = source.withPrefix("tank_top/");
                CLOTHING_ALPHA.put(id, clothingAlpha(image));
                NativeImage pixels = new NativeImage(image.getWidth(), image.getHeight(), false);
                pixels.copyFrom(image);
                Minecraft.getInstance().getTextureManager().register(id, new DynamicTexture(pixels));
                return id;
            } catch (IOException ignored) {
                return source;
            }
        });
    }

    private static int[] clothingAlpha(NativeImage image) {
        int[] alpha = new int[SKIN_SIZE * SKIN_SIZE];
        for (int y = 0; y < SKIN_SIZE; y++) {
            for (int x = 0; x < SKIN_SIZE; x++) {
                int sourceX = (2 * x + 1) * image.getWidth() / (2 * SKIN_SIZE);
                int sourceY = (2 * y + 1) * image.getHeight() / (2 * SKIN_SIZE);
                alpha[index(x, y)] = image.getPixelRGBA(sourceX, sourceY) >>> 24;
            }
        }
        return alpha;
    }

    private static ResourceLocation createMaskedTexture(MaskedTexture key) {
        try (NativeImage source = readTexture(key.source())) {
            return createMaskedTexture(key, source);
        } catch (IOException ignored) {
            return key.source();
        }
    }

    private static ResourceLocation createMaskedTexture(MaskedTexture key, NativeImage source) {
        int width = source.getWidth();
        int height = source.getHeight();
        NativeImage pixels = null;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (isCovered(key.covered(), source, x, y) && (key.visibleHash() != 0 || source.getPixelRGBA(x, y) >>> 24 != 0)) {
                    if (pixels == null) {
                        pixels = new NativeImage(width, height, false);
                        pixels.copyFrom(source);
                    }
                    pixels.setPixelRGBA(x, y, 0);
                }
            }
        }
        if (pixels == null) return key.source();

        ResourceLocation id = FREE_TEXTURE_IDS.pollFirst();
        if (id == null) id = ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID,
                "masked_skin/" + nextTextureId++);
        Minecraft.getInstance().getTextureManager().register(id, new DynamicTexture(pixels));
        return id;
    }

    private static long visiblePixelsHash(NativeImage image, BitSet covered) {
        long hash = 31L * image.getWidth() + image.getHeight();
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                hash = 31 * hash + (isCovered(covered, image, x, y) ? 0 : image.getPixelRGBA(x, y));
            }
        }
        return hash == 0 ? 1 : hash;
    }

    private static boolean isCovered(BitSet covered, NativeImage image, int x, int y) {
        return covered.get(index(x * SKIN_SIZE / image.getWidth(), y * SKIN_SIZE / image.getHeight()));
    }

    private static NativeImage readTexture(ResourceLocation texture) throws IOException {
        try (var stream = Minecraft.getInstance().getResourceManager().open(texture)) {
            return NativeImage.read(stream);
        }
    }

    @SubscribeEvent
    public static void registerReloadListener(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener((ResourceManagerReloadListener) manager -> {
            TANK_TOP_DECALS.forEach((source, id) -> {
                if (!source.equals(id)) Minecraft.getInstance().getTextureManager().release(id);
            });
            TANK_TOP_DECALS.clear();
            CLOTHING_ALPHA.clear();
            MASKED_TEXTURES.forEach(ClothingPixelMask::release);
            MASKED_TEXTURES.clear();
        });
    }

    @SubscribeEvent
    public static void trimTextureCache(RenderFrameEvent.Post event) {
        // Wait until the frame's buffered draws have finished before recycling texture IDs.
        var entries = MASKED_TEXTURES.entrySet().iterator();
        while (MASKED_TEXTURES.size() > CACHE_LIMIT) {
            var entry = entries.next();
            release(entry.getKey(), entry.getValue());
            entries.remove();
        }
    }

    private static void release(MaskedTexture key, ResourceLocation id) {
        if (key.source().equals(id)) return;
        Minecraft.getInstance().getTextureManager().release(id);
        FREE_TEXTURE_IDS.addLast(id);
    }

    private static int index(int x, int y) {
        return y * SKIN_SIZE + x;
    }

    private record MaskedTexture(ResourceLocation source, BitSet covered, long visibleHash) {}

    private record SkinRegion(SkinModifier.OverlayPart inner, SkinModifier.OverlayPart outer, PlayerModelPart wearPart,
                              int innerX, int innerY, int outerX, int outerY, int width, int height, int depth) {
        void addCoverage(BitSet covered, int[] alpha, int opacity, boolean useInner, boolean useOuter,
                         PlayerSkin.Model model) {
            int faceWidth = model == PlayerSkin.Model.SLIM
                    && (inner == LEFT_ARM || inner == RIGHT_ARM) ? 3 : width;
            for (int y = 0; y < depth + height; y++) {
                int startX = y < depth ? depth : 0;
                int endX = 2 * faceWidth + (y < depth ? depth : 2 * depth);
                for (int x = startX; x < endX; x++) {
                    int innerIndex = index(innerX + x, innerY + y);
                    int outerIndex = index(outerX + x, outerY + y);
                    if ((useInner && alpha[innerIndex] * opacity >= 26 * 255)
                            || (useOuter && alpha[outerIndex] * opacity >= 26 * 255)) {
                        covered.set(innerIndex);
                        covered.set(outerIndex);
                    }
                }
            }
        }
    }
}

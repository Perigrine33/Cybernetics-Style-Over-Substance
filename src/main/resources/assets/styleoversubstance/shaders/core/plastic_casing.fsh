#version 150

uniform sampler2D Sampler0;
uniform float FogStart;
uniform float FogEnd;

in vec2 skinUV;
in vec3 viewPosition;
in vec3 viewNormal;
in vec3 lightColor;
in float vertexDistance;

out vec4 fragColor;

void main() {
    float skinAlpha = texture(Sampler0, skinUV).a;
    if (skinAlpha < 0.1) {
        discard;
    }

    vec3 normal = normalize(viewNormal);
    vec3 viewDirection = normalize(-viewPosition);
    vec3 lightDirection = normalize(vec3(-0.35, 0.65, 0.7));
    vec3 halfDirection = normalize(lightDirection + viewDirection);
    float reflection = pow(max(dot(normal, halfDirection), 0.0), 14.0);
    float fogFade = 1.0 - smoothstep(FogStart, FogEnd, vertexDistance);
    fragColor = vec4(lightColor, 0.45 * reflection * fogFade * skinAlpha);
}

#version 150

#moj_import <fog.glsl>

in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV2;
in vec3 Normal;

uniform sampler2D Sampler2;
uniform mat4 ModelViewMat;
uniform mat4 ProjMat;
uniform int FogShape;

out vec2 skinUV;
out vec3 viewPosition;
out vec3 viewNormal;
out vec3 lightColor;
out float vertexDistance;

void main() {
    vec4 position = ModelViewMat * vec4(Position, 1.0);
    gl_Position = ProjMat * position;
    skinUV = UV0;
    viewPosition = position.xyz;
    viewNormal = mat3(ModelViewMat) * Normal;
    lightColor = texelFetch(Sampler2, UV2 / 16, 0).rgb * Color.rgb;
    vertexDistance = fog_distance(Position, FogShape);
}

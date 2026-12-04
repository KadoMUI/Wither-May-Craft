#version 150
uniform sampler2D DiffuseSampler;
uniform sampler2D DepthSampler;
uniform mat4 InvProjMat;
uniform mat4 InvViewRot;
uniform float FogStart;
uniform float FogEnd;
uniform vec4 FogColor;
uniform int FogShape;
in vec2 texCoord;
out vec4 fragColor;
void main() {
    vec4 c = texture(DiffuseSampler, texCoord);
    float z = texture(DepthSampler, texCoord).r;
    vec4 view = InvProjMat * vec4(texCoord * 2.0 - 1.0, z * 2.0 - 1.0, 1.0);
    vec3 v = view.xyz / view.w;
    vec3 world = (InvViewRot * vec4(v, 0.0)).xyz;
    float distance = FogShape == 0 ? length(v) : max(length(world.xz), abs(world.y));
    float f = distance <= FogStart ? 0.0 : distance >= FogEnd ? 1.0 : smoothstep(FogStart, FogEnd, distance);
    // Effekseer accumulates coverage with ONE for source alpha; ACG uses SRC_ALPHA.
    // Squaring matches an isolated ribbon surface; intersecting surfaces require client comparison.
    fragColor = vec4(mix(c.rgb, FogColor.rgb * c.a, f * FogColor.a), c.a * c.a);
}

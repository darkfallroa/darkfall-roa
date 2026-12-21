// Light moving under solid ice, confined to MADS blue.
float3 SFPetFrostEmission(float mask, float2 uv, out float bloom) {
    float t = TOTAL_TIME;
    float phase = uv.x * 42.0 + uv.y * 31.0 - t * 0.8;
    float shimmer = 0.5 + 0.5 * sin(phase + sin(uv.y * 19.0 + t * 0.31));
    float energy = 0.45 + 0.55 * shimmer * shimmer;
    bloom = saturate(mask * energy * 0.9);
    return lerp(float3(0.01, 0.22, 0.65), float3(0.20, 0.85, 1.0), shimmer) * mask * energy * 2.0;
}

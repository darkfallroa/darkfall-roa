// Restrained amber warmth; mineral facets receive normal scene reflections.
float3 SFPetDesertEmission(float mask, float2 uv, out float bloom) {
    bloom = mask * 0.12;
    return float3(0.8, 0.26, 0.025) * mask * 0.65;
}

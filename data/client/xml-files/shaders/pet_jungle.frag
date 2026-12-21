// Restrained eye glow; the moss and root surfaces remain naturally lit.
float3 SFPetJungleEmission(float mask, float2 uv, out float bloom) {
    float energy = 0.75 + 0.10 * sin(TOTAL_TIME * 0.7);
    bloom = saturate(mask * energy * 0.25);
    return float3(0.42, 0.58, 0.025) * mask * energy;
}

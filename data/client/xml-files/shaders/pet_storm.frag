// Brief double flashes drive both surface filaments and skinned light ribbons.
float SFPetStormPulse() {
    float phase = frac(TOTAL_TIME * 0.43);
    float first = saturate(1.0 - abs(phase - 0.13) * 32.0);
    float second = saturate(1.0 - abs(phase - 0.23) * 48.0);
    return max(first, second * 0.75);
}
float3 SFPetStormEmission(float mask, float2 uv, out float bloom) {
    float pulse = SFPetStormPulse();
    float ribbon = step(0.97, uv.x);
    float travel = 0.65 + 0.35 * sin(uv.y * 93.0 - TOTAL_TIME * 35.0);
    float energy = lerp(0.18 + pulse * 2.2 * travel, 1.8 + pulse * 2.2, ribbon);
    bloom = saturate(mask * energy * 0.6);
    return lerp(float3(0.48, 0.22, 1.0), float3(0.8, 0.65, 1.0), ribbon) * mask * energy;
}

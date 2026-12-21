// MADS blue confines the current to lava; rock and cutout opacity stay fixed.
float3 SFPetMagmaEmission(float mask, float2 uv, out float bloom) {
    float t = TOTAL_TIME;
    float2 flowUV = uv * float2(54.0, 38.0);
    float warp = sin(flowUV.y * 0.7 + flowUV.x * 0.31 - t * 0.65);
    float current = 0.5 + 0.5 * sin(flowUV.x + flowUV.y * 0.65 + warp * 1.8 - t * 2.4);
    float eddy = 0.5 + 0.5 * sin(flowUV.y * 1.7 - flowUV.x * 0.4 + t * 1.1);
    float heat = 0.08 + 0.92 * current * current * (0.65 + 0.35 * eddy);
    float3 molten = lerp(float3(1.0, 0.012, 0.001), float3(1.0, 0.65, 0.12), heat);
    bloom = saturate(mask * (0.2 + heat * 1.8));
    return molten * mask * (0.18 + heat * 3.8);
}

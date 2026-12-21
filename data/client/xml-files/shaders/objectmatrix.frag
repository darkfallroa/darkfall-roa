//  Shared Matrix Variables
//
//
//

#ifndef __OBJECT__MATRIX__FRAG__
#define __OBJECT__MATRIX__FRAG__

#ifdef DF_OBJBLOCK_VS_BASE

// objblock: the per-object constant block. The engine writes it straight to the device with one
// SetVertexShaderConstantF per object (SFObjectBlock.h). D3DX never manages these registers, so the
// per-object D3DX parameter writes and the per-object CommitChanges disappear for this effect.
//
// THIRTEEN vertex registers, c240..c252. HLSL cannot paste a macro into register(cN), so the numbers
// are literal below: 240..252 MUST equal SF_OBJBLOCK_VS_BASE / SF_OBJBLOCK_REGISTERS in
// SF3DEngine/Render/D3DRender/StateManagers/SFObjectBlock.h. The engine only injects
// DF_OBJBLOCK_VS_BASE when it means 240, so that value is the contract, not a free parameter.
//
//   c240..c243  ObjWorld          REPWorldMatrix, rows as the engine stores them
//   c244        ObjBoundsMinRand  .xyz = BBMin              .w = GUIDRand
//   c245        ObjBoundsMaxTime  .xyz = BBMax              .w = ObjectCreationTime
//   c246        ObjBoundsExtent   .xyz = (BBMax-BBMin)*0.5  .w = BSRadius
//   c247        ObjBoundsCentre   .xyz = (BBMin+BBMax)*0.5  .w = Phase
//   c248        ObjLerpDir        .xyz = LerpPosDirection   .w unused
//   c249..c252  ObjWorldViewProj  World x ViewProjection (CPU-computed), read as OBJECT_WVP
//
// ALL THIRTEEN are declared here, in the same header that exports the marker, and NOT split across
// objectmatrix.frag / objectbounding.frag. 58 .teq include objectmatrix.frag without ever including
// objectbounding.frag (the character-animation family: standardanimation2/3, animationhair2/3,
// animarmoursharp2/3, vegetation2, skyshaderwind2/3, ...). Those effects export the marker, so the
// engine writes all thirteen registers for them; if they only declared c240..c243 and c248, fxc would be
// free to allocate their other constants - the 78-register bone palette above all - into c244..c247
// and the engine would then write straight over them. Reserving the block is all-or-nothing: an
// effect that exports the marker must declare every register the engine will write.
//
// object.frag maps the two .w scalars; objectbounding.frag maps BBMin/BBMax/BSRadius and the
// derived accessors onto these same globals.
//
// NOTHING in this branch may carry a legacy per-object semantic (REPWorldMatrix,
// REBBoundingBoxMin/Max, REBBoundingSphereRadius, REPLerpPositionDirection, REPGUIDUnique,
// REPObjectCreationTime): a semantic the engine can resolve is a semantic the engine writes
// through D3DX, and D3DX would then overwrite the block at BeginPass/CommitChanges.
row_major float4x4 ObjWorld : register(c240);
float4 ObjBoundsMinRand : register(c244);
float4 ObjBoundsMaxTime : register(c245);
float4 ObjBoundsExtent : register(c246);
float4 ObjBoundsCentre : register(c247);
float4 ObjLerpDir : register(c248);
// shadercomp: World x ViewProjection, computed ONCE on the CPU per object (SFObjectBlock.h). Every vertex
// shader used to compute mul(WORLD_MATRIX, VIEW_PROJECTION_MATRIX) itself; d3dx9_39 emitted one instruction
// sequence for it everywhere, D3DCompiler_47 emits per-shader variants whose rounding differs in the last
// bits, and intersecting objects drawn by different effects z-fought at distance. One matrix, one
// mul(pos, ObjWorldViewProj) in every shader, identical depth across effects and compilers.
row_major float4x4 ObjWorldViewProj : register(c249);

// The only semantic in the block branch. The engine resolves it to learn that this effect hosts
// the block, and compiles the effect with D3DXSHADER_NO_PRESHADER.
// Deliberately NOT const, and declared the way the other engine markers in this corpus are
// (e.g. "bool Transparent : REInfoTransparent = true;"): fxc may fold a const initialised global
// into a literal, in which case it never appears in the effect's parameter table, the engine's
// semantic scan never sees REPObjectBlockVersion, and every effect silently stays on the legacy
// path.
float OBJECT_BLOCK_VERSION : REPObjectBlockVersion = 1;

#define WorldMatrix ObjWorld
#define WORLD_MATRIX ObjWorld
#define LerpPosDirection (ObjLerpDir.xyz)
#define LERP_POS_DIRECTION (ObjLerpDir.xyz)
#define OBJECT_WVP ObjWorldViewProj

#else

const matrix WorldMatrix : REPWorldMatrix;
const float3 LerpPosDirection : REPLerpPositionDirection;

#define WORLD_MATRIX WorldMatrix
#define LERP_POS_DIRECTION LerpPosDirection
// Legacy branch: the product as every shader wrote it before (a preshader hoists it when preshaders are on).
#define OBJECT_WVP (mul(WORLD_MATRIX, VIEW_PROJECTION_MATRIX))

#endif


#endif
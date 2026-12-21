//  Shared Matrix Variables
//
//
//

#ifndef __OBJECT_BOUNDING_FRAG__
#define __OBJECT_BOUNDING_FRAG__

#include "mathfunctions.frag"
#include "mathconstants.frag"
// WORLD_MATRIX, for the legacy branch of the derived helpers at the bottom of this header.
// Every .teq that reaches objectbounding.frag already reaches objectmatrix.frag (checked over all
// 593 .teq), so this include adds no per-object declaration to any effect.
#include "objectmatrix.frag"

#ifdef DF_OBJBLOCK_VS_BASE

// objblock: the bounds half of the per-object constant block. The four registers themselves
// (ObjBoundsMinRand c244, ObjBoundsMaxTime c245, ObjBoundsExtent c246, ObjBoundsCentre c247) are
// declared in objectmatrix.frag, included above, alongside the other five and the marker: an effect
// that exports the marker must reserve ALL THIRTEEN registers, and 58 .teq include objectmatrix.frag
// without ever including this header. Only the name mapping and the derived accessors live here.
// No legacy per-object semantic may appear in this branch: the engine must not find a D3DX handle
// for any of these values, or D3DX would write them over the block at BeginPass/CommitChanges.

#define BBMin (ObjBoundsMinRand.xyz)
#define BBMax (ObjBoundsMaxTime.xyz)
#define BSRadius (ObjBoundsExtent.w)
#define BOUNDING_SPHERE_RADIUS (ObjBoundsExtent.w)

#else

const float3 BBMin : REBBoundingBoxMin;
const float3 BBMax : REBBoundingBoxMax;

const float  BSRadius : REBBoundingSphereRadius;

#define BOUNDING_SPHERE_RADIUS BSRadius

#endif


// The derived accessors come first so the gradient helpers below can call getBBScale() instead of
// repeating the uniform-only subtraction. In the block branch the engine has already computed
// these, so each one is a single register read and fxc has no uniform-only arithmetic on a block
// member left to lift into a preshader (which would read D3DX's never-written copy).

float3 getBBCenter()
{
#ifdef DF_OBJBLOCK_VS_BASE
	return ObjBoundsCentre.xyz;
#else
 	return (BBMin + BBMax)*0.5f;
#endif
}

float3 getBBExtents()
{
#ifdef DF_OBJBLOCK_VS_BASE
	return ObjBoundsExtent.xyz;
#else
	return (BBMax - BBMin)*0.5f;
#endif
}

// DEPENDS ON D3DXSHADER_NO_PRESHADER. "ObjBoundsExtent.xyz * 2.0f" is itself uniform-only arithmetic
// on a block member: without that compile flag fxc may lift it into a preshader, which evaluates on
// the CPU from D3DX's shadow copy of c246 - and the engine never writes c244..c248 through D3DX, so
// that copy is zeros. This one is the worst place for it to happen: getBBScale() is the divisor of
// every MaxY / getXMin / getYMin / getZMin / getAllMin gradient in the tree, so a hoisted preshader
// here divides by zero everywhere rather than failing visibly in one shader.
float3 getBBScale()
{
#ifdef DF_OBJBLOCK_VS_BASE
	return ObjBoundsExtent.xyz * 2.0f;
#else
	return BBMax - BBMin;
#endif
}

// Phase = SFMatrixNonTranslationSummary(WORLD_MATRIX)*10.0f, pre-computed by the engine into
// ObjBoundsCentre.w (the C++ port keeps the same arithmetic order). getObjectMatrixSummary() is the
// same value without the *10 that the banner/tent shaders use as a random seed.
float getObjectPhase()
{
#ifdef DF_OBJBLOCK_VS_BASE
	return ObjBoundsCentre.w;
#else
	return SFMatrixNonTranslationSummary(WORLD_MATRIX)*10.0f;
#endif
}

// DEPENDS ON D3DXSHADER_NO_PRESHADER, for the same reason as getBBScale() above: "* 0.1f" makes this
// uniform-only arithmetic on c247, whose D3DX shadow copy is never written. Hoisted, it returns 0 and
// the banner / tent random seed collapses to a constant for every object.
float getObjectMatrixSummary()
{
#ifdef DF_OBJBLOCK_VS_BASE
	return ObjBoundsCentre.w * 0.1f;
#else
	return SFMatrixNonTranslationSummary(WORLD_MATRIX);
#endif
}

// SFMatrixDecomposeTranslation(WORLD_MATRIX) is m[3].xyz; on the block that is the last row of
// ObjWorld (c243), a plain register read rather than a hoistable uniform-only expression.
float3 getObjectWorldTranslation()
{
#ifdef DF_OBJBLOCK_VS_BASE
	return ObjWorld[3].xyz;
#else
	return SFMatrixDecomposeTranslation(WORLD_MATRIX);
#endif
}

float getXMin(const float InX)
{
	return (InX - BBMin.x)/getBBScale().x;
}

float getXMax(const float InX)
{
	return (BBMax.x - InX)/getBBScale().x;
}

float getYMin(const float InY)
{
	return (InY - BBMin.y)/getBBScale().y;
}

float getYMax(const float InY)
{
	return (BBMax.y - InY)/getBBScale().y;
}

float getZMin(const float InZ)
{
	return (InZ - BBMin.z)/getBBScale().z;
}

float getZMax(const float InZ)
{
	return (BBMax.z - InZ)/getBBScale().z;
}


float3 getAllMin(const float3 In)
{
   float3 Out;
   Out = (In - BBMin)/getBBScale();
   //Out.x = getXMin(In.x);
   //Out.y = getYMin(In.y);
   //Out.z = getZMin(In.z);
   return Out;
}


float2 PlanarMapTexture(const float4 Pos, const float Repeat)
{
    float XMin = getXMin(Pos.x);
    float ZMin = getZMin(Pos.z);
    
    float2 Output;
    Output.x = XMin * Repeat;
    Output.y = ZMin * Repeat;
    
    return Output;
}

float2 MapTexture3D(const float4 Pos, const float Repeat, const float3 Normal)
{
	float3 AllMin = getAllMin(Pos.xyz);
	
	float3 Dot;
	Dot.x = abs(dot(float3(1,0,0),Normal));
	Dot.y = abs(dot(float3(0,1,0),Normal));
	Dot.z = abs(dot(float3(0,0,1),Normal));


	float2 XMap;
    XMap.x = (AllMin.x);//* Repeat;
    XMap.y = (AllMin.y);//* Repeat;
	float2 YMap;
    YMap.x = (AllMin.x);//* Repeat;
    YMap.y = (AllMin.z);//* Repeat;
	float2 ZMap;
    ZMap.x = (AllMin.y);//* Repeat;
    ZMap.y = (AllMin.z);//* Repeat;
    
    float2 Output;// = SFVector2Rotate(AllMin.xz,(AllMin.y-AllMin.z+AllMin.x)*SF_TWOPI);
	Output = AllMin.xz;
	if (Dot.y < 0.5f)
	{
		Output.xy = 0.0f;
		//Output.x += (Normal.y)*0.1f;
		//Output.y += (Normal.z+Normal.y)*0.2f;
		float2 Adder;
		if (Dot.z < 0.0f)
			Adder = XMap;
		else
			Adder = ZMap;
			
		//float2 Adder = XMap*Dot.x + ZMap*Dot.z;// + (YMap*Dot.y);
		//Output = Adder;
		//Output.x += AllMin.y;
		//Output.y += AllMin.y+AllMin.y;
	}
	
	//Output = SFVector2Rotate(AllMin.xz,AllMin.y*SF_TWOPI*Dot.y*Dot.y*Dot.y);
	Output *= Repeat;
	
    //Output.x = (AllMin.x)* Repeat;
    //Output.y = (AllMin.z)* Repeat;
	//float z = AllMin.y * Repeat;
	//Output.x += z;
	//Output.y += z;
	
	//Output.y = (AllMin.x + AllMin.y*Repeat + AllMin.z*Repeat*Repeat);
	//Output.x = (AllMin.x*Repeat*Repeat + AllMin.y*Repeat + AllMin.z);
	
	//Output = lerp(YMap,XMap,Dot.x);
	//float2 Output2 = lerp(YMap,ZMap,Dot.z);
	//Output = (Output+Output2)/2;
	//Output = lerp(Output,YMap,Dot.y*Dot.y*Dot.y);
	//Output = XMap*Dot.x + YMap*Dot.y + ZMap*Dot.z;
	//Output *= Repeat;
	//Output = (XMap+ZMap+YMap)*Repeat;
	//Output = lerp(XMap,YMap,Dot.y);
	//float2 Output2 = lerp(ZMap,YMap,Dot.y);
	//Output = lerp(Output,Output2,Dot.z);
	//Output.x += AllMin.y * Repeat;
	//Output.x = (Pos.x + Pos.x*Pos.y + Pos.x*Pos.y*Pos.z)/1000;
	//Output.x = (Pos.z + Pos.z*Pos.y + Pos.x*Pos.y*Pos.z)/1000;
    //Output.x = (Pos.x*4 + Pos.y*3 + Pos.z*1)/1000;
    //Output.y = Pos.z + Pos.y;
    //Output.y = (Pos.x*1+ Pos.y*3 + Pos.z*4)/1000;
    
    return Output;
}


float2 BoxMapTexture(const float4 Pos, const float Repeat)
{
	float XMin = getXMin(Pos.x);
	float YMin = getYMin(Pos.y);
	float ZMin = getZMin(Pos.z);
	
	float2 Output;
	float Y = YMin * Repeat;
	Output.x = (XMin * Repeat) + Y;
	Output.y = (ZMin * Repeat);
	return Output;
	
}

float3 CubeMapTexture(const float4 Pos, const float Repeat)
{
	float XMin = getXMin(Pos.x);
	float YMin = getYMin(Pos.y);
	float ZMin = getZMin(Pos.z);
	
	float3 Output;
	Output.x = (XMin * Repeat);
	Output.y = (ZMin * Repeat);
	Output.z = (YMin * Repeat);
	//Output = frac(Output);
	return Output;
	
}


#endif
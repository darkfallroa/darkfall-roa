//  Standard IO Structs and Ops
//
//
//

#ifndef __STDIO__FRAG__
#define __STDIO__FRAG__

#include "shaderconfig.frag"

struct STD_VS_INPUT
{
   float4 Pos  : POSITION;
   float3 Norm : NORMAL;
   float2 Tex  : TEXCOORD0;   
};

struct STD_VS_VP_INPUT
{
   float4 Pos  : POSITION;
   float4 Diff : COLOR0;
   float3 Norm : NORMAL;
   float2 Tex  : TEXCOORD0;   
};

struct STD_VS_INSTANCE_INPUT
{
	float4 Pos  : POSITION;
	float3 Norm : NORMAL;
	float2 Tex  : TEXCOORD0;   
	//Instancing data
	float4 WMat1 : TEXCOORD5;
	float4 WMat2 : TEXCOORD6;
	float4 WMat3 : TEXCOORD7;
	float4 WMat4 : TEXCOORD8;
};

struct STD_VS_OUTPUT
{
   float4 Pos  		: POSITION;
   float4 Diffuse 	: COLOR0;
   float2 Tex		: TEXCOORD0;
   float  Fog		: FOG;
};

struct STD_VS_OUTPUT_Spec
{
   float4 Pos  		: POSITION;
   float4 Diffuse 	: COLOR0;
   float4 Specular 	: COLOR1;
   float2 Tex		: TEXCOORD0;
   float  Fog		: FOG;
};


struct STD_PS_OUTPUT
{
    float4 Color : COLOR0;
};



struct STD_PS_OUTPUT_3
{
    float4 Color 	: COLOR0;
	// ROA
	// RG is used to pass normal XZ
    float4 Effect 	: COLOR1;
#ifdef DEPTH_WRITE_ENABLE
	float4 Depth 	: COLOR2;
#endif
};

struct STD_PS_OUTPUT_3_EFFECT
{
    float4 Color : COLOR0;
    float4 Effect : COLOR1;
//#ifdef DEPTH_WRITE_ENABLE
//	float4 Depth : COLOR2;
//#endif
};

struct PS_OUTPUT_DEPTH
{
	float4 Color : COLOR;
	float Depth : DEPTH;
};

struct PS_OUTPUT_DEPTH_3
{
	float4 Color : COLOR;
    float4 Effect : COLOR1;
#ifdef DEPTH_WRITE_ENABLE
	float4 SSAO_Depth 	: COLOR2;
#endif
	float Depth : DEPTH;
};


#endif
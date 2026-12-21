// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoResolutionOptions;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoResolutionOptions$DisplayModeEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShaderOptions;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShaderOptions$ShaderVersionEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions$ShadowQualityEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions$ShadowSmoothingEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureAnisotropyLevelEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureFilteringEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureQualityEnum;

public class dbl
extends npb {
    public static final nrd tfp = new nrd(0, 48, 1);
    public static final nrd tfq = new nrd(0, 2000, 1);
    public static final nrd tfr = new nrd(150, 2000, 1);
    public static final nqv tfs = new nqv(10.0f, 400.0f);
    public static final nqv tft = new nqv(20.0f, 1000.0f);
    public static final nqv tfu = new nqv(1.0f, 100.0f);
    public static final nqv tfv = new nqv(0.0f, 10.0f);
    public static final nqv tfw = new nqv(0.0f, 1.0f);
    public static final nrd tfx = new nrd(100, 400, 1);
    public static final nrd tfy = new nrd(200000, 1200000, 1);
    public static final nrd tfz = new nrd(0, 3, 1);
    public static final nrd ccds = new nrd(0, 100, 1);
    public static final nqv ccdt = new nqv(0.0f, 2.0f);
    public static final nqv tga = new nqv(0.5f, 2.0f);
    public static final nqv tgb = new nqv(90.0f, 120.0f);
    public static final nqn tgc = new nqn(SFVideoResolutionOptions$DisplayModeEnum.class);
    public static final nqn tgd = new nqn(SFVideoShadowOptions$ShadowQualityEnum.class);
    public static final nqn tge = new nqn(SFVideoShadowOptions$ShadowSmoothingEnum.class);
    public static final nqn tgf = new nqn(SFVideoShaderOptions$ShaderVersionEnum.class);
    public static final nqn tgg = new nqn(SFVideoTextureOptions$TextureQualityEnum.class);
    public static final nqn tgh = new nqn(SFVideoTextureOptions$TextureFilteringEnum.class);
    public static final nqn tgi = new nqn(SFVideoTextureOptions$TextureAnisotropyLevelEnum.class);
    public static final nrd tgj = new nrd(80, 150, 10);
    public static final nrd tgk = new nrd(20, 500, 1);
    public static final nrd tgl = new nrd(15, 120, 1);
    public static final nrd clby = new nrd(380, 760, 10);
    public static final dbl tgm = new dbl();

    public dbl() {
        super(dbk.class, dbl.ibp());
    }

    private static List ibp() {
        ArrayList<npc> arrayList = new ArrayList<npc>();
        arrayList.add(new npc(tfp, "MEMBER_MAXNUMDYNAMICLIGHTS", new nrc(16)));
        arrayList.add(new npc(tfq, "MEMBER_MAXNUMBLOODSTAINS", new nrc(0)));
        arrayList.addAll(Arrays.asList(new npc(tfr, "MEMBER_MAXNUMPARTICLES", new nrc(1000)), new npc(npx.bvgg, "MEMBER_OBJECT_CLIPPING", new npw(true)), new npc(tfs, "MEMBER_OBJECT_CLIPPING_MAX_SIZE_TO_CLIP", new nqu(100.0f)), new npc(tft, "MEMBER_OBJECT_CLIPPING_MAX_FUNCTION_VALUE", new nqu(200.0f)), new npc(tfu, "MEMBER_OBJECT_MIN_DISTANCE_TO_CLIP", new nqu(10.0f)), new npc(npx.bvgg, "MEMBER_ENABLE_DISTANCE_ANIMATION_REDUCTION", new npw(false)), new npc(tfv, "MEMBER_ANIMATION_DISTANCE_REDUCTION_START", new nqu(10.0f)), new npc(tfw, "MEMBER_ANIMATION_REDUCTION_PER_METER", new nqu(0.1f)), new npc(tfx, "MEMBER_VEGETATION_AREA_SIZE", new nrc(200)), new npc(tfy, "MEMBER_VEGETATION_DENSITY", new nrc(600000)), new npc(npx.bvgg, "MEMBER_ENABLE_TRIPLE_BUFFERING", new npw(false)), new npc(npx.bvgg, "MEMBER_WAIT_FOR_VSYNC", new npw(false)), new npc(tgk, "MEMBER_MAXFPS", new nrc(500)), new npc(npx.bvgg, "MEMBER_ENABLE_ANTIALIASING_V2", new npw(false)), new npc(tfz, "MEMBER_ANTIALIASING_QUALITY_V2", new nrc(0)), new npc(npx.bvgg, "MEMBER_ENABLE_FXAA", new npw(true)), new npc(tga, "MEMBER_GAMMA_CORRECTION", new nqu(1.0f)), new npc(npx.bvgg, "MEMBER_ENABLE_SHADOWS", new npw(true)), new npc(npx.bvgg, "MEMBER_ENABLE_SCENERY_SHADOWS", new npw(true)), new npc(npx.bvgg, "MEMBER_ENABLE_CHARACTER_SHADOWS", new npw(true)), new npc(tgd, "MEMBER_SHADOW_QUALITY", new nqm(tgd, SFVideoShadowOptions.tuo)), new npc(tge, "MEMBER_SHADOW_SMOOTHING", new nqm(tge, SFVideoShadowOptions.tuq)), new npc(npx.bvgg, "MEMBER_ENABLE_DROP_SHADOWS", new npw(true)), new npc(tgf, "MEMBER_SHADER_VERSION", new nqm(tgf, SFVideoShaderOptions.tuf)), new npc(tgg, "MEMBER_TEXTURE_QUALITY", new nqm(tgg, SFVideoTextureOptions.tuw)), new npc(tgh, "MEMBER_TEXTURE_FILTERING", new nqm(tgh, SFVideoTextureOptions.tuy)), new npc(tgi, "MEMBER_TEXTURE_ANISOTROPY_LEVEL", new nqm(tgi, SFVideoTextureOptions.tva)), new npc(nrw.bvke, "MEMBER_VIDEO_RESOLUTION", new nrv(SFVideoResolutionOptions.ttv)), new npc(tgj, "MEMBER_GUI_SCALE", new nrc(100)), new npc(nrw.bvke, "MEMBER_VIDEO_RESOLUTION_DISPLAY_LIST", new nrv(SFVideoResolutionOptions.ttx)), new npc(tgc, "MEMBER_DISPLAY_MODE", new nqm(tgc, SFVideoResolutionOptions.tua)), new npc(tgb, "MEMBER_VIDEO_FOV", new nqu(100.0f)), new npc(npx.bvgg, "MEMBER_ENABLE_POST_PROCESS_EFFECT_V2", new npw(true)), new npc(npx.bvgg, "MEMBER_ENABLE_SSAO", new npw(false)), new npc(npx.bvgg, "MEMBER_ENABLE_FILMIC_TONE", new npw(true)), new npc(ccds, "MEMBER_FILMIC_TONE_STRENGTH", new nrc(75)), new npc(npx.bvgg, "MEMBER_ENABLE_GODRAYS", new npw(false)), new npc(ccdt, "MEMBER_GODRAY_INTENSITY", new nqu(1.0f)), new npc(tgl, "MEMBER_AUTO_OPTIMIZE_TARGET_FPS", new nrc(30)), new npc(npx.bvgg, "MEMBER_AUTO_OPTIMIZE", new npw(true)), new npc(npx.bvgg, "MEMBER_BACKGROUND_FRAME_CAP", new npw(true)), new npc(clby, "MEMBER_VIEW_DISTANCE", new nrc(380)), new npc(npx.bvgg, "MEMBER_LEGACY_THIRD_PERSON_CAMERA", new npw(false))));
        return arrayList;
    }
}


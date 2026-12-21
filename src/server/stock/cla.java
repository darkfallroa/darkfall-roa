// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShaderOptions$ShaderVersionEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions$ShadowQualityEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions$ShadowSmoothingEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureAnisotropyLevelEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureFilteringEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureQualityEnum;

public class cla
extends hhv {
    public static final ksx dIm = new ksx(0, 2000, 1);
    public static final ksx dIn = new ksx(0, 2000, 1);
    public static final ksx dIo = new ksx(150, 2000, 1);
    public static final lel dIp = new lel(10.0f, 400.0f);
    public static final lel dIq = new lel(20.0f, 1000.0f);
    public static final lel dIr = new lel(1.0f, 100.0f);
    public static final lel dIs = new lel(0.0f, 10.0f);
    public static final lel dIt = new lel(0.0f, 1.0f);
    public static final ksx dIu = new ksx(50, 200, 1);
    public static final ksx dIv = new ksx(10000, 100000, 1);
    public static final ksx dIw = new ksx(2, 16, 1);
    public static final lel dIx = new lel(0.5f, 2.0f);
    public static final eox dIy = new eox(SFVideoShadowOptions$ShadowQualityEnum.class);
    public static final eox dIz = new eox(SFVideoShadowOptions$ShadowSmoothingEnum.class);
    public static final eox dIA = new eox(SFVideoShaderOptions$ShaderVersionEnum.class);
    public static final eox dIB = new eox(SFVideoTextureOptions$TextureQualityEnum.class);
    public static final eox dIC = new eox(SFVideoTextureOptions$TextureFilteringEnum.class);
    public static final eox dID = new eox(SFVideoTextureOptions$TextureAnisotropyLevelEnum.class);
    public static final ksx dIE = new ksx(15, 120, 1);
    public static final cla dIF = new cla();

    public cla() {
        super(itp.class, Arrays.asList(new byl(dIm, "MEMBER_MAXNUMDYNAMICLIGHTS", new dfq(1000)), new byl(dIn, "MEMBER_MAXNUMBLOODSTAINS", new dfq(1000)), new byl(dIo, "MEMBER_MAXNUMPARTICLES", new dfq(1000)), new byl(cvd.eaF, "MEMBER_OBJECT_CLIPPING", new dvq(true)), new byl(dIp, "MEMBER_OBJECT_CLIPPING_MAX_SIZE_TO_CLIP", new fug(100.0f)), new byl(dIq, "MEMBER_OBJECT_CLIPPING_MAX_FUNCTION_VALUE", new fug(200.0f)), new byl(dIr, "MEMBER_OBJECT_MIN_DISTANCE_TO_CLIP", new fug(10.0f)), new byl(cvd.eaF, "MEMBER_ENABLE_DISTANCE_ANIMATION_REDUCTION", new dvq(false)), new byl(dIs, "MEMBER_ANIMATION_DISTANCE_REDUCTION_START", new fug(10.0f)), new byl(dIt, "MEMBER_ANIMATION_REDUCTION_PER_METER", new fug(0.1f)), new byl(dIu, "MEMBER_VEGETATION_AREA_SIZE", new dfq(50)), new byl(dIv, "MEMBER_VEGETATION_DENSITY", new dfq(30000)), new byl(cvd.eaF, "MEMBER_ENABLE_TRIPLE_BUFFERING", new dvq(false)), new byl(cvd.eaF, "MEMBER_WAIT_FOR_VSYNC", new dvq(false)), new byl(cvd.eaF, "MEMBER_ENABLE_ANTIALIASING", new dvq(false)), new byl(dIw, "MEMBER_ANTIALIASING_QUALITY", new dfq(2)), new byl(dIx, "MEMBER_GAMMA_CORRECTION", new fug(1.0f)), new byl(cvd.eaF, "MEMBER_ENABLE_SHADOWS", new dvq(true)), new byl(cvd.eaF, "MEMBER_ENABLE_SCENERY_SHADOWS", new dvq(true)), new byl(cvd.eaF, "MEMBER_ENABLE_CHARACTER_SHADOWS", new dvq(true)), new byl(dIy, "MEMBER_SHADOW_QUALITY", new gwu(dIy, hxu.iFi)), new byl(dIz, "MEMBER_SHADOW_SMOOTHING", new gwu(dIz, hxu.iFk)), new byl(cvd.eaF, "MEMBER_ENABLE_DROP_SHADOWS", new dvq(true)), new byl(dIA, "MEMBER_SHADER_VERSION", new gwu(dIA, afv.aqa)), new byl(dIB, "MEMBER_TEXTURE_QUALITY", new gwu(dIB, ixm.jln)), new byl(dIC, "MEMBER_TEXTURE_FILTERING", new gwu(dIC, ixm.jlp)), new byl(dID, "MEMBER_TEXTURE_ANISOTROPY_LEVEL", new gwu(dID, ixm.jlr)), new byl(dej.epF, "MEMBER_VIDEO_RESOLUTION", new daz(fip.gdM)), new byl(dej.epF, "MEMBER_VIDEO_RESOLUTION_DISPLAY_LIST", new daz(fip.gdO)), new byl(cvd.eaF, "MEMBER_VIDEO_FULLSCREEN", new dvq(false)), new byl(cvd.eaF, "MEMBER_ENABLE_POST_PROCESS_EFFECT", new dvq(true)), new byl(dIE, "MEMBER_AUTO_OPTIMIZE_TARGET_FPS", new dfq(30)), new byl(cvd.eaF, "MEMBER_AUTO_OPTIMIZE", new dvq(true))));
    }
}


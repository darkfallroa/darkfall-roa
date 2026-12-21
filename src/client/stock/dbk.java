// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class dbk
extends npa {
    public boolean jkl = false;
    public static final String tef = "MEMBER_MAXNUMDYNAMICLIGHTS";
    public static final String teg = "MEMBER_MAXNUMBLOODSTAINS";
    public static final String teh = "MEMBER_MAXNUMPARTICLES";
    public static final String tei = "MEMBER_OBJECT_CLIPPING";
    public static final String tej = "MEMBER_OBJECT_CLIPPING_MAX_SIZE_TO_CLIP";
    public static final String tek = "MEMBER_OBJECT_CLIPPING_MAX_FUNCTION_VALUE";
    public static final String tel = "MEMBER_OBJECT_MIN_DISTANCE_TO_CLIP";
    public static final String tem = "MEMBER_ENABLE_DISTANCE_ANIMATION_REDUCTION";
    public static final String ten = "MEMBER_ANIMATION_DISTANCE_REDUCTION_START";
    public static final String teo = "MEMBER_ANIMATION_REDUCTION_PER_METER";
    public static final String tep = "MEMBER_VEGETATION_AREA_SIZE";
    public static final String teq = "MEMBER_VEGETATION_DENSITY";
    public static final String ter = "MEMBER_ENABLE_TRIPLE_BUFFERING";
    public static final String tes = "MEMBER_WAIT_FOR_VSYNC";
    public static final String tet = "MEMBER_MAXFPS";
    public static final String teu = "MEMBER_ENABLE_ANTIALIASING_V2";
    public static final String tev = "MEMBER_ANTIALIASING_QUALITY_V2";
    public static final String ccdm = "MEMBER_ENABLE_FXAA";
    public static final String tew = "MEMBER_GAMMA_CORRECTION";
    public static final String tex = "MEMBER_ENABLE_SHADOWS";
    public static final String tey = "MEMBER_ENABLE_SCENERY_SHADOWS";
    public static final String tez = "MEMBER_ENABLE_CHARACTER_SHADOWS";
    public static final String tfa = "MEMBER_SHADOW_QUALITY";
    public static final String tfb = "MEMBER_SHADOW_SMOOTHING";
    public static final String tfc = "MEMBER_ENABLE_DROP_SHADOWS";
    public static final String tfd = "MEMBER_SHADER_VERSION";
    public static final String tfe = "MEMBER_TEXTURE_QUALITY";
    public static final String tff = "MEMBER_TEXTURE_FILTERING";
    public static final String tfg = "MEMBER_TEXTURE_ANISOTROPY_LEVEL";
    public static final String tfh = "MEMBER_VIDEO_RESOLUTION";
    public static final String tfi = "MEMBER_GUI_SCALE";
    public static final String tfj = "MEMBER_VIDEO_RESOLUTION_DISPLAY_LIST";
    public static final String tfk = "MEMBER_DISPLAY_MODE";
    public static final String tfl = "MEMBER_VIDEO_FOV";
    public static final String tfm = "MEMBER_ENABLE_POST_PROCESS_EFFECT_V2";
    public static final String ccdn = "MEMBER_ENABLE_SSAO";
    public static final String ccdo = "MEMBER_ENABLE_FILMIC_TONE";
    public static final String ccdp = "MEMBER_FILMIC_TONE_STRENGTH";
    public static final String ccdq = "MEMBER_ENABLE_GODRAYS";
    public static final String ccdr = "MEMBER_GODRAY_INTENSITY";
    public static final String tfn = "MEMBER_AUTO_OPTIMIZE";
    public static final String tfo = "MEMBER_AUTO_OPTIMIZE_TARGET_FPS";
    public static final String comj = "MEMBER_BACKGROUND_FRAME_CAP";
    public static final String clbx = "MEMBER_VIEW_DISTANCE";
    public static final String comk = "MEMBER_LEGACY_THIRD_PERSON_CAMERA";

    public dbk() {
        super(dbl.tgm);
    }

    @Override
    protected boolean aaa(nrq nrq2) {
        this.jkl = ((dbk)nrq2).jkl;
        return super.aaa(nrq2);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.jkl = true;
        boolean bl = super.persistentPersist(sFPersistence);
        this.jkl = false;
        return bl;
    }

    public nra iaf() {
        return (nra)this.btz(tef);
    }

    public nra iag() {
        return (nra)this.btz(teg);
    }

    public nra iah() {
        return (nra)this.btz(teh);
    }

    public npu iai() {
        return (npu)this.btz(tei);
    }

    public nqs iaj() {
        return (nqs)this.btz(tej);
    }

    public nqs iak() {
        return (nqs)this.btz(tek);
    }

    public nqs ial() {
        return (nqs)this.btz(tel);
    }

    public npu iam() {
        return (npu)this.btz(tem);
    }

    public nqs ian() {
        return (nqs)this.btz(ten);
    }

    public nqs iao() {
        return (nqs)this.btz(teo);
    }

    public nra iap() {
        return (nra)this.btz(tep);
    }

    public nra iaq() {
        return (nra)this.btz(teq);
    }

    public npu iar() {
        return (npu)this.btz(ter);
    }

    public npu ias() {
        return (npu)this.btz(tes);
    }

    public nra iat() {
        return (nra)this.btz(tet);
    }

    public npu iau() {
        return (npu)this.btz(teu);
    }

    public nra iav() {
        return (nra)this.btz(tev);
    }

    public npu ujg() {
        return (npu)this.btz(ccdm);
    }

    public nqs iaw() {
        return (nqs)this.btz(tew);
    }

    public npu iax() {
        return (npu)this.btz(tex);
    }

    public npu iay() {
        return (npu)this.btz(tey);
    }

    public npu iaz() {
        return (npu)this.btz(tez);
    }

    public nqk iba() {
        return (nqk)this.btz(tfa);
    }

    public nqk ibb() {
        return (nqk)this.btz(tfb);
    }

    public npu ibc() {
        return (npu)this.btz(tfc);
    }

    public nqk ibd() {
        return (nqk)this.btz(tfd);
    }

    public nqk ibe() {
        return (nqk)this.btz(tfe);
    }

    public nqk ibf() {
        return (nqk)this.btz(tff);
    }

    public nqk ibg() {
        return (nqk)this.btz(tfg);
    }

    public nrt ibh() {
        return (nrt)this.btz(tfh);
    }

    public nrt ibi() {
        return (nrt)this.btz(tfj);
    }

    public nqk ibj() {
        return (nqk)this.btz(tfk);
    }

    public nra ibk() {
        return (nra)this.btz(tfi);
    }

    public nqs ibl() {
        return (nqs)this.btz(tfl);
    }

    public nra wed() {
        return (nra)this.btz(clbx);
    }

    public npu ibm() {
        return (npu)this.btz(tfm);
    }

    public npu ujh() {
        return (npu)this.btz(ccdn);
    }

    public npu uji() {
        return (npu)this.btz(ccdo);
    }

    public nra ujj() {
        return (nra)this.btz(ccdp);
    }

    public npu ujk() {
        return (npu)this.btz(ccdq);
    }

    public nqs ujl() {
        return (nqs)this.btz(ccdr);
    }

    public nra ibn() {
        return (nra)this.btz(tfo);
    }

    public npu ibo() {
        return (npu)this.btz(tfn);
    }

    public npu xfc() {
        return (npu)this.btz(comj);
    }

    public npu xfd() {
        return (npu)this.btz(comk);
    }
}


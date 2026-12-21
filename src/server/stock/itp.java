// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class itp
extends fse {
    public boolean hnK = false;
    public static final String jgc = "MEMBER_MAXNUMDYNAMICLIGHTS";
    public static final String jgd = "MEMBER_MAXNUMBLOODSTAINS";
    public static final String jge = "MEMBER_MAXNUMPARTICLES";
    public static final String jgf = "MEMBER_OBJECT_CLIPPING";
    public static final String jgg = "MEMBER_OBJECT_CLIPPING_MAX_SIZE_TO_CLIP";
    public static final String jgh = "MEMBER_OBJECT_CLIPPING_MAX_FUNCTION_VALUE";
    public static final String jgi = "MEMBER_OBJECT_MIN_DISTANCE_TO_CLIP";
    public static final String jgj = "MEMBER_ENABLE_DISTANCE_ANIMATION_REDUCTION";
    public static final String jgk = "MEMBER_ANIMATION_DISTANCE_REDUCTION_START";
    public static final String jgl = "MEMBER_ANIMATION_REDUCTION_PER_METER";
    public static final String jgm = "MEMBER_VEGETATION_AREA_SIZE";
    public static final String jgn = "MEMBER_VEGETATION_DENSITY";
    public static final String jgo = "MEMBER_ENABLE_TRIPLE_BUFFERING";
    public static final String jgp = "MEMBER_WAIT_FOR_VSYNC";
    public static final String jgq = "MEMBER_ENABLE_ANTIALIASING";
    public static final String jgr = "MEMBER_ANTIALIASING_QUALITY";
    public static final String jgs = "MEMBER_GAMMA_CORRECTION";
    public static final String jgt = "MEMBER_ENABLE_SHADOWS";
    public static final String jgu = "MEMBER_ENABLE_SCENERY_SHADOWS";
    public static final String jgv = "MEMBER_ENABLE_CHARACTER_SHADOWS";
    public static final String jgw = "MEMBER_SHADOW_QUALITY";
    public static final String jgx = "MEMBER_SHADOW_SMOOTHING";
    public static final String jgy = "MEMBER_ENABLE_DROP_SHADOWS";
    public static final String jgz = "MEMBER_SHADER_VERSION";
    public static final String jgA = "MEMBER_TEXTURE_QUALITY";
    public static final String jgB = "MEMBER_TEXTURE_FILTERING";
    public static final String jgC = "MEMBER_TEXTURE_ANISOTROPY_LEVEL";
    public static final String jgD = "MEMBER_VIDEO_RESOLUTION";
    public static final String jgE = "MEMBER_VIDEO_RESOLUTION_DISPLAY_LIST";
    public static final String jgF = "MEMBER_VIDEO_FULLSCREEN";
    public static final String jgG = "MEMBER_ENABLE_POST_PROCESS_EFFECT";
    public static final String jgH = "MEMBER_AUTO_OPTIMIZE";
    public static final String jgI = "MEMBER_AUTO_OPTIMIZE_TARGET_FPS";

    public itp() {
        super(cla.dIF);
    }

    @Override
    protected boolean a(iie iie2) {
        this.hnK = ((itp)iie2).hnK;
        return super.a(iie2);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.hnK = true;
        boolean bl2 = super.persistentPersist(sFPersistence);
        this.hnK = false;
        return bl2;
    }

    public bk bJa() {
        return (bk)this.hx(jgc);
    }

    public bk bJb() {
        return (bk)this.hx(jgd);
    }

    public bk bJc() {
        return (bk)this.hx(jge);
    }

    public lqt bJd() {
        return (lqt)this.hx(jgf);
    }

    public iqv bJe() {
        return (iqv)this.hx(jgg);
    }

    public iqv bJf() {
        return (iqv)this.hx(jgh);
    }

    public iqv bJg() {
        return (iqv)this.hx(jgi);
    }

    public lqt bJh() {
        return (lqt)this.hx(jgj);
    }

    public iqv bJi() {
        return (iqv)this.hx(jgk);
    }

    public iqv bJj() {
        return (iqv)this.hx(jgl);
    }

    public bk bJk() {
        return (bk)this.hx(jgm);
    }

    public bk bJl() {
        return (bk)this.hx(jgn);
    }

    public lqt bJm() {
        return (lqt)this.hx(jgo);
    }

    public lqt bJn() {
        return (lqt)this.hx(jgp);
    }

    public lqt bJo() {
        return (lqt)this.hx(jgq);
    }

    public bk bJp() {
        return (bk)this.hx(jgr);
    }

    public iqv bJq() {
        return (iqv)this.hx(jgs);
    }

    public lqt bJr() {
        return (lqt)this.hx(jgt);
    }

    public lqt bJs() {
        return (lqt)this.hx(jgu);
    }

    public lqt bJt() {
        return (lqt)this.hx(jgv);
    }

    public jt bJu() {
        return (jt)this.hx(jgw);
    }

    public jt bJv() {
        return (jt)this.hx(jgx);
    }

    public lqt bJw() {
        return (lqt)this.hx(jgy);
    }

    public jt bJx() {
        return (jt)this.hx(jgz);
    }

    public jt bJy() {
        return (jt)this.hx(jgA);
    }

    public jt bJz() {
        return (jt)this.hx(jgB);
    }

    public jt bJA() {
        return (jt)this.hx(jgC);
    }

    public fcz bJB() {
        return (fcz)this.hx(jgD);
    }

    public fcz bJC() {
        return (fcz)this.hx(jgE);
    }

    public lqt bJD() {
        return (lqt)this.hx(jgF);
    }

    public lqt bJE() {
        return (lqt)this.hx(jgG);
    }

    public bk bJF() {
        return (bk)this.hx(jgI);
    }

    public lqt bJG() {
        return (lqt)this.hx(jgH);
    }
}


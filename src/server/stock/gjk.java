// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gjk
extends hfa {
    private static final int dEy = 22;
    private static final int hpI = 8;
    private static final int hpJ = 30;
    private static final int hpK = 100;
    private final bcs aK;
    private final tu hpL;
    private itp hpM = null;
    private eyp hpN = null;
    private final hcz hpO = new avm(this);
    private final List hpP = kvs.cgy();
    private final List hpQ = kvs.cgy();
    private final List hpR = kvs.cgy();

    public gjk(bcs bcs2, String string, SFPoint sFPoint, int n2, itp itp2) {
        this(bcs2, string, sFPoint, new SFSize(n2, 1000), bcs2.kEz, itp2);
    }

    @Override
    protected void B() {
        this.hpM.bJC().gO().a(false, this.hpO);
        for (hcz hcz2 : this.hpP) {
            ((gcx)hcz2).unregister();
        }
        this.hpP.clear();
        for (hcz hcz2 : this.hpQ) {
            ((eow)hcz2).unregister();
        }
        this.hpQ.clear();
        for (hcz hcz2 : this.hpR) {
            ((sm)hcz2).unregister();
        }
        this.hpR.clear();
        super.B();
    }

    public gjk(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, tu tu2, itp itp2) {
        super((hnf)bcs2, string, sFPoint, sFSize, tu2);
        this.hpM = itp2;
        this.aK = bcs2;
        this.hpL = tu2;
        int n2 = tu2.Rc.Y;
        itp2.bJC().gO().a(true, this.hpO);
        this.a("MEMBER_MAXNUMDYNAMICLIGHTS", n2, itp2.bJa(), eab.eSV);
        this.a("MEMBER_MAXNUMBLOODSTAINS", n2 += 30, itp2.bJb(), eab.eSW);
        this.a("MEMBER_MAXNUMPARTICLES", n2 += 30, itp2.bJc(), eab.eSX);
        this.a("MEMBER_AUTO_OPTIMIZE", n2 += 30, itp2.bJG(), eab.eSY);
        this.a("MEMBER_AUTO_OPTIMIZE_TARGET_FPS", n2 += 30, itp2.bJF(), eab.eSZ);
        this.a("MEMBER_OBJECT_CLIPPING", n2 += 30, itp2.bJd(), eab.eTa);
        this.a("MEMBER_OBJECT_CLIPPING_MAX_SIZE_TO_CLIP", n2 += 30, itp2.bJe(), 1, 0.5f, eab.eTb);
        this.a("MEMBER_OBJECT_CLIPPING_MAX_FUNCTION_VALUE", n2 += 30, itp2.bJf(), 1, 0.5f, eab.eTc);
        this.a("MEMBER_OBJECT_MIN_DISTANCE_TO_CLIP", n2 += 30, itp2.bJg(), 1, 0.5f, eab.eTd);
        this.a("MEMBER_ENABLE_DISTANCE_ANIMATION_REDUCTION", n2 += 30, itp2.bJh(), eab.eTe);
        this.a("MEMBER_ANIMATION_DISTANCE_REDUCTION_START", n2 += 30, itp2.bJi(), 1, 1.0f, eab.eTf);
        this.a("MEMBER_ANIMATION_REDUCTION_PER_METER", n2 += 30, itp2.bJj(), 2, 0.01f, eab.eTg);
        this.a("MEMBER_VEGETATION_AREA_SIZE", n2 += 30, itp2.bJk(), eab.eTh);
        this.a("MEMBER_VEGETATION_DENSITY", n2 += 30, itp2.bJl(), eab.eTi);
        this.a("MEMBER_ENABLE_TRIPLE_BUFFERING", n2 += 30, itp2.bJm(), eab.eTj);
        this.a("MEMBER_WAIT_FOR_VSYNC", n2 += 30, itp2.bJn(), eab.eTk);
        this.a("MEMBER_ENABLE_ANTIALIASING", n2 += 30, itp2.bJo(), eab.eTl);
        this.a("MEMBER_ANTIALIASING_QUALITY", n2 += 30, itp2.bJp(), eab.eTm);
        this.a("MEMBER_GAMMA_CORRECTION", n2 += 30, itp2.bJq(), 2, 0.05f, eab.eTn);
        this.a("MEMBER_ENABLE_SHADOWS", n2 += 30, itp2.bJr(), eab.eTo);
        this.a("MEMBER_ENABLE_SCENERY_SHADOWS", n2 += 30, itp2.bJs(), eab.eTp);
        this.a("MEMBER_ENABLE_CHARACTER_SHADOWS", n2 += 30, itp2.bJt(), eab.eTq);
        this.a("MEMBER_SHADOW_QUALITY", n2 += 30, itp2.bJu(), eab.eTr);
        this.a("MEMBER_SHADOW_SMOOTHING", n2 += 30, itp2.bJv(), eab.eTs);
        this.a("MEMBER_ENABLE_DROP_SHADOWS", n2 += 30, itp2.bJw(), eab.eTt);
        this.a("MEMBER_SHADER_VERSION", n2 += 30, itp2.bJx(), eab.eTu);
        this.a("MEMBER_TEXTURE_QUALITY", n2 += 30, itp2.bJy(), eab.eTv);
        this.a("MEMBER_TEXTURE_FILTERING", n2 += 30, itp2.bJz(), eab.eTw);
        this.a("MEMBER_TEXTURE_ANISOTROPY_LEVEL", n2 += 30, itp2.bJA(), eab.eTx);
        this.a("MEMBER_ENABLE_POST_PROCESS_EFFECT", n2 += 30, itp2.bJE(), eab.eTy);
        this.a("MEMBER_VIDEO_FULLSCREEN", n2 += 30, itp2.bJD(), eab.eTz);
        this.hpN = this.a("MEMBER_VIDEO_RESOLUTION", n2 += 30, itp2.bJB(), itp2.bJC(), eab.eTA);
        n2 += 30;
    }

    private int beR() {
        return this.getWidth() - (this.hpL.Rc.X * 2 + 100 + this.hpL.Rd.X);
    }

    private gxf a(String string, int n2, bk bk2, aky aky2) {
        gxf gxf2 = new gxf(this.fvt, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.aK.baf, bk2, false);
        this.c(gxf2);
        int n3 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n3, n2), new SFSize(this.beR(), 22), this.aK.kDF, "");
        this.c(dck2);
        gcx gcx2 = new gcx(this, bk2, dck2, aky2);
        gcx2.w();
        this.hpP.add(gcx2);
        return gxf2;
    }

    private iza a(String string, int n2, bnf bnf2, int n3, double d2, aky aky2) {
        iza iza2 = new iza(this.fvt, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.aK.baf, bnf2, false, n3, d2);
        this.c(iza2);
        int n4 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n4, n2), new SFSize(this.beR(), 22), this.aK.kDF, "");
        this.c(dck2);
        eow eow2 = new eow(this, bnf2, dck2, aky2);
        eow2.w();
        this.hpQ.add(eow2);
        return iza2;
    }

    private ggp a(String string, int n2, iqv iqv2, int n3, float f2, aky aky2) {
        ggp ggp2 = new ggp(this.fvt, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.aK.baf, iqv2, false, n3, f2);
        this.c(ggp2);
        int n4 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n4, n2), new SFSize(this.beR(), 22), this.aK.kDF, "");
        this.c(dck2);
        sm sm2 = new sm(this, iqv2, dck2, aky2);
        sm2.w();
        this.hpR.add(sm2);
        return ggp2;
    }

    private gxf a(String string, int n2, bk bk2, hbe hbe2) {
        gxf gxf2 = new gxf(this.fvt, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.aK.baf, bk2, false);
        this.c(gxf2);
        int n3 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n3, n2), new SFSize(this.beR(), 22), this.aK.kDF, "");
        this.c(dck2);
        return gxf2;
    }

    private aed b(String string, int n2, bk bk2, aky aky2) {
        aed aed2 = new aed(this.fvt, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.aK.kEI, bk2);
        this.c(aed2);
        int n3 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n3, n2), new SFSize(this.beR(), 22), this.aK.kDF, "");
        this.c(dck2);
        gcx gcx2 = new gcx(this, bk2, dck2, aky2);
        gcx2.w();
        this.hpP.add(gcx2);
        return aed2;
    }

    private cpi a(String string, int n2, bnf bnf2, int n3, double d2, hbe hbe2) {
        cpi cpi2 = new cpi(this.fvt, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.aK.kEI, bnf2, n3, d2);
        this.c(cpi2);
        int n4 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n4, n2), new SFSize(this.beR(), 22), this.aK.kDF, hbe2.h());
        this.c(dck2);
        return cpi2;
    }

    private efn a(String string, int n2, iqv iqv2, int n3, float f2, hbe hbe2) {
        efn efn2 = new efn(this.fvt, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.aK.kEI, iqv2, n3, f2);
        this.c(efn2);
        int n4 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n4, n2), new SFSize(this.beR(), 22), this.aK.kDF, hbe2.h());
        this.c(dck2);
        return efn2;
    }

    private bfc a(String string, int n2, lqt lqt2, hbe hbe2) {
        bfc bfc2 = new bfc(this.aK, null, new SFPoint(this.hpL.Rc.X + 100 - this.aK.gkd.ftk.ang.W, n2), new SFSize(this.aK.gkd.ftk.ang.W + this.aK.gkd.inz + this.beR(), 22), this.aK.gkd, lqt2, hbe2.h());
        this.c(bfc2);
        return bfc2;
    }

    private amp a(String string, int n2, jt jt2, hbe hbe2) {
        amp amp2 = new amp(this.aK, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.aK.kER, this.aK.kEO, 100, jt2);
        this.c(amp2);
        int n3 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n3, n2), new SFSize(this.beR(), 22), this.aK.kDF, hbe2.h());
        this.c(dck2);
        return amp2;
    }

    private void beS() {
        assert (this.hpN != null);
        assert (this.hpM != null);
        this.hpN.fIx.clear();
        List list = fip.iZ(this.hpM.bJC().getValue());
        int n2 = fip.a(list, this.hpM.bJB().getValue(), false);
        assert (!list.isEmpty());
        for (String string : list) {
            this.hpN.fIx.aV(string);
        }
        assert (n2 >= 0);
        if (n2 < 0) {
            n2 = 0;
        }
        this.hpN.aJK.qR(n2);
    }

    private eyp a(String string, int n2, fcz fcz2, fcz fcz3, hbe hbe2) {
        Object object2;
        eyp eyp2 = new eyp(this.aK, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.aK.kER, this.aK.kEO, 100, new lap(this, fcz2));
        List list = fip.iZ(fcz3.getValue());
        int n3 = fip.a(list, fcz2.getValue(), false);
        if (n3 < 0) {
            n3 = 0;
        }
        assert (!list.isEmpty());
        for (Object object2 : list) {
            eyp2.fIx.aV((String)object2);
        }
        eyp2.aJK.qR(n3);
        this.c(eyp2);
        int n4 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        object2 = new dck(this.fvt, null, new SFPoint(n4, n2), new SFSize(this.beR(), 22), this.aK.kDF, hbe2.h());
        this.c((eqi)object2);
        return eyp2;
    }

    static /* synthetic */ eyp a(gjk gjk2) {
        return gjk2.hpN;
    }

    static /* synthetic */ void b(gjk gjk2) {
        gjk2.beS();
    }
}


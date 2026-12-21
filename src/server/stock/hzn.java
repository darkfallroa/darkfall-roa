// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hzn
extends hfa {
    private static final int dEy = 22;
    private static final int hpI = 8;
    private static final int hpJ = 30;
    private static final int hpK = 100;
    private final bcs aK;
    private final tu hpL;
    private ghc iHe = null;
    private final List hpP = kvs.cgy();

    public hzn(bcs bcs2, String string, SFPoint sFPoint, int n2, ghc ghc2) {
        this(bcs2, string, sFPoint, new SFSize(n2, 1000), bcs2.kEz, ghc2);
    }

    @Override
    protected void B() {
        for (bqh bqh2 : this.hpP) {
            bqh2.unregister();
        }
        this.hpP.clear();
        super.B();
    }

    public hzn(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, tu tu2, ghc ghc2) {
        super((hnf)bcs2, string, sFPoint, sFSize, tu2);
        this.iHe = ghc2;
        this.aK = bcs2;
        this.hpL = tu2;
        int n2 = tu2.Rc.Y;
        this.a("MEMBER_MAX_NUM_3D_SOUNDS", n2, ghc2.bec(), eab.eTB);
        this.a("MEMBER_AMBIENCE_VOLUME", n2 += 30, ghc2.bed(), eab.eTC);
        this.a("MEMBER_HITSOUND_ENABLED", n2 += 30, ghc2.bee(), eab.eTD);
        this.a("MEMBER_PRIVATE_MESSAGE_SOUND_ENABLED", n2 += 30, ghc2.bef(), eab.eTE);
        this.a("MEMBER_SOUND_VOLUME", n2 += 30, ghc2.beg(), eab.eTF);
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
        bqh bqh2 = new bqh(this, bk2, dck2, aky2);
        bqh2.w();
        this.hpP.add(bqh2);
        return gxf2;
    }

    private bfc a(String string, int n2, lqt lqt2, hbe hbe2) {
        bfc bfc2 = new bfc(this.aK, null, new SFPoint(this.hpL.Rc.X + 100 - this.aK.gkd.ftk.ang.W, n2), new SFSize(this.aK.gkd.ftk.ang.W + this.aK.gkd.inz + this.beR(), 22), this.aK.gkd, lqt2, hbe2.h());
        this.c(bfc2);
        return bfc2;
    }
}


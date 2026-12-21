// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class kdr
extends iej {
    private final bfa[] klb;
    public hcz brA = new hnh(this);

    public kdr(bcs bcs2) {
        this(bcs2, kdr.p(bcs2));
    }

    private kdr(bcs bcs2, bfa[] bfaArray) {
        super(bcs2, null, "WORLDMAP", 286, fti.gSN, kdr.a(bfaArray));
        this.klb = bfaArray;
        this.k(true);
    }

    @Override
    protected void ah() {
        this.k(false);
        super.ah();
    }

    @Override
    protected egc jT() {
        SFSize sFSize = kdr.o(this.Ud);
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgw, sFSize);
        bfa bfa2 = this.klb[this.iMP.getValue()];
        cuv cuv2 = new cuv(this.Ud, (String)null, sFPoint, sFSize, kdr.o(this.Ud), new kjb(this), this.hasAttribute(256), this.brA, this.a(bfa2));
        bfg bfg2 = new bfg(this.Ud, null, SFPoint.ZERO, sFSize.i(cuv2.aBW().ggb.iWk.Tl.bIy()), bfa2.Scale, bfa2.col, this.iMP);
        cuv2.y(bfg2);
        return cuv2;
    }

    @Override
    protected void bZ(boolean bl2) {
        if (this.aGQ()) {
            SFPoint sFPoint;
            bfa bfa2 = this.klb[this.iMP.getValue()];
            egc egc2 = this.aGP();
            hiq hiq2 = (hiq)egc2.bTL();
            egc2.e(this.a(bfa2));
            SFPoint sFPoint2 = hiq2.Se().getCenterPoint();
            if (bl2 && hiq2.contains(sFPoint = hiq2.aFW())) {
                sFPoint2 = sFPoint;
            }
            hiq2.a(bfa2.Scale, bfa2.col, sFPoint2);
        }
    }

    private static SFSize o(bcs bcs2) {
        SFSize sFSize = ((lzk)bcs2.byg.kiw.bz((int)0, (int)0)).ang;
        sFSize = sFSize.h(bcs2.byJ.ggb.iWk.Tl.bIy());
        return sFSize;
    }

    private hbe a(bfa bfa2) {
        hbe hbe2 = eab.eUG.a(bfa2.bkL);
        return hbe2;
    }

    private static bfa[] p(bcs bcs2) {
        koy[] koyArray = new koy[]{new koy(1.0f, bcs2.byg.kiw), new koy(1.1f, bcs2.byg.kiw), new koy(1.2f, bcs2.byg.kiw), new koy(1.3f, bcs2.byg.kiw), new koy(1.4f, bcs2.byg.kiw), new koy(1.5f, bcs2.byg.kiw), new koy(0.8f, bcs2.byg.kix), new koy(0.9f, bcs2.byg.kix), new koy(1.0f, bcs2.byg.kix), new koy(1.1f, bcs2.byg.kix), new koy(1.2f, bcs2.byg.kix), new koy(1.3f, bcs2.byg.kix), new koy(1.4f, bcs2.byg.kix), new koy(1.5f, bcs2.byg.kix), new koy(0.8f, bcs2.byg.kiy), new koy(0.9f, bcs2.byg.kiy), new koy(1.0f, bcs2.byg.kiy), new koy(1.1f, bcs2.byg.kiy), new koy(1.2f, bcs2.byg.kiy), new koy(1.3f, bcs2.byg.kiy), new koy(1.4f, bcs2.byg.kiy), new koy(1.5f, bcs2.byg.kiy), new koy(0.8f, bcs2.byg.kiz), new koy(0.9f, bcs2.byg.kiz), new koy(1.0f, bcs2.byg.kiz), new koy(1.1f, bcs2.byg.kiz), new koy(1.2f, bcs2.byg.kiz), new koy(1.3f, bcs2.byg.kiz), new koy(1.4f, bcs2.byg.kiz), new koy(1.5f, bcs2.byg.kiz), new koy(0.8f, bcs2.byg.kiA), new koy(0.9f, bcs2.byg.kiA), new koy(1.0f, bcs2.byg.kiA), new koy(1.1f, bcs2.byg.kiA), new koy(1.2f, bcs2.byg.kiA), new koy(1.3f, bcs2.byg.kiA), new koy(1.4f, bcs2.byg.kiA), new koy(1.5f, bcs2.byg.kiA), new koy(1.6f, bcs2.byg.kiA), new koy(1.7f, bcs2.byg.kiA), new koy(1.8f, bcs2.byg.kiA), new koy(1.9f, bcs2.byg.kiA), new koy(2.0f, bcs2.byg.kiA), new koy(2.1f, bcs2.byg.kiA), new koy(2.2f, bcs2.byg.kiA), new koy(2.3f, bcs2.byg.kiA), new koy(2.4f, bcs2.byg.kiA), new koy(2.5f, bcs2.byg.kiA), new koy(2.6f, bcs2.byg.kiA), new koy(2.7f, bcs2.byg.kiA), new koy(2.8f, bcs2.byg.kiA), new koy(2.9f, bcs2.byg.kiA), new koy(3.0f, bcs2.byg.kiA)};
        float f2 = koyArray[0].cdI();
        float f3 = koyArray[koyArray.length - 1].cdI();
        float f4 = 1.0f;
        float f5 = f3 / f2;
        ArrayList<bfa> arrayList = new ArrayList<bfa>();
        for (int i2 = 0; i2 < koyArray.length; ++i2) {
            koy koy2 = koyArray[i2];
            float f6 = koy2.cdI();
            float f7 = (f6 - f2) / (f3 - f2);
            assert (f7 >= 0.0f && f7 <= 1.0f);
            float f8 = f4 + (f5 - f4) * f7;
            hrq hrq2 = new hrq(f8);
            arrayList.add(new bfa(bcs2.byg.c(koy2.col), hrq2, koy2.Scale, koy2.col));
        }
        bfa[] bfaArray = new bfa[arrayList.size()];
        return arrayList.toArray(bfaArray);
    }

    private static bk a(bfa[] bfaArray) {
        ksx ksx2 = new ksx(0, bfaArray.length - 1, 1);
        dfq dfq2 = ksx2.cfY();
        dfq2.l(kdr.b(bfaArray));
        return dfq2;
    }

    private static int b(bfa[] bfaArray) {
        for (int i2 = 0; i2 < bfaArray.length; ++i2) {
            if (bfaArray[i2].Scale != 1.0f) continue;
            return i2;
        }
        return -1;
    }

    private void k(boolean bl2) {
        this.Ud.cN().gN.a(bl2, fti.gSR, this.iMS);
        this.Ud.cN().gN.a(bl2, fti.gSS, this.iMT);
    }
}


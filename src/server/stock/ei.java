// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ei
extends ids {
    private final lzd hg;
    private boolean Initialized;

    public static SFSize a(hnf hnf2, lzd lzd2, lzk lzk2, az[] azArray, az az2) {
        int n2;
        int n3 = lzk2 == null ? 0 : lzk2.ang.W;
        for (n2 = 0; n2 < azArray.length; ++n2) {
            if (azArray[n2].bC.dd instanceof hbq) {
                if (n3 >= lzd2.cLu) continue;
                n3 = lzd2.cLu;
                continue;
            }
            SFSize sFSize = hnf2.b(azArray[n2].bC.dd.axJ, azArray[n2].bD);
            azArray[n2].bE = sFSize.H;
            if (n3 >= sFSize.W) continue;
            n3 = sFSize.W;
        }
        if (az2 != null) {
            if (az2.bC.dd instanceof hbq) {
                if (n3 < lzd2.cLu) {
                    n3 = lzd2.cLu;
                }
            } else {
                SFSize sFSize = hnf2.b(az2.bC.dd.axJ, az2.bD);
                az2.bE = sFSize.H;
                if (n3 < sFSize.W) {
                    n3 = sFSize.W;
                }
            }
        }
        n2 = lzk2 == null ? 0 : lzk2.ang.H;
        for (int i2 = 0; i2 < azArray.length; ++i2) {
            azArray[i2].bE = azArray[i2].bC.dd instanceof hbq ? hnf2.c(azArray[i2].bC.dd.axJ, azArray[i2].bD, true, n3, true) : hnf2.b((dhe)azArray[i2].bC.dd.axJ, (String)azArray[i2].bD).H;
            n2 += azArray[i2].bE;
        }
        if (az2 != null) {
            az2.bE = az2.bC.dd instanceof hbq ? hnf2.c(az2.bC.dd.axJ, az2.bD, true, n3, true) : hnf2.b((dhe)az2.bC.dd.axJ, (String)az2.bD).H;
            n2 += az2.bE;
        }
        return new SFSize(lzd2.cIa.W + n3 + lzd2.cIa.W, lzd2.cIa.H + n2 + lzd2.cIa.H);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
    }

    @Override
    public void B() {
        assert (this.Initialized);
        super.B();
        this.Initialized = false;
    }

    public ei(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lzd lzd2, lzk lzk2, az[] azArray, az az2) {
        super(hnf2, string, sFPoint, sFSize, lzd2.Rb);
        ifs ifs2;
        this.hg = lzd2;
        int n2 = this.hg.cIa.H;
        int n3 = this.getWidth() - this.hg.cIa.W * 2;
        if (az2 != null) {
            ifs2 = new dck(this.fvt, null, new SFPoint(this.hg.cIa.W, n2), new SFSize(n3, az2.bE), az2.bC.dd, az2.bD);
            this.c(ifs2);
            n2 += az2.bE;
        }
        if (lzk2 != null) {
            ifs2 = new att(this.fvt, (String)null, new SFPoint(this.hg.cIa.W, n2), null, lzk2);
            this.c(ifs2);
            n2 += lzk2.ang.H;
        }
        for (int i2 = 0; i2 < azArray.length; ++i2) {
            dck dck2 = new dck(this.fvt, null, new SFPoint(this.hg.cIa.W, n2), new SFSize(n3, azArray[i2].bE), azArray[i2].bC.dd, azArray[i2].bD);
            this.c(dck2);
            n2 += azArray[i2].bE;
        }
    }
}


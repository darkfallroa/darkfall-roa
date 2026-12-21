// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class azm
extends iej {
    private static final int bry = kvr.bry;
    private final cum[] brz;
    public hcz brA = new jiw(this);

    public azm(bcs bcs2) {
        this(bcs2, azm.c(bcs2));
    }

    private azm(bcs bcs2, cum[] cumArray) {
        super(bcs2, null, "MINIMAP", 319, fti.gSF, azm.a(cumArray));
        this.brz = cumArray;
        this.k(true);
    }

    @Override
    protected void ah() {
        this.k(false);
        super.ah();
    }

    @Override
    protected egc jT() {
        SFSize sFSize = this.Ud.byg.kcz;
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgx, sFSize);
        cum cum2 = this.brz[this.iMP.getValue()];
        kji kji2 = new kji(this.Ud, (String)null, sFPoint, sFSize, new kjb(this), this.hasAttribute(256), this.brA, this.a(cum2));
        khq khq2 = new khq(this.Ud, null, SFPoint.ZERO, sFSize.i(kji2.aBW().ggb.iWk.Tl.bIy()), cum2.Scale, cum2.eaf);
        kji2.y(khq2);
        return kji2;
    }

    @Override
    protected void bZ(boolean bl2) {
        if (this.aGQ()) {
            cum cum2 = this.brz[this.iMP.getValue()];
            egc egc2 = this.aGP();
            hiq hiq2 = (hiq)egc2.bTL();
            egc2.e(this.a(cum2));
            hiq2.a(cum2.Scale, cum2.eaf, null);
        }
    }

    private final hbe a(cum cum2) {
        hbe hbe2 = eab.eUB.a(cum2.bkL);
        return hbe2;
    }

    private static cum[] c(bcs bcs2) {
        int n2 = bry + hip.idM.W + bry;
        int n3 = bry + hip.idM.H + bry;
        lgp lgp2 = new lgp(n3, n2);
        for (int i2 = 0; i2 < n3; ++i2) {
            for (int i3 = 0; i3 < n2; ++i3) {
                lzk lzk2 = azm.a(bcs2, i3, i2);
                lgp2.a(i2, i3, lzk2);
            }
        }
        return new cum[]{azm.a(0.6f, lgp2), azm.a(0.65f, lgp2), azm.a(0.7f, lgp2), azm.a(0.75f, lgp2), azm.a(0.8f, lgp2), azm.a(0.85f, lgp2), azm.a(0.9f, lgp2), azm.a(1.0f, lgp2), azm.a(1.1f, lgp2), azm.a(1.2f, lgp2), azm.a(1.3f, lgp2), azm.a(1.4f, lgp2), azm.a(1.6f, lgp2), azm.a(1.8f, lgp2), azm.a(2.0f, lgp2), azm.a(2.25f, lgp2), azm.a(2.5f, lgp2), azm.a(2.75f, lgp2), azm.a(3.0f, lgp2)};
    }

    private static cum a(float f2, lgp lgp2) {
        return new cum(new aj(f2), f2, lgp2);
    }

    private static lzk a(bcs bcs2, int n2, int n3) {
        if (n2 < bry || n2 >= bry + hip.idM.W || n3 < bry || n3 >= bry + hip.idM.H) {
            if (n2 == bry - 1) {
                if (n3 == bry - 1) {
                    return bcs2.byg.kdg;
                }
                if (n3 == bry + hip.idM.H) {
                    return bcs2.byg.kdb;
                }
                if (n3 >= bry && n3 < bry + hip.idM.H) {
                    return bcs2.byg.kdd;
                }
            } else if (n2 == bry + hip.idM.W) {
                if (n3 == bry - 1) {
                    return bcs2.byg.kde;
                }
                if (n3 == bry + hip.idM.H) {
                    return bcs2.byg.kcZ;
                }
                if (n3 >= bry && n3 < bry + hip.idM.H) {
                    return bcs2.byg.kdc;
                }
            } else if (n2 >= bry && n2 < bry + hip.idM.W) {
                if (n3 == bry - 1) {
                    return bcs2.byg.kdf;
                }
                if (n3 == bry + hip.idM.H) {
                    return bcs2.byg.kda;
                }
            }
            return bcs2.byg.kdh;
        }
        return (lzk)bcs2.byg.kiB.bz(n3 -= bry, n2 -= bry);
    }

    private static bk a(cum[] cumArray) {
        ksx ksx2 = new ksx(0, cumArray.length - 1, 1);
        dfq dfq2 = ksx2.cfY();
        dfq2.l(azm.b(cumArray));
        return dfq2;
    }

    private static int b(cum[] cumArray) {
        for (int i2 = 0; i2 < cumArray.length; ++i2) {
            if (cumArray[i2].Scale != 1.0f) continue;
            return i2;
        }
        return -1;
    }

    private void k(boolean bl2) {
        this.Ud.cN().gN.a(bl2, fti.gSP, this.iMS);
        this.Ud.cN().gN.a(bl2, fti.gSQ, this.iMT);
    }
}


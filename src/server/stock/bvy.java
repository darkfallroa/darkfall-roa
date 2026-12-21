// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;

public class bvy {
    private static SFMovementSpeedInfo dai = null;
    private bkw daj;
    private boolean dak = false;
    private eog dal = null;
    private int acs = -1;
    private int dam = 1;
    private float dan = 0.0f;
    private float dao = 0.0f;
    private exx dap = null;
    public static final int daq = 0;
    public static final int dar = 1;
    public static final int das = 2;
    public static final int dat = 3;
    public static final int dau = 4;
    public static final int dav = 5;

    public bvy(bkw bkw2) {
        if (dai == null) {
            dai = lji.KU(lft.kYg);
            assert (dai != null);
        }
        this.daj = bkw2;
    }

    public int b(exx exx2) {
        if (!this.dak) {
            return 0;
        }
        if (exx2.aQa == null) {
            return 0;
        }
        if (this.dal == null) {
            this.acs = exx2.aQa.vS;
            return 0;
        }
        this.dap = exx2;
        drx drx2 = this.daj.bKm();
        if (drx2 == null) {
            return 0;
        }
        if (drx2.iH() == null) {
            return 0;
        }
        keb keb2 = drx2.iH().LI();
        if (keb2 == null) {
            return 0;
        }
        this.dam = this.dap.aQa.vS - this.acs;
        this.dao = this.dan / (float)this.dam;
        this.acs = this.dap.aQa.vS;
        if (keb2.bXH() == 3) {
            switch (keb2.aYH()) {
                case 6: {
                    return this.d(keb2);
                }
                case 3: {
                    return this.e(keb2);
                }
                case 7: {
                    return this.f(keb2);
                }
                case 2: {
                    return this.g(keb2);
                }
            }
        }
        beo beo2 = (beo)drx2;
        return 0;
    }

    private int d(keb keb2) {
        switch (keb2.aYG()) {
            default: 
        }
        return 0;
    }

    private int e(keb keb2) {
        return 0;
    }

    private int f(keb keb2) {
        return 0;
    }

    private int g(keb keb2) {
        return 0;
    }
}


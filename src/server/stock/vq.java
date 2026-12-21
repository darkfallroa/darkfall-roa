// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class vq
extends hsc {
    private final fek Uc;
    private final bcs Ud;
    private final SFGUID NS;
    private final ljj[] Ue;
    private final hcz Uf = new ce(this);
    static final /* synthetic */ boolean s;

    public vq(bcs bcs2, SFGUID sFGUID, int n2, hbe[] hbeArray, String string, hbe hbe2, hbe hbe3) {
        if (!s && sFGUID == null) {
            throw new AssertionError();
        }
        this.Ud = bcs2;
        this.NS = sFGUID;
        this.Ue = new ljj[hbeArray.length];
        for (int i2 = 0; i2 < this.Ue.length; ++i2) {
            this.Ue[i2] = new ljj(hbeArray[i2]);
        }
        this.Uc = new fek(this.Ud, string, hbe2, hbe3, this.Ue, this.Ue[n2], this.Uf);
        this.Uc.aGS();
    }

    @Override
    protected void ah() {
        this.Uc.hA(false);
    }

    static /* synthetic */ fek a(vq vq2) {
        return vq2.Uc;
    }

    static /* synthetic */ ljj[] b(vq vq2) {
        return vq2.Ue;
    }

    static /* synthetic */ SFGUID c(vq vq2) {
        return vq2.NS;
    }

    static /* synthetic */ bcs d(vq vq2) {
        return vq2.Ud;
    }

    static {
        s = !hwz.class.desiredAssertionStatus();
    }
}


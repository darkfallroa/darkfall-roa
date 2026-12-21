// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lof {
    private static final double lpq = 1000000.0;
    private SFGUID IW = null;
    private int EffectType = 0;
    private int hQ = 0;
    private double lpr = 0.0;
    private double lps = 0.0;
    private int[] lpt = null;

    public SFGUID bDC() {
        return this.IW;
    }

    public void jU(SFGUID sFGUID) {
        this.IW = sFGUID;
    }

    public int es() {
        return this.EffectType;
    }

    public void ab(int n2) {
        this.EffectType = n2;
    }

    public final int BO() {
        return this.hQ;
    }

    public final void lR(int n2) {
        this.hQ = n2;
    }

    public final double coF() {
        return this.lpr;
    }

    public final void cg(double d2) {
        this.lpr = d2;
    }

    public final double coG() {
        return this.lps;
    }

    public final void ch(double d2) {
        this.lps = d2;
    }

    public final void Lu(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (this.Lx(n2) >= 0) {
            return;
        }
        if (this.lpt == null) {
            this.lpt = new int[]{n2};
        } else {
            int[] nArray = new int[this.lpt.length + 1];
            System.arraycopy(this.lpt, 0, nArray, 0, this.lpt.length);
            nArray[this.lpt.length] = n2;
            this.lpt = nArray;
        }
    }

    public final boolean Lv(int n2) {
        return this.Lx(n2) >= 0;
    }

    public final lof coH() {
        lof lof2 = new lof();
        lof2.jU(this.IW);
        lof2.ab(this.EffectType);
        lof2.lR(this.hQ);
        lof2.cg(this.lpr);
        lof2.ch(this.lps);
        return lof2;
    }

    public final boolean equals(Object object) {
        if (object instanceof lof) {
            lof lof2 = (lof)object;
            return this.b(lof2.bDC(), lof2.es(), lof2.BO(), lof2.coF());
        }
        return false;
    }

    public final boolean b(SFGUID sFGUID, int n2, int n3, double d2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (n3 > 0);
        assert (d2 > 0.0);
        if (!sFGUID.equals(this.IW)) {
            return false;
        }
        if (n2 != this.EffectType) {
            return false;
        }
        if (n3 != this.hQ) {
            return false;
        }
        return d2 == this.lpr;
    }

    public final double coI() {
        if (this.lps == -2.0) {
            return this.lpr + 1000000.0;
        }
        return this.lpr + this.lps;
    }

    public final lzk coJ() {
        assert (this.EffectType > 0);
        dux dux2 = hsj.bvG();
        int n2 = this.EffectType;
        bei bei2;
        while ((bei2 = (bei)dux2.pi(n2)).kS() == null) {
            if (bei2.getType() == 0) {
                return null;
            }
            n2 = dux2.ph(n2);
        }
        return bei2.kS();
    }

    public final String getEffectName() {
        return hsj.bvG().getName(this.EffectType);
    }

    public final hbe coK() {
        return new fsj(this.getEffectName());
    }

    public final int coL() {
        assert (this.lpt != null);
        return this.lpt.length;
    }

    public final void Lw(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (this.lpt == null) {
            return;
        }
        int n3 = this.Lx(n2);
        if (n3 < 0) {
            return;
        }
        int[] nArray = new int[this.lpt.length - 1];
        int n4 = 0;
        int n5 = this.lpt.length;
        for (int i2 = 0; i2 < n5; ++i2) {
            if (i2 == n3) continue;
            nArray[n4] = this.lpt[i2];
            ++n4;
        }
        this.lpt = nArray;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFModifierInfo: CauseObjectGUID=");
        stringBuilder.append(this.IW);
        stringBuilder.append(" Effect='");
        stringBuilder.append(this.getEffectName());
        stringBuilder.append("' SessionID=");
        stringBuilder.append(this.hQ);
        stringBuilder.append(" EffectStartTime=");
        stringBuilder.append(this.lpr);
        stringBuilder.append(" EffectDurationTime=");
        stringBuilder.append(this.lps);
        stringBuilder.append(" EffectExpirationTime=");
        stringBuilder.append(this.coI());
        return stringBuilder.toString();
    }

    private int Lx(int n2) {
        if (this.lpt != null) {
            int n3 = this.lpt.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (this.lpt[i2] != n2) continue;
                return i2;
            }
        }
        return -1;
    }
}


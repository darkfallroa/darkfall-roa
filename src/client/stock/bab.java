// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class bab {
    private static final double hjr = 1000000.0;
    private SFGUID hjk = null;
    private int EffectType = 0;
    private int hjo = 0;
    private double hjs = 0.0;
    private double hjt = 0.0;
    private int[] hju = null;

    public SFGUID cip() {
        return this.hjk;
    }

    public void aiv(SFGUID sFGUID) {
        this.hjk = sFGUID;
    }

    public int cff() {
        return this.EffectType;
    }

    public void ans(int n) {
        this.EffectType = n;
    }

    public final int cjh() {
        return this.hjo;
    }

    public final void apb(int n) {
        this.hjo = n;
    }

    public final double cji() {
        return this.hjs;
    }

    public final void abd(double d) {
        this.hjs = d;
    }

    public final double cjj() {
        return this.hjt;
    }

    public final void abe(double d) {
        this.hjt = d;
    }

    public final void apc(int n) {
        if (n <= 0) {
            return;
        }
        if (this.apf(n) >= 0) {
            return;
        }
        if (this.hju == null) {
            this.hju = new int[]{n};
        } else {
            int[] nArray = new int[this.hju.length + 1];
            System.arraycopy(this.hju, 0, nArray, 0, this.hju.length);
            nArray[this.hju.length] = n;
            this.hju = nArray;
        }
    }

    public final boolean apd(int n) {
        return this.apf(n) >= 0;
    }

    public final bab cjk() {
        bab bab2 = new bab();
        bab2.aiv(this.hjk);
        bab2.ans(this.EffectType);
        bab2.apb(this.hjo);
        bab2.abd(this.hjs);
        bab2.abe(this.hjt);
        return bab2;
    }

    public final boolean equals(Object object) {
        if (object instanceof bab) {
            bab bab2 = (bab)object;
            return this.aab(bab2.cip(), bab2.cff(), bab2.cjh(), bab2.cji());
        }
        return false;
    }

    public final boolean aab(SFGUID sFGUID, int n, int n2, double d) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (n2 > 0);
        assert (d > 0.0);
        if (!sFGUID.equals(this.hjk)) {
            return false;
        }
        if (n != this.EffectType) {
            return false;
        }
        if (n2 != this.hjo) {
            return false;
        }
        return d == this.hjs;
    }

    public final double cjl() {
        if (this.hjt == -2.0) {
            return this.hjs + 1000000.0;
        }
        return this.hjs + this.hjt;
    }

    public final nkh cjm() {
        assert (this.EffectType > 0);
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbv();
        int n = this.EffectType;
        nfl nfl2;
        while ((nfl2 = (nfl)sFListItemTree.dxj(n)).fja() == null) {
            if (nfl2.getType() == 0) {
                return null;
            }
            n = sFListItemTree.dxi(n);
        }
        return nfl2.fja();
    }

    public final String cjn() {
        return SFGamelogicInfo.sbv().dww(this.EffectType);
    }

    public final nlg cjo() {
        return new nmc(this.cjn());
    }

    public final int cjp() {
        assert (this.hju != null);
        return this.hju.length;
    }

    public final void ape(int n) {
        if (n <= 0) {
            return;
        }
        if (this.hju == null) {
            return;
        }
        int n2 = this.apf(n);
        if (n2 < 0) {
            return;
        }
        int[] nArray = new int[this.hju.length - 1];
        int n3 = 0;
        int n4 = this.hju.length;
        for (int i = 0; i < n4; ++i) {
            if (i == n2) continue;
            nArray[n3] = this.hju[i];
            ++n3;
        }
        this.hju = nArray;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFModifierInfo: CauseObjectGUID=");
        stringBuilder.append(this.hjk);
        stringBuilder.append(" Effect='");
        stringBuilder.append(this.cjn());
        stringBuilder.append("' SessionID=");
        stringBuilder.append(this.hjo);
        stringBuilder.append(" EffectStartTime=");
        stringBuilder.append(this.hjs);
        stringBuilder.append(" EffectDurationTime=");
        stringBuilder.append(this.hjt);
        stringBuilder.append(" EffectExpirationTime=");
        stringBuilder.append(this.cjl());
        return stringBuilder.toString();
    }

    private int apf(int n) {
        if (this.hju != null) {
            int n2 = this.hju.length;
            for (int i = 0; i < n2; ++i) {
                if (this.hju[i] != n) continue;
                return i;
            }
        }
        return -1;
    }
}


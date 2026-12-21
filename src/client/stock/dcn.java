// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dcn
extends dca {
    public int tmq = Integer.MIN_VALUE;
    public int tmr = Integer.MIN_VALUE;
    public int tms = Integer.MIN_VALUE;
    public int tmt = Integer.MIN_VALUE;
    public int tmu = Integer.MIN_VALUE;
    public int tmv = Integer.MIN_VALUE;

    @Override
    public Object clone() {
        return super.clone();
    }

    public void bop(int n) {
        if (this.tmq < n) {
            this.tmq = n;
        }
    }

    public void boq(int n) {
        if (this.tmr < n) {
            this.tmr = n;
        }
    }

    public void bor(int n) {
        if (this.tms < n) {
            this.tms = n;
        }
    }

    public void bos(int n) {
        if (this.tmt < n) {
            this.tmt = n;
        }
    }

    public void bot(int n) {
        if (this.tmu < n) {
            this.tmu = n;
        }
    }

    public void bou(int n) {
        if (this.tmv < n) {
            this.tmv = n;
        }
    }
}


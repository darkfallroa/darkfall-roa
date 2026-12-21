// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dcp
extends dca {
    public int tna = Integer.MIN_VALUE;
    public int tnb = Integer.MIN_VALUE;
    public int tnc = Integer.MIN_VALUE;

    @Override
    public Object clone() {
        return super.clone();
    }

    public void boy(int n) {
        if (this.tna < n) {
            this.tna = n;
        }
    }

    public void boz(int n) {
        if (this.tnb < n) {
            this.tnb = n;
        }
    }

    public void bpa(int n) {
        if (this.tnc < n) {
            this.tnc = n;
        }
    }
}


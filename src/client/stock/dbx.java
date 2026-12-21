// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dbx
extends dca {
    public int tkd = Integer.MIN_VALUE;
    public int tke = Integer.MIN_VALUE;
    public int tkf = Integer.MIN_VALUE;

    @Override
    public Object clone() {
        return super.clone();
    }

    public void bnq(int n) {
        if (this.tkd < n) {
            this.tkd = n;
        }
    }

    public void bnr(int n) {
        if (this.tke < n) {
            this.tke = n;
        }
    }

    public void bns(int n) {
        if (this.tkf < n) {
            this.tkf = n;
        }
    }
}


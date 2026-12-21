// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dcr
extends dca {
    public int tni = Integer.MAX_VALUE;
    public int tnj = Integer.MAX_VALUE;
    public int tnk = Integer.MAX_VALUE;
    public int tnl = Integer.MAX_VALUE;

    @Override
    public Object clone() {
        return super.clone();
    }

    public void bpf(int n) {
        if (this.tni < n) {
            this.tni = n;
        }
    }

    public void bpg(int n) {
        if (this.tnj < n) {
            this.tnj = n;
        }
    }

    public void bph(int n) {
        if (this.tnk < n) {
            this.tnk = n;
        }
    }

    public void bpi(int n) {
        if (this.tnl < n) {
            this.tnl = n;
        }
    }
}


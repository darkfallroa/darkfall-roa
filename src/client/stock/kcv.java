// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kcv
extends kco {
    private boolean[] axqc = new boolean[0];
    private int axqd = -1;

    public kcv(lgs lgs2) {
        super(lgs2);
    }

    @Override
    protected void lxh() {
        super.lxh();
    }

    @Override
    protected void pbt() {
        int n = Math.min(this.pbx(), this.axqc.length);
        boolean[] blArray = new boolean[n];
        System.arraycopy(this.axqc, 0, blArray, 0, n);
        this.axqc = blArray;
        if (this.axqd >= this.axqc.length) {
            this.axqd = this.axqc.length - 1;
        }
    }

    @Override
    protected boolean dej(int n) {
        return this.axqc[n];
    }

    @Override
    protected boolean abj(int n, boolean bl) {
        if (bl) {
            if (n < this.axqd) {
                --this.axqd;
                while (n < this.axqd) {
                    this.axqc[n] = true;
                    --this.axqd;
                }
            } else if (n > this.axqd) {
                ++this.axqd;
                while (n > this.axqd) {
                    this.axqc[n] = true;
                    ++this.axqd;
                }
            }
        } else {
            this.axqd = n;
            this.axqc[n] = !this.axqc[n];
        }
        return true;
    }

    @Override
    protected boolean bfi(boolean bl) {
        return this.aat(false, bl);
    }

    @Override
    protected boolean bfj(boolean bl) {
        return this.aat(true, bl);
    }

    @Override
    protected int pbv() {
        return this.del(-1);
    }

    @Override
    protected int dek(int n) {
        assert (n >= 0 && n < this.axqc.length);
        return this.del(n);
    }

    @Override
    protected int pbw() {
        return this.axqd;
    }

    private boolean aat(boolean bl, boolean bl2) {
        boolean bl3 = false;
        for (int i = 0; i < this.axqc.length; ++i) {
            if (this.axqc[i] == bl) continue;
            if (!bl2) {
                this.axqc[i] = bl;
            }
            bl3 = true;
        }
        return bl3;
    }

    private int del(int n) {
        for (int i = n + 1; i < this.axqc.length; ++i) {
            if (!this.axqc[i]) continue;
            return i;
        }
        return -1;
    }
}


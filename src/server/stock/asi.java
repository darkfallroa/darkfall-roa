// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class asi
extends kfp {
    private boolean[] bad = new boolean[0];
    private int bae = -1;

    public asi(fxg fxg2) {
        super(fxg2);
    }

    @Override
    protected void ah() {
        super.ah();
    }

    @Override
    protected void Dm() {
        int n2 = Math.min(this.XI(), this.bad.length);
        boolean[] blArray = new boolean[n2];
        System.arraycopy(this.bad, 0, blArray, 0, n2);
        this.bad = blArray;
        if (this.bae >= this.bad.length) {
            this.bae = this.bad.length - 1;
        }
    }

    @Override
    protected boolean fJ(int n2) {
        return this.bad[n2];
    }

    @Override
    protected boolean e(int n2, boolean bl2) {
        if (bl2) {
            if (n2 < this.bae) {
                --this.bae;
                while (n2 < this.bae) {
                    this.bad[n2] = true;
                    --this.bae;
                }
            } else if (n2 > this.bae) {
                ++this.bae;
                while (n2 > this.bae) {
                    this.bad[n2] = true;
                    ++this.bae;
                }
            }
        } else {
            this.bae = n2;
            this.bad[n2] = !this.bad[n2];
        }
        return true;
    }

    @Override
    protected boolean bB(boolean bl2) {
        return this.b(false, bl2);
    }

    @Override
    protected boolean bC(boolean bl2) {
        return this.b(true, bl2);
    }

    @Override
    protected int Dn() {
        return this.fL(-1);
    }

    @Override
    protected int fK(int n2) {
        assert (n2 >= 0 && n2 < this.bad.length);
        return this.fL(n2);
    }

    @Override
    protected int Do() {
        return this.bae;
    }

    private boolean b(boolean bl2, boolean bl3) {
        boolean bl4 = false;
        for (int i2 = 0; i2 < this.bad.length; ++i2) {
            if (this.bad[i2] == bl2) continue;
            if (!bl3) {
                this.bad[i2] = bl2;
            }
            bl4 = true;
        }
        return bl4;
    }

    private int fL(int n2) {
        for (int i2 = n2 + 1; i2 < this.bad.length; ++i2) {
            if (!this.bad[i2]) continue;
            return i2;
        }
        return -1;
    }
}


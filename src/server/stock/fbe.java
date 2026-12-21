// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fbe
extends ng {
    public ng[] fUk = null;

    @Override
    public int kB() {
        int n2 = 1;
        if (this.fUk != null) {
            int n3 = this.fUk.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                n2 += this.fUk[i2].kB();
            }
        }
        return n2;
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.fUk == null) {
            return false;
        }
        int n2 = this.fUk.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.fUk[i2].validate()) continue;
            return false;
        }
        return true;
    }
}


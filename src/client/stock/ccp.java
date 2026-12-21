// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ccp
extends ceo {
    public ceo[] ogr = null;

    @Override
    public int fld() {
        int n = 1;
        if (this.ogr != null) {
            int n2 = this.ogr.length;
            for (int i = 0; i < n2; ++i) {
                n += this.ogr[i].fld();
            }
        }
        return n;
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.ogr == null) {
            return false;
        }
        int n = this.ogr.length;
        for (int i = 0; i < n; ++i) {
            if (this.ogr[i].dwj()) continue;
            return false;
        }
        return true;
    }
}


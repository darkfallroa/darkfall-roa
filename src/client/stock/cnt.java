// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cnt
extends cnp {
    private static final boolean qgd = false;
    private boolean qge = false;
    private boolean qgf = false;

    public cnt(cyr cyr2) {
        super(cyr2);
    }

    @Override
    public boolean gmz() {
        return this.qge;
    }

    @Override
    protected void aaa(coa coa2) {
        switch (coa2.qjt) {
            case 1: 
            case 2: 
            case 5: {
                break;
            }
            case 3: 
            case 4: {
                if (!this.qgf) break;
                this.qgf = false;
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected void gna() {
        if (this.qge) {
            this.qgf = true;
        }
    }

    @Override
    protected void aah(int n, String string, String string2) {
    }
}


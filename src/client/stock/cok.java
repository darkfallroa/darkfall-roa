// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cok
extends cog {
    private static final boolean qlk = false;
    private boolean qll = false;
    private boolean qlm = false;

    public cok(cux cux2) {
        super(cux2);
    }

    @Override
    public boolean gmz() {
        return this.qll;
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
                if (!this.qlm) break;
                this.qlm = false;
                ((cux)this.qkz).hgx();
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected void gna() {
        if (this.qll) {
            this.qlm = true;
        }
    }

    @Override
    protected void aah(int n, String string, String string2) {
    }
}


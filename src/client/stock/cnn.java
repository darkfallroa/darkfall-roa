// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cnn
extends cnk {
    private boolean qem = false;
    private boolean qen = false;

    public cnn(ctm ctm2) {
        super(ctm2);
    }

    @Override
    public boolean gmz() {
        return this.qem;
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
                if (!this.qen) break;
                this.qen = false;
                ((ctm)this.qfp).hbt();
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected void gna() {
        if (this.qem) {
            this.qen = true;
        }
    }
}


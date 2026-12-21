// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ksu
extends lyl {
    private static final boolean Xi = false;
    private boolean kJM = false;
    private boolean kJN = false;

    public ksu(beo beo2) {
        super(beo2);
    }

    @Override
    public boolean LJ() {
        return this.kJM;
    }

    @Override
    protected void a(ikp ikp2) {
        switch (ikp2.JL) {
            case 1: 
            case 2: 
            case 5: {
                break;
            }
            case 3: 
            case 4: {
                if (!this.kJN) break;
                this.kJN = false;
                ((beo)this.hwS).KG();
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected void LM() {
        if (this.kJM) {
            this.kJN = true;
        }
    }

    @Override
    protected void c(int n2, String string, String string2) {
    }
}


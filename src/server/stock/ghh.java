// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ghh
extends ehx {
    private static final boolean Xi = false;
    private boolean hnQ = false;
    private boolean hnR = false;

    public ghh(khe khe2) {
        super(khe2);
    }

    @Override
    public boolean LJ() {
        return this.hnQ;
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
                if (!this.hnR) break;
                this.hnR = false;
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected void LM() {
        if (this.hnQ) {
            this.hnR = true;
        }
    }

    @Override
    protected void c(int n2, String string, String string2) {
    }
}


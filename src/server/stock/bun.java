// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bun
extends xt {
    private boolean cRA = false;
    private boolean cRB = false;

    public bun(imz imz2) {
        super(imz2);
    }

    @Override
    public boolean LJ() {
        return this.cRA;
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
                if (!this.cRB) break;
                this.cRB = false;
                ((imz)this.Xj).yh();
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected void LM() {
        if (this.cRA) {
            this.cRB = true;
        }
    }
}


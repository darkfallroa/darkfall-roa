// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class azy
extends azx {
    private boolean hiw = false;

    public boolean cig() {
        return this.hiw;
    }

    public void afl(boolean bl) {
        this.hiw = bl;
    }

    @Override
    protected void aag(baa baa2) {
        super.aag(baa2);
        azy azy2 = (azy)baa2;
        azy2.afl(this.hiw);
    }
}


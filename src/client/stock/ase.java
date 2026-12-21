// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ase
extends asq {
    public asd[] glk = null;

    public ase() {
        super(1);
    }

    @Override
    public Object bzj() {
        return this.glk;
    }

    @Override
    protected void aab(asq asq2) {
        assert (this.glk != null);
        super.aab(asq2);
        ase ase2 = (ase)asq2;
        asd[] asdArray = new asd[this.glk.length];
        int n = this.glk.length;
        for (int i = 0; i < n; ++i) {
            asdArray[i] = this.glk[i].bzi();
        }
        ase2.glk = asdArray;
    }
}


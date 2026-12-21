// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class xx
extends bdk {
    private int Xx = 0;

    public int qe() {
        return this.Xx;
    }

    public void cz(int n2) {
        this.Xx = n2;
    }

    @Override
    protected void a(hda hda2) {
        super.a(hda2);
        xx xx2 = (xx)hda2;
        xx2.cz(this.Xx);
    }
}


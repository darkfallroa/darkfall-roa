// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fcj
extends lts {
    public final ani Ll;
    protected int fWe;

    public fcj(ani ani2) {
        super(ani2, ani2.aJI);
        this.Ll = ani2;
    }

    @Override
    public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        this.fWe = this.Ll.eu(n4);
        super.a(n2, n3, n4, n5, n6, n7, n8, n9);
        boolean bl2 = this.Ll.aJI.J(this.lul);
        boolean bl3 = bl2 ? this.Ll.aJI.K(this.lul) : false;
        ((qe)this.lum).a(this.lul, this.fWe, bl2, bl3);
    }

    @Override
    public void b(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        if (n5 == 0) {
            n6 += this.fWe;
            n8 -= this.fWe;
        }
        super.b(n2, n3, n4, n5, n6, n7, n8, n9);
        if (n5 == 0) {
            n6 -= this.fWe;
            n8 += this.fWe;
        }
    }
}


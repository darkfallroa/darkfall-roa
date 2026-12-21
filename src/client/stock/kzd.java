// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kzd
extends kre {
    public final kyz bavp;
    protected int bavq;

    public kzd(kyz kyz2) {
        super(kyz2, kyz2.bave);
        this.bavp = kyz2;
    }

    @Override
    public void aaa(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        this.bavq = this.bavp.dhy(n3);
        super.aaa(n, n2, n3, n4, n5, n6, n7, n8);
        boolean bl = this.bavp.bave.abc(this.aztf);
        boolean bl2 = bl ? this.bavp.bave.abd(this.aztf) : false;
        ((kzw)this.aztg).aaa(this.aztf, this.bavq, bl, bl2);
    }

    @Override
    public void aac(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if (n4 == 0) {
            n5 += this.bavq;
            n7 -= this.bavq;
        }
        super.aac(n, n2, n3, n4, n5, n6, n7, n8);
        if (n4 == 0) {
            n5 -= this.bavq;
            n7 += this.bavq;
        }
    }
}


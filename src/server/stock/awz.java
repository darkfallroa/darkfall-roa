// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class awz
extends ixg {
    private int bnm = 1000;
    public static final int bnn = 0;
    public static final int bno = 2000;
    public static final int bnp = 1000;
    private int bnq = 1000;
    public static final int bnr = 0;
    public static final int bns = 2000;
    public static final int bnt = 1000;

    @Override
    public void a(itp itp2) {
        if (itp2.bJa().getValue() != this.FU()) {
            this.gp(itp2.bJa().getValue());
            this.FW();
        }
        if (itp2.bJb().getValue() != this.FV()) {
            this.gq(itp2.bJb().getValue());
            this.FX();
        }
    }

    @Override
    public void b(itp itp2) {
        itp2.bJa().l(this.FU());
        itp2.bJb().l(this.FV());
    }

    public int FU() {
        return this.bnm;
    }

    public int gp(int n2) {
        if (n2 < 0) {
            n2 = 0;
        } else if (n2 > 2000) {
            n2 = 2000;
        }
        this.bnm = n2;
        return this.bnm;
    }

    public int FV() {
        return this.bnq;
    }

    public int gq(int n2) {
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 > 2000) {
            n2 = 2000;
        }
        this.bnq = n2;
        return this.bnq;
    }

    private void FW() {
        fbx fbx2 = this.bhL();
        fbx2.ss(131072);
        fbx2.st(this.FU());
        this.MessageDelegator.a(fbx2);
    }

    private void FX() {
        fbx fbx2 = this.bhL();
        fbx2.ss(262144);
        fbx2.su(this.FV());
        this.MessageDelegator.a(fbx2);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class emo
extends kdi {
    private int fsa;
    private int fsb;

    public emo(fxg fxg2, int n2) {
        super(fxg2);
        this.fsa = n2;
        this.k(true);
    }

    public final int aEH() {
        return this.fsa;
    }

    public final boolean qK(int n2) {
        if (n2 == this.fsa) {
            return false;
        }
        this.fsa = n2;
        return true;
    }

    @Override
    public int aEI() {
        return this.fsb;
    }

    @Override
    public int aEJ() {
        return this.fsa * this.fsb;
    }

    @Override
    public int qL(int n2) {
        assert (n2 >= 0 && n2 < this.fsb) : n2;
        return this.fsa;
    }

    @Override
    public int qM(int n2) {
        assert (n2 >= 0 && n2 < this.fsb) : n2;
        int n3 = this.fsa * n2;
        assert (n3 >= 0 && n3 < this.aEJ());
        return n3;
    }

    @Override
    public int qN(int n2) {
        assert (n2 >= 0 && n2 < this.aEJ()) : n2;
        int n3 = n2 / this.fsa;
        assert (n3 >= 0 && n3 < this.fsb);
        return n3;
    }

    @Override
    protected void nh() {
        int n2 = this.kkJ.getSize();
        if (this.fsb == n2) {
            return;
        }
        this.fsb = n2;
        super.nh();
    }

    @Override
    protected void ah() {
        this.k(false);
        super.ah();
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }
}


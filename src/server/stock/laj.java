// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class laj
extends hmw {
    public static final int kSU = 45;
    public static final int kSV = 8;
    public static final int kSW = 512;
    public static final int kSX = 100;
    public static final int kSY = 0;
    public static final int kSZ = 100;
    private int kTa = 45;
    private int kTb = 100;

    @Override
    public void a(ghc ghc2) {
        if (ghc2.bec().getValue() != this.cjI()) {
            this.IH(ghc2.bec().getValue());
            this.cjJ();
        }
        if (ghc2.beg().getValue() != this.cjL()) {
            this.II(ghc2.beg().getValue());
            this.cjK();
        }
    }

    @Override
    public void b(ghc ghc2) {
    }

    public int cjI() {
        return this.kTa;
    }

    public int IH(int n2) {
        if (n2 < 8) {
            n2 = 8;
        }
        if (n2 > 512) {
            n2 = 512;
        }
        this.kTa = n2;
        return this.kTa;
    }

    private void cjJ() {
        ixq ixq2 = this.aYj();
        ixq2.Eq(128);
        ixq2.Er(this.cjI());
        this.MessageDelegator.a(ixq2);
    }

    private void cjK() {
        ixq ixq2 = this.aYj();
        ixq2.Eq(1024);
        float f2 = (float)this.cjL() / 100.0f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        ixq2.iu(f2);
        this.MessageDelegator.a(ixq2);
    }

    public final int cjL() {
        return this.kTb;
    }

    public final int II(int n2) {
        if (n2 > 100) {
            n2 = 100;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        this.kTb = n2;
        return this.kTb;
    }
}


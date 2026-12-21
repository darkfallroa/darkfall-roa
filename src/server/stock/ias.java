// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ias
extends hmw {
    public static final int iIc = fvx.gVR;
    public static final int iId = 0;
    public static final int iIe = 100;
    private int iIf = iIc;

    @Override
    public void a(ghc ghc2) {
        if (ghc2.bed().getValue() != this.bAz()) {
            this.BC(ghc2.bed().getValue());
            this.bAA();
        }
    }

    public int bAz() {
        return this.iIf;
    }

    public int BC(int n2) {
        this.iIf = n2;
        if (this.iIf < 0) {
            this.iIf = 0;
        }
        if (this.iIf > 100) {
            this.iIf = 100;
        }
        return this.iIf;
    }

    private void bAA() {
        fvx.gVR = this.bAz();
    }
}


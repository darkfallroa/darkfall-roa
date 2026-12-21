// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eem
extends ixg {
    public static final int fgB = 2000;
    public static final int fgC = 150;
    public static final int fgD = 1000;
    private int fgE = 1000;

    @Override
    public void a(itp itp2) {
        if (itp2.bJc().getValue() != this.aAY()) {
            this.pY(itp2.bJc().getValue());
            this.aAZ();
        }
    }

    @Override
    public void b(itp itp2) {
        itp2.bJc().l(this.aAY());
    }

    public int aAY() {
        return this.fgE;
    }

    public void pY(int n2) {
        if (n2 < 150) {
            n2 = 150;
        } else if (n2 > 2000) {
            n2 = 2000;
        }
        this.fgE = n2;
    }

    private void aAZ() {
        fbx fbx2 = this.bhL();
        fbx2.ss(524288);
        fbx2.setMaxNumParticles(this.aAY());
        this.MessageDelegator.a(fbx2);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bti
extends ixg {
    public static final boolean cPQ = false;
    private boolean cPR = false;
    public static final boolean cPS = false;
    private boolean cPT = false;
    public static final boolean cPU = false;
    private boolean cPV = false;
    public static final int cPW = 2;
    private int cPX = 2;
    public static final int cPY = 16;
    public static final int cPZ = 2;

    @Override
    public void a(itp itp2) {
        if (itp2.bJm().getValue() != this.VW()) {
            this.dA(itp2.bJm().getValue());
            this.VZ();
        }
        if (itp2.bJn().getValue() != this.VX()) {
            this.dB(itp2.bJn().getValue());
            this.Wa();
        }
        if (itp2.bJp().getValue() != this.VV()) {
            this.jg(itp2.bJp().getValue());
        }
        if (itp2.bJo().getValue() != this.VY()) {
            this.dC(itp2.bJo().getValue());
        }
    }

    @Override
    public void b(itp itp2) {
        itp2.bJm().pi(this.VW());
        itp2.bJn().pi(this.VX());
        itp2.bJp().l(this.VV());
        itp2.bJo().pi(this.VY());
    }

    public int VV() {
        return this.cPX;
    }

    public int jg(int n2) {
        if (n2 < 2) {
            n2 = 2;
        }
        if (n2 > 16) {
            n2 = 16;
        }
        this.cPX = n2;
        return this.cPX;
    }

    public boolean VW() {
        return this.cPR;
    }

    public void dA(boolean bl2) {
        this.cPR = bl2;
    }

    public boolean VX() {
        return this.cPT;
    }

    public void dB(boolean bl2) {
        this.cPT = bl2;
    }

    public boolean VY() {
        return this.cPV;
    }

    public void dC(boolean bl2) {
        this.cPV = bl2;
    }

    private void VZ() {
        dur dur2 = this.bhR();
        dur2.oX(8);
        dur2.dA(this.VW());
        this.MessageDelegator.a(dur2);
    }

    private void Wa() {
        dur dur2 = this.bhR();
        dur2.oX(16);
        dur2.gq(this.VX());
        this.MessageDelegator.a(dur2);
    }
}


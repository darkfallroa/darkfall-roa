// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.util.SFGUID;

public class fmm
extends SFRenderResponseBase {
    private SFGUID ab;
    private int ghB;
    private int ghC;
    private int ghD;
    private int ghE;
    private boolean ghF;

    public fmm() {
        this.TQ = 2;
    }

    public final int aQQ() {
        return this.ghC;
    }

    public final void tL(int n2) {
        this.ghC = n2;
    }

    public final int aQR() {
        return this.ghD;
    }

    public final void tM(int n2) {
        this.ghD = n2;
    }

    public final int aQS() {
        return this.ghE;
    }

    public final void tN(int n2) {
        this.ghE = n2;
    }

    public final int aQT() {
        return this.ghB;
    }

    public final void tO(int n2) {
        this.ghB = n2;
    }

    public final boolean aQU() {
        return this.ghF;
    }

    public final void iR(boolean bl2) {
        this.ghF = bl2;
    }

    public final SFGUID l() {
        return this.ab;
    }

    public final void a(SFGUID sFGUID) {
        this.ab = sFGUID;
    }
}


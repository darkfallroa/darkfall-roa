// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;

public class jix
extends jat {
    private final hka jCH;
    private int jCI = -1;
    static final /* synthetic */ boolean s;

    public jix(hnf hnf2, String string, SFPoint sFPoint, bjl bjl2, eig eig2, hka hka2) {
        super(hnf2, string, sFPoint, null, SFControlButton$Mode.Click, bjl2, eig2);
        this.jCH = hka2;
    }

    @Override
    protected void G() {
        super.G();
        this.bRL();
    }

    @Override
    protected void cJ() {
        super.cJ();
        this.jCI = -1;
        if (this.aGA()) {
            this.aGz();
        }
    }

    @Override
    protected void cI() {
        super.cI();
        if (this.jCI != -1 && this.fvt.btm()) {
            this.bFK();
        }
    }

    @Override
    protected void ve() {
        super.ve();
        if (this.jCI != -1 && this.fvt.btm() && this.aGh()) {
            this.bFK();
        }
    }

    private void bFK() {
        int n2 = this.bRK() ? this.jCI : this.jCH.brF();
        hka.a(this.jCH, n2);
    }

    private final boolean bRK() {
        int n2 = this.aFW().distanceLengthSquared(this.Se().getCenterPoint());
        return n2 > hka.a((hka)this.jCH).hNG.cmu();
    }

    public void bRL() {
        if (!s && this.jCI != -1) {
            throw new AssertionError();
        }
        this.jCI = this.g(this.jCH.ajN);
        if (!s && this.jCI == -1) {
            throw new AssertionError();
        }
        this.aGy();
    }

    static {
        s = !hka.class.desiredAssertionStatus();
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ccm
extends gtt {
    private final adk aXL;
    private int dxT = -1;

    public ccm(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, koc koc2, adk adk2) {
        super(hnf2, string, sFPoint, sFSize, SFControlButton$Mode.Click, koc2);
        this.aXL = adk2;
    }

    public final boolean abE() {
        return this.dxT != -1;
    }

    @Override
    protected void G() {
        super.G();
        this.dxT = this.g(adk.b(this.aXL));
    }

    @Override
    protected void cI() {
        if (this.fvt.btm() && this.aGA()) {
            int n2 = this.dxT + this.fvt.bto().getCoordinate(adk.b(this.aXL));
            this.aXL.dj(n2);
            return;
        }
        super.cI();
    }

    @Override
    protected void cJ() {
        super.cJ();
        this.dxT = -1;
        this.aXL.tU();
    }
}


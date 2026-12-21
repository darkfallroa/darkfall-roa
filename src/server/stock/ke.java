// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ke
extends gtt {
    private final att pB;
    private final gbq pC;
    private boolean Initialized;

    public ke(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, gbq gbq2, lzk lzk2) {
        super(hnf2, string, sFPoint, sFSize, sFControlButton$Mode, gbq2.eGj);
        assert (lzk2 != null);
        this.pC = gbq2;
        this.pB = new att(hnf2, (String)null, SFPoint.ZERO, sFSize, lzk2);
        this.c(this.pB);
    }

    public void a(lzk lzk2) {
        assert (this.Initialized);
        this.pB.b(lzk2);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        this.aKK();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void eJ() {
        assert (this.Initialized);
        super.eJ();
        SFPoint sFPoint = SFPoint.ZERO;
        if (this.eE()) {
            sFPoint = sFPoint.newAdded(this.pC.eGo);
        }
        this.pB.x(sFPoint);
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.pB.aJ(this.getWidth(), this.getHeight());
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}


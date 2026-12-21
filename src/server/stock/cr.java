// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cr {
    public static final xr bK = xr.Xf;
    private final cgw dV;
    private final eqi dW;
    private final hcz dX = new ds(this);
    private final hcz dY = new dv(this);
    private final hcz dZ = new du(this);

    public cr(dsu dsu2, eqi eqi2) {
        this.dV = new cgw(dsu2);
        this.dW = eqi2;
    }

    public final void a(SFSize sFSize, float f2) {
        SFPoint sFPoint = new SFPoint(this.dW.getWidth(), this.dW.getHeight());
        SFPoint sFPoint2 = new SFPoint(sFSize.W, sFSize.H);
        int n2 = sFPoint2.distanceLength(sFPoint);
        float f3 = (float)n2 * (1.0f / f2);
        if (!this.dV.isStarted()) {
            this.d(true);
        }
        this.dV.a(sFPoint, sFPoint2, f3);
    }

    public final void stop() {
        this.dV.stop();
        this.d(false);
        this.dW.aGE();
    }

    public final SFSize bo() {
        SFPoint sFPoint = this.dV.adZ();
        return new SFSize(sFPoint.X, sFPoint.Y);
    }

    public final boolean isStarted() {
        return this.dV.isStarted();
    }

    public final void bp() {
        assert (this.dV.isStarted());
        this.dV.bp();
        assert (!this.dV.isStarted());
    }

    private void d(boolean bl2) {
        this.dV.adX().a(bl2, this.dX);
        this.dV.adY().a(bl2, this.dY);
        this.dW.aFO().a(bl2, this.dZ);
    }

    static /* synthetic */ cgw a(cr cr2) {
        return cr2.dV;
    }

    static /* synthetic */ eqi b(cr cr2) {
        return cr2.dW;
    }

    static /* synthetic */ void a(cr cr2, boolean bl2) {
        cr2.d(bl2);
    }
}


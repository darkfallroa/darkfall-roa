// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

public class kzd {
    public static final xr bK = xr.Xf;
    private final cgw dV;
    private final eqi dW;
    private final hcz dX = new ltw(this);
    private final hcz dY = new ltx(this);
    private final hcz dZ = new ltz(this);

    public kzd(dsu dsu2, eqi eqi2) {
        this.dV = new cgw(dsu2);
        this.dW = eqi2;
    }

    public final void b(SFPoint sFPoint, float f2) {
        SFPoint sFPoint2 = this.dW.aFX();
        int n2 = sFPoint.distanceLength(sFPoint2);
        float f3 = (float)n2 * (1.0f / f2);
        if (!this.dV.isStarted()) {
            this.d(true);
        }
        this.dV.a(sFPoint2, sFPoint, f3);
    }

    public final void stop() {
        this.dV.stop();
        this.d(false);
        this.dW.aGE();
    }

    public final SFPoint adZ() {
        return this.dV.adZ();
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

    static /* synthetic */ cgw a(kzd kzd2) {
        return kzd2.dV;
    }

    static /* synthetic */ eqi b(kzd kzd2) {
        return kzd2.dW;
    }

    static /* synthetic */ void a(kzd kzd2, boolean bl2) {
        kzd2.d(bl2);
    }
}


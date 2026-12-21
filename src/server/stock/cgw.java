// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;

public class cgw {
    private final hre dDT;
    private SFPoint dDU;
    private SFPoint dDV;
    private final hcz bS = new ixk(this);

    public cgw(dsu dsu2) {
        this.dDT = new hre(dsu2);
    }

    public final gve adX() {
        return this.dDT.adX();
    }

    public final gve adY() {
        return this.dDT.adY();
    }

    public final void a(SFPoint sFPoint, SFPoint sFPoint2, float f2) {
        this.dDU = sFPoint;
        this.dDV = sFPoint2;
        if (!this.dDT.isStarted()) {
            this.d(true);
        }
        this.dDT.f(0.0, 1.0, f2);
    }

    public final void stop() {
        assert (this.dDT.isStarted());
        this.dDT.stop();
        this.d(false);
    }

    public final SFPoint adZ() {
        assert (this.dDT.isStarted());
        return this.dDV;
    }

    public final void bp() {
        assert (this.dDT.isStarted());
        this.dDT.bui();
        assert (!this.dDT.isStarted());
    }

    public final SFPoint getLocation() {
        assert (this.dDT.isStarted());
        return new SFPoint(this.d(SFDimension.HORIZONTAL), this.d(SFDimension.VERTICAL));
    }

    public final boolean isStarted() {
        return this.dDT.isStarted();
    }

    private int d(SFDimension sFDimension) {
        int n2 = this.dDU.getCoordinate(sFDimension);
        int n3 = this.dDV.getCoordinate(sFDimension);
        return n2 + (int)((double)(n3 - n2) * this.dDT.aci());
    }

    private void d(boolean bl2) {
        this.dDT.adY().a(bl2, this.bS);
    }

    static /* synthetic */ void a(cgw cgw2, boolean bl2) {
        cgw2.d(bl2);
    }
}


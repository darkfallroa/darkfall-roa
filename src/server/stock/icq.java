// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class icq
extends bub {
    private final dsj iKy;
    private final att iKz;
    private final hcz biI = new ajv(this);
    private boolean Initialized;

    public icq(bcs bcs2, String string, float f2, iey iey2) {
        super(bcs2, string, new SFVector2(hip.idP.x, hip.idP.z), new SFVector2(hip.idQ.x, hip.idQ.z), f2, iey2, true, bcs2.bAJ.sw());
        this.iKy = new dsj(bcs2.JP);
        this.iKz = new att(this.fvt, (String)null, SFPoint.ZERO, null, bcs2.byg.kes);
        this.c(this.iKz);
        this.iKy.start();
        this.bBv();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.iKy.stop();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void ve() {
        super.ve();
        if (this.WL()) {
            this.bBv();
        }
    }

    @Override
    protected void Lb() {
        super.Lb();
        if (this.WL()) {
            this.bBv();
        }
    }

    @Override
    protected void Wz() {
        super.Wz();
        this.bBv();
    }

    @Override
    protected int a(SFDimension sFDimension, SFDirection1D sFDirection1D, int n2) {
        assert (this.Initialized);
        if (sFDirection1D == SFDirection1D.NONE) {
            return n2;
        }
        return super.a(sFDimension, sFDirection1D, n2);
    }

    @Override
    protected int b(SFDimension sFDimension) {
        return 16;
    }

    @Override
    protected void KZ() {
        this.bBv();
    }

    private void bBv() {
        SFVector3 sFVector3 = this.cN().aHN.getPosition();
        SFVector2 sFVector2 = new SFVector2(sFVector3.x, sFVector3.z);
        SFPoint sFPoint = this.b(sFVector2);
        this.iKz.aI(sFPoint.X - this.cM().byg.kes.ang.W / 2, sFPoint.Y - this.cM().byg.kes.ang.H / 2);
    }

    private void bBw() {
        if (this.cN().aHE.ceG().getValue()) {
            return;
        }
        double d2 = this.iKy.atZ();
        this.cM().byg.getClass();
        double d3 = d2 * 5.0;
        d3 = Math.sin(d3);
        d3 = Math.abs(d3);
        float f2 = (float)d3;
        f2 = Math.min(f2 * 1.5f, 1.0f);
        assert (f2 >= 0.0f && f2 <= 1.0f);
        this.iKz.b(new SFColorRGBA(1.0f, 1.0f, 1.0f, f2));
    }

    private void d(boolean bl2) {
        this.iKy.adX().a(bl2, this.biI);
    }

    static /* synthetic */ void a(icq icq2) {
        icq2.bBw();
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class khq
extends hiq {
    private final att krP;
    private final fow krQ;
    private final fow krR;
    private boolean Initialized;
    private o krS;

    public khq(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, float f2, lgp lgp2) {
        super(bcs2, string, sFPoint, sFSize, new kvr(bcs2, (String)null, f2, lgp2));
        this.krP = new att((hnf)bcs2, (String)null, SFPoint.ZERO, null, bcs2.byg.kcx);
        this.c(this.krP);
        aht aht2 = bcs2.kDw;
        this.krQ = new fow(bcs2, null, SFPoint.ZERO, new SFSize(bcs2.byg.kcA.W, aht2.axJ.erb * 2), aht2, "");
        this.c(this.krQ);
        aht2 = bcs2.kDq;
        this.krR = new fow(bcs2, null, SFPoint.ZERO, new SFSize(bcs2.byg.kcA.W, aht2.axJ.erb * 2), aht2, "");
        this.c(this.krR);
        this.krS = hip.bX(this.cN().aHN.getPosition());
        this.layout();
        this.Lf();
        this.cbc();
        this.Lg();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.cbd();
        this.layout();
    }

    @Override
    protected boolean ar(int n2) {
        this.cM().bzT.G(n2, true);
        return true;
    }

    @Override
    protected void KZ() {
        assert (this.Initialized);
        super.KZ();
        this.Lf();
        SFVector3 sFVector3 = this.cN().aHN.getPosition();
        o o2 = hip.bX(sFVector3);
        this.l(o2);
    }

    @Override
    protected void La() {
        assert (this.Initialized);
        super.La();
        this.Lg();
    }

    @Override
    protected void Lb() {
        assert (this.Initialized);
        super.Lb();
        this.Lh();
    }

    protected void cbb() {
        assert (this.Initialized);
        this.cbc();
    }

    private void Lh() {
        this.cbd();
    }

    private void layout() {
        this.krP.aI(this.getWidth() / 2, this.getHeight() / 2);
        int n2 = (this.getWidth() - this.cM().byg.kcA.W) / 2;
        int n3 = 4;
        this.krQ.aI(n2, n3);
        this.krR.aI(n2, n3 += this.krQ.getHeight());
    }

    private void l(o o2) {
        if (o2.equals(this.krS)) {
            return;
        }
        this.krS = o2;
        if (this.Initialized) {
            this.cbb();
        }
    }

    private void Lg() {
        float f2 = this.cN().aHN.getRotation().getY();
        this.krP.setRotation(f2 + (float)Math.PI);
    }

    private void cbc() {
        ezr ezr2 = hsj.k(this.krS);
        String string = ezr2.getDisplayName();
        if (string == null) {
            string = "Unknown";
        }
        this.krQ.D(string);
    }

    private void Lf() {
        this.cbd();
        SFVector3 sFVector3 = this.cN().aHN.getPosition();
        this.krR.D(new cya(sFVector3).h());
    }

    protected final void cbd() {
        SFVector3 sFVector3 = this.cN().aHN.getPosition();
        this.f(new SFVector2(sFVector3.x, sFVector3.z));
    }

    private void d(boolean bl2) {
    }
}


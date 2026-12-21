// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class iyw
extends eqn {
    private final hcz jpl = new ts(this);

    public iyw(bcs bcs2) {
        super(bcs2, null, "DESCRIPTION", 311, fti.gSB);
        this.k(true);
        this.qd();
    }

    @Override
    protected void ah() {
        super.ah();
        this.k(false);
    }

    @Override
    protected egc jT() {
        SFSize sFSize = this.Ud.byg.kgo;
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgn, sFSize);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, this.Ud.byJ, new pi(true), new et(this.Ud.byg.kgp, this.Ud.byg.kgq));
        lyh lyh2 = new lyh(this.Ud, null, SFPoint.ZERO, SFSize.llm, this.Ud.kEl);
        egc2.y(lyh2);
        hdt hdt2 = new hdt(this.Ud, (String)null, SFPoint.ZERO, SFSize.llm);
        lyh2.bPe().a(hdt2);
        return egc2;
    }

    private void qd() {
        boolean bl2 = this.Ud.bAJ.sL().getValue();
        this.hA(bl2);
    }

    private void k(boolean bl2) {
        this.Ud.bAJ.sL().gO().a(bl2, this.jpl);
    }

    static /* synthetic */ void a(iyw iyw2) {
        iyw2.qd();
    }
}


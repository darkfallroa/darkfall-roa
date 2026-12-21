// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class dji
extends eqn {
    public final hcz cQu = new ekm(this);
    private final hcz esK = new eko(this);
    private boolean bO;

    public dji(bcs bcs2) {
        super(bcs2, null, "TRADING", 372, null);
        this.aD(true);
        this.bO = true;
    }

    @Override
    protected egc jT() {
        assert (this.bO);
        SFSize sFSize = ece.n(this.Ud);
        ece ece2 = new ece(this.Ud, (String)null, SFPoint.ZERO, sFSize);
        fkr fkr2 = this.Ud.bzn;
        sFSize = sFSize.h(fkr2.ggb.iWk.Tl.bIy());
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgL, sFSize);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, fkr2, new kfn(eab.eUO), new coz(this.cQu), new pi(true), new kwl(this.hasAttribute(256)));
        egc2.y(ece2);
        return egc2;
    }

    @Override
    protected void ah() {
        assert (this.bO);
        this.aD(false);
        this.bO = false;
        super.ah();
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        boolean bl2 = super.a(sFPersistence);
        if (sFPersistence.isReading()) {
            this.aqn();
        }
        return bl2;
    }

    public void aqn() {
        boolean bl2 = this.Ud.cN().aHH.fJ();
        this.Ud.bAg.hA(bl2);
    }

    private void aD(boolean bl2) {
        this.Ud.cN().aHH.fH().a(bl2, this.esK);
    }

    static /* synthetic */ bcs a(dji dji2) {
        return dji2.Ud;
    }

    static /* synthetic */ boolean b(dji dji2) {
        return dji2.bO;
    }
}


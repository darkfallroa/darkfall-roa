// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class mam
extends eqn {
    private final hcz cQu = new jzr(this);
    private final hcz lER = new jzt(this);

    public mam(bcs bcs2) {
        super(bcs2, null, "INTERACTION", 204, null);
        this.aD(true);
        this.cuO();
    }

    @Override
    protected void ah() {
        this.aD(false);
        super.ah();
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byJ;
        SFSize sFSize = this.Ud.byg.kcj;
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgD, sFSize);
        egc egc2 = new egc(this.Ud, (String)null, sFPoint, sFSize, fkr2, new et(this.Ud.byg.kck, this.Ud.byg.kcl), new kfn(eab.eUH), new coz(this.cQu), new pi(true), new kwl(this.hasAttribute(256)));
        ffg ffg2 = new ffg(this.Ud, null, SFPoint.ZERO, SFSize.llm, this.Ud.cN().aHM);
        egc2.y(ffg2);
        return egc2;
    }

    private void cuO() {
        boolean bl2 = this.cN().aHM.isActive();
        this.hA(bl2);
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        boolean bl2 = super.a(sFPersistence);
        if (sFPersistence.isReading()) {
            this.cuO();
        }
        return bl2;
    }

    @Override
    protected void aC(boolean bl2) {
        if (!bl2 && this.cN().aHM.isActive()) {
            this.Ud.cN().aHM.awY();
            return;
        }
        super.aC(bl2);
    }

    private amh cN() {
        return this.Ud.cN();
    }

    private void aD(boolean bl2) {
        this.cN().aHM.awX().a(bl2, this.lER);
    }

    static /* synthetic */ bcs a(mam mam2) {
        return mam2.Ud;
    }

    static /* synthetic */ void b(mam mam2) {
        mam2.cuO();
    }
}


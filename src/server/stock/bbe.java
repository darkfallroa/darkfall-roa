// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bbe
extends eqn {
    private final hcz buG = new bkc(this);
    private dju buH;

    public bbe(bcs bcs2) {
        super(bcs2, null, "ITEMCOUNTER", 311, fti.gSO);
        bcs2.bAJ.sQ().gO().a(true, this.buG);
    }

    @Override
    public void ah() {
        this.Ud.bAJ.sQ().gO().a(false, this.buG);
        super.ah();
    }

    @Override
    protected egc jT() {
        this.buH = new dju(this.Ud, null, SFPoint.ZERO, new kjb(this), this.Ud.bAJ.sQ().getValue());
        SFSize sFSize = this.buH.getSize();
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgm, sFSize);
        this.buH.x(sFPoint);
        return this.buH;
    }

    private void HO() {
        if (this.aGQ()) {
            eqi eqi2 = this.Ud.bAF.ym();
            SFPoint sFPoint = this.buH.aFX();
            this.aGT();
            this.aGS();
            this.buH.x(sFPoint);
            if (eqi2 != null) {
                eqi2.aGt();
            }
        }
    }

    static /* synthetic */ void a(bbe bbe2) {
        bbe2.HO();
    }
}


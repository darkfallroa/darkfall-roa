// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class btk
extends eqn {
    private final hcz cQc = new kba(this);

    public btk(bcs bcs2) {
        super(bcs2, null, "ENCHANTING", 372, null);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byE;
        egc egc2 = new egc(this.Ud, (String)null, SFPoint.ZERO, SFSize.llm, fkr2, new kfn(eab.eUJ), new coz(this.cQc), new pi(true), new kwl(this.hasAttribute(256)));
        jap jap2 = new jap(this.Ud, (String)null, SFPoint.ZERO, this.Ud.cN().aHN.kNX, this.Ud.bAy.aJO());
        egc2.y(jap2);
        SFSize sFSize = new SFSize(477, 487);
        sFSize = sFSize.h(egc2.aBW().ggb.iWk.Tl.bIy());
        egc2.e(sFSize);
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgI, sFSize);
        egc2.x(sFPoint);
        return egc2;
    }

    @Override
    protected void ah() {
        if (this.aGQ()) {
            this.Wb();
        }
        super.ah();
    }

    private void Wb() {
        this.Ud.cN().aHK.SS();
    }

    static /* synthetic */ void a(btk btk2) {
        btk2.Wb();
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class kcq
extends eqn {
    private final bcs aK;
    private SFGUID Mb;
    private SFVector3 kjs;
    private final hcz cQu = new jxu(this);

    public kcq(bcs bcs2) {
        super(bcs2, null, "TREASUREMAP", 372, null);
        this.aK = bcs2;
    }

    public final SFGUID bXd() {
        return this.Mb;
    }

    public final void k(SFGUID sFGUID, SFVector3 sFVector3) {
        this.Mb = sFGUID;
        this.kjs = sFVector3;
    }

    @Override
    protected void aC(boolean bl2) {
        super.aC(bl2);
        if (!bl2) {
            this.Mb = null;
            this.kjs = null;
        }
    }

    @Override
    protected egc jT() {
        assert (this.Mb != null);
        assert (this.kjs != null);
        fkr fkr2 = this.Ud.byE;
        egc egc2 = new egc(this.Ud, (String)null, SFPoint.ZERO, SFSize.llm, fkr2, new kfn(eab.eUT), new coz(this.cQu), new pi(true), new kwl(this.hasAttribute(256)));
        lra lra2 = new lra(this.aK, SFPoint.ZERO);
        SFSize sFSize = lra2.getSize();
        sFSize = sFSize.h(egc2.aBW().ggb.iWk.Tl.bIy());
        egc2.e(sFSize);
        egc2.y(lra2);
        lra2.db(this.kjs);
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgH, sFSize);
        egc2.x(sFPoint);
        return egc2;
    }
}


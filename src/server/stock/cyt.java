// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cyt
extends eqn {
    public final bcs aK;
    public final aep dds;
    private boolean ehI = false;
    private final hcz cQu = new azb(this);

    public cyt(bcs bcs2) {
        super(bcs2, null, "TELEPORTATION", 500, null);
        this.aK = bcs2;
        this.dds = ((amh)this.aK.fbb).aHZ;
    }

    public void mW(int n2) {
        if (!this.ehI) {
            this.ehI = true;
            this.dds.dx(n2);
        }
        this.aGT();
    }

    @Override
    protected void aC(boolean bl2) {
        if (bl2) {
            this.ehI = false;
        } else if (!this.ehI) {
            this.ehI = true;
            this.dds.dx(-1);
        }
        super.aC(bl2);
    }

    @Override
    protected egc jT() {
        fkr fkr2 = this.Ud.byE;
        egc egc2 = new egc(this.Ud, (String)null, SFPoint.ZERO, SFSize.llm, fkr2, new kfn(eab.eUS), new coz(this.cQu), new pi(true), new kwl(this.hasAttribute(256)));
        bwy bwy2 = new bwy(this.aK, null);
        egc2.y(bwy2);
        SFSize sFSize = bwy2.getSize();
        sFSize = sFSize.h(egc2.aBW().ggb.iWk.Tl.bIy());
        egc2.e(sFSize);
        SFPoint sFPoint = this.Ud.e(this.Ud.byg.kgG, sFSize);
        egc2.x(sFPoint);
        return egc2;
    }
}


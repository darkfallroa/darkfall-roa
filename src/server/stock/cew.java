// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;

public class cew
extends hgi {
    private final hcz hz = new cgy(this);
    private boolean Initialized;
    private double dBH;
    private double dBI;
    private att dBJ;

    public cew(bcs bcs2, String string, SFPoint sFPoint, bie bie2, gft gft2, boolean bl2, boolean bl3) {
        super(bcs2, string, sFPoint, null, gft2, bie2, false, bl2, bl3);
        this.refresh();
    }

    public gft acT() {
        return (gft)this.fgo;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.dBJ != null) {
            this.dBJ.remove();
            this.dBJ = null;
            this.fvt.JP.aun().a(false, this.hz);
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected boolean b(alc alc2, boolean bl2) {
        if (!super.b(alc2, bl2)) {
            return false;
        }
        if (alc2 instanceof hlw) {
            hlw hlw2 = (hlw)alc2;
            return hlw2.a(this, bl2);
        }
        if (alc2 instanceof ins) {
            ins ins2 = (ins)alc2;
            return ins2.a(this, bl2);
        }
        return false;
    }

    @Override
    protected void acU() {
        this.refresh();
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        return this.fvt.iqs;
    }

    @Override
    protected void d(List list) {
        this.cM().a(this.fgo, this.hWb, list);
        if (hsj.bvK().isDescendant(this.hWb.Type, arc.aSL)) {
            this.U(list);
        }
    }

    private void U(List list) {
        gft gft2 = this.cN().aHN.d((bie)this.hWb);
        if (gft2 == null) {
            return;
        }
        kor kor2 = gft2.bdE();
        if (kor2 == null) {
            return;
        }
        if (!(kor2 instanceof loa)) {
            return;
        }
        lfn[] lfnArray = ((loa)kor2).cnT();
        if (lfnArray == null) {
            return;
        }
        for (lfn lfn2 : lfnArray) {
            if (!(lfn2 instanceof gty)) continue;
            gty gty2 = (gty)lfn2;
        }
    }

    private void acV() {
        double d2 = this.fvt.JP.auk();
        boolean bl2 = this.dBH <= d2 && d2 <= this.dBI;
        if (bl2 != (this.dBJ != null)) {
            if (bl2) {
                this.dBJ = new att(this.fvt, (String)null, SFPoint.ZERO, this.getSize(), this.cM().byg.jZl);
                this.c(this.dBJ);
                this.dBJ.b(this.cM().byg.jZm);
            } else {
                this.dBJ.remove();
                this.dBJ = null;
            }
            this.fvt.JP.aun().a(bl2, this.hz);
            this.hM.b(bl2 ? this.cM().byg.jZn : SFColorRGBA.BRIGHT_WHITE);
        }
        if (this.dBJ != null) {
            double d3 = this.getHeight();
            double d4 = d3 * (d2 - this.dBH) / (this.dBI - this.dBH);
            this.dBJ.aI(0, (int)d4);
        }
    }

    private void refresh() {
        gft gft2 = this.acT();
        if (gft2 != null) {
            this.dBH = gft2.bdF();
            this.dBI = gft2.bdG();
            this.acV();
        }
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ boolean a(cew cew2) {
        return cew2.Initialized;
    }

    static /* synthetic */ void b(cew cew2) {
        cew2.acV();
    }
}


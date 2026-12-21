// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class lpx
extends eqn {
    private avf drc;

    public lpx(bcs bcs2, int n2) {
        super(bcs2, null, "Partymember" + n2, 820, null);
    }

    public final avf cpf() {
        return this.drc;
    }

    public final void c(avf avf2) {
        this.drc = avf2;
    }

    @Override
    protected egc jT() {
        assert (this.drc != null);
        bzo bzo2 = new bzo(this.Ud, (String)null, SFPoint.ZERO, this.drc);
        SFSize sFSize = lpx.r(this.Ud);
        SFPoint sFPoint = lpx.b(this.Ud, sFSize);
        llo llo2 = new llo(this.Ud, (String)null, sFPoint, sFSize, this.Ud.byH, this.drc.bkj);
        llo2.y(bzo2);
        return llo2;
    }

    @Override
    public String toString() {
        return super.toString() + " Partymember " + this.drc.bkj.h();
    }

    private static SFSize r(bcs bcs2) {
        SFSize sFSize = bcs2.bzk.cOD.ang;
        SFSize sFSize2 = bcs2.byG.ggb.iWk.Tl.bIy();
        sFSize = sFSize.h(sFSize2);
        return sFSize;
    }

    private static SFPoint b(bcs bcs2, SFSize sFSize) {
        SFRectangle sFRectangle = new SFRectangle(SFPoint.ZERO, bcs2.iqK.getSize());
        sFRectangle = sFRectangle.newExpanded(-(sFRectangle.W / 4), -(sFRectangle.H / 4));
        SFPoint sFPoint = sFRectangle.newRandomPoint(bcs2.cN().aHG);
        return new SFPoint(sFPoint.X - sFSize.W / 2, sFPoint.Y - sFSize.H / 2);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kdm
extends esa {
    private final att cIJ;
    private boolean Initialized;

    public kdm(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, bsp bsp2) {
        super(hnf2, string, sFPoint, sFSize, false);
        assert (bsp2 != null);
        this.cIJ = new att(hnf2, (String)null, SFPoint.ZERO, sFSize, bsp2.cOD);
        this.c(this.cIJ);
        this.cIJ.b(bsp2.cOE);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.k(true);
        this.layout();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.layout();
    }

    @Override
    protected eqi c(SFPoint sFPoint, Class clazz) {
        eqi eqi2 = super.c(sFPoint, clazz);
        if (eqi2 == this.cIJ && clazz.isAssignableFrom(ggb.class)) {
            eqi2 = this.aHI();
        }
        return eqi2;
    }

    @Override
    protected int k(SFDimension sFDimension) {
        int n2 = super.k(sFDimension);
        return n2 + this.aHI().l(sFDimension, this.getExtent(sFDimension));
    }

    private void layout() {
        this.cIJ.e(this.getSize());
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }
}


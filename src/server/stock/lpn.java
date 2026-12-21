// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class lpn
extends esa {
    private final att lqo;
    private final alc lqp;
    private final att lqq;
    private final alc lqr;
    private boolean Initialized;

    public lpn(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, bsp bsp2) {
        super(hnf2, string, sFPoint, sFSize, false);
        assert (bsp2 != null);
        this.lqp = new alc(hnf2, null, SFPoint.ZERO, SFSize.llm);
        this.c(this.lqp);
        this.lqo = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, bsp2.cOD);
        this.lqp.c(this.lqo);
        this.lqo.b(bsp2.cOE);
        this.lqr = new alc(hnf2, null, SFPoint.ZERO, SFSize.llm);
        this.c(this.lqr);
        this.lqq = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, bsp2.cOD);
        this.lqq.b(bsp2.cOE);
        this.lqr.c(this.lqq);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.k(true);
        this.coY();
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
        this.coY();
    }

    @Override
    protected eqi c(SFPoint sFPoint, Class clazz) {
        eqi eqi2 = super.c(sFPoint, clazz);
        if ((eqi2 == this.lqr || eqi2 == this.lqp) && clazz.isAssignableFrom(ggb.class)) {
            eqi2 = this.aHI();
        }
        return eqi2;
    }

    @Override
    protected int k(SFDimension sFDimension) {
        int n2 = super.k(sFDimension);
        return n2 + this.aHI().l(sFDimension, this.getExtent(sFDimension));
    }

    @Override
    protected void Ld() {
        super.Ld();
        this.coY();
    }

    @Override
    protected void aHO() {
        super.aHO();
        this.coY();
    }

    private void coY() {
        ggb ggb2 = this.aHI();
        SFRectangle sFRectangle = new SFRectangle(ggb2 == null ? SFPoint.ZERO : ggb2.aFX(), this.k(SFDimension.HORIZONTAL) + this.getWidth(), this.k(SFDimension.VERTICAL) + this.getHeight());
        SFSize sFSize = this.aHL();
        SFRectangle sFRectangle2 = new SFRectangle(sFRectangle);
        sFRectangle2.X += sFSize.W;
        sFRectangle2.W = Math.max(0, sFRectangle2.W - sFSize.W);
        sFRectangle2.H = sFSize.H;
        this.lqp.j(sFRectangle2);
        sFRectangle2 = new SFRectangle(sFRectangle);
        sFRectangle2.Y += sFSize.H;
        sFRectangle2.H = Math.max(0, sFRectangle2.H - sFSize.H);
        this.lqr.j(sFRectangle2);
        sFRectangle.X = 0;
        sFRectangle.Y = 0;
        this.lqo.j(sFRectangle);
        this.lqq.j(sFRectangle);
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }
}


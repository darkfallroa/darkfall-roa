// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ids
extends ggb {
    private boolean Initialized;
    private SFPoint iLO;
    private int iLP;
    private int iLQ;
    private boolean iLR;

    public ids(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, bsp bsp2) {
        super(hnf2, string, sFPoint, sFSize, bsp2);
    }

    public final SFPoint bBR() {
        return this.iLO;
    }

    public final void D(SFPoint sFPoint) {
        this.iLO = sFPoint;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.iLP = this.getWidth();
        this.iLQ = this.getHeight();
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        if (this.iLO != null) {
            assert (!this.iLR);
            this.iLR = true;
            this.layout();
            this.iLR = false;
        }
    }

    private void layout() {
        eqi eqi2;
        int n2;
        assert (this.Initialized);
        super.cL();
        int n3 = this.getWidth();
        int n4 = this.getHeight();
        int n5 = n3 - this.iLP;
        int n6 = n4 - this.iLQ;
        int n7 = this.yk().size();
        SFRectangle[] sFRectangleArray = new SFRectangle[n7];
        for (n2 = 0; n2 < n7; ++n2) {
            eqi2 = (eqi)this.yk().get(n2);
            if (eqi2 == this.bdH()) continue;
            SFRectangle sFRectangle = eqi2.aGe();
            if (this.iLO.Y != -1 && sFRectangle.Y + sFRectangle.H > this.iLO.Y) {
                if (sFRectangle.Y > this.iLO.Y) {
                    sFRectangle.Y += n6;
                } else {
                    sFRectangle.H += n6;
                }
            }
            if (this.iLO.X != -1 && sFRectangle.X + sFRectangle.W > this.iLO.X) {
                if (sFRectangle.X > this.iLO.X) {
                    sFRectangle.X += n5;
                } else {
                    sFRectangle.W += n5;
                }
            }
            if (sFRectangle.W < 0 || sFRectangle.H < 0) {
                return;
            }
            sFRectangleArray[n2] = sFRectangle;
        }
        for (n2 = 0; n2 < n7; ++n2) {
            eqi2 = (eqi)this.yk().get(n2);
            if (eqi2 == this.bdH()) continue;
            eqi2.j(sFRectangleArray[n2]);
        }
        this.iLP = n3;
        this.iLQ = n4;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}


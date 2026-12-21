// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kuh
extends laz {
    private boolean Initialized;
    private SFPoint baex;
    private int baey;
    private int baez;
    private boolean bafa;

    public kuh(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2) {
        super(kbr2, string, sFPoint, sFSize, lbb2);
    }

    public final SFPoint pnf() {
        return this.baex;
    }

    public final void aca(SFPoint sFPoint) {
        this.baex = sFPoint;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.baey = this.ovt();
        this.baez = this.ovu();
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        if (this.baex != null) {
            assert (!this.bafa);
            this.bafa = true;
            this.mrg();
            this.bafa = false;
        }
    }

    private void mrg() {
        SFComponent sFComponent;
        int n;
        assert (this.Initialized);
        super.lzw();
        int n2 = this.ovt();
        int n3 = this.ovu();
        int n4 = n2 - this.baey;
        int n5 = n3 - this.baez;
        int n6 = this.oxp().size();
        SFRectangle[] sFRectangleArray = new SFRectangle[n6];
        for (n = 0; n < n6; ++n) {
            sFComponent = (SFComponent)this.oxp().get(n);
            if (sFComponent == this.psi()) continue;
            SFRectangle sFRectangle = sFComponent.ovv();
            if (this.baex.Y != -1 && sFRectangle.Y + sFRectangle.H > this.baex.Y) {
                if (sFRectangle.Y > this.baex.Y) {
                    sFRectangle.Y += n5;
                } else {
                    sFRectangle.H += n5;
                }
            }
            if (this.baex.X != -1 && sFRectangle.X + sFRectangle.W > this.baex.X) {
                if (sFRectangle.X > this.baex.X) {
                    sFRectangle.X += n4;
                } else {
                    sFRectangle.W += n4;
                }
            }
            if (sFRectangle.W < 0 || sFRectangle.H < 0) {
                return;
            }
            sFRectangleArray[n] = sFRectangle;
        }
        for (n = 0; n < n6; ++n) {
            sFComponent = (SFComponent)this.oxp().get(n);
            if (sFComponent == this.psi()) continue;
            sFComponent.aai(sFRectangleArray[n]);
        }
        this.baey = n2;
        this.baez = n3;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}


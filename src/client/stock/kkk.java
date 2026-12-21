// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kkk
extends kkd {
    private final kvo ayvv;
    private final kay ayvw;
    private final kvo ayvx;
    private final kay ayvy;
    private boolean Initialized;

    public final kvo[] yqb() {
        return new kvo[]{this.ayvv, this.ayvx};
    }

    public kkk(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2) {
        super(kbr2, string, sFPoint, sFSize, false);
        assert (lbb2 != null);
        this.ayvw = new kay(kbr2, null, SFPoint.ZERO, SFSize.btwg);
        this.aal(this.ayvw);
        this.ayvv = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, lbb2.bbdt);
        this.ayvw.aal(this.ayvv);
        this.ayvv.abw(lbb2.bbdu);
        this.ayvy = new kay(kbr2, null, SFPoint.ZERO, SFSize.btwg);
        this.aal(this.ayvy);
        this.ayvx = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, lbb2.bbdt);
        this.ayvx.abw(lbb2.bbdu);
        this.ayvy.aal(this.ayvx);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bat(true);
        this.pib();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.pib();
    }

    @Override
    protected SFComponent aac(SFPoint sFPoint, Class clazz) {
        SFComponent sFComponent = super.aac(sFPoint, clazz);
        if ((sFComponent == this.ayvy || sFComponent == this.ayvw) && clazz.isAssignableFrom(laz.class)) {
            sFComponent = this.phu();
        }
        return sFComponent;
    }

    @Override
    protected int aak(SFDimension sFDimension) {
        int n = super.aak(sFDimension);
        return n + this.phu().aaq(sFDimension, this.aaf(sFDimension));
    }

    @Override
    protected void nii() {
        super.nii();
        this.pib();
    }

    @Override
    protected void phz() {
        super.phz();
        this.pib();
    }

    private void pib() {
        laz laz2 = this.phu();
        SFRectangle sFRectangle = new SFRectangle(laz2 == null ? SFPoint.ZERO : laz2.ovm(), this.aak(SFDimension.HORIZONTAL) + this.ovt(), this.aak(SFDimension.VERTICAL) + this.ovu());
        SFSize sFSize = this.phx();
        SFRectangle sFRectangle2 = new SFRectangle(sFRectangle);
        sFRectangle2.X += sFSize.W;
        sFRectangle2.W = Math.max(0, sFRectangle2.W - sFSize.W);
        sFRectangle2.H = sFSize.H;
        this.ayvw.aai(sFRectangle2);
        sFRectangle2 = new SFRectangle(sFRectangle);
        sFRectangle2.Y += sFSize.H;
        sFRectangle2.H = Math.max(0, sFRectangle2.H - sFSize.H);
        this.ayvy.aai(sFRectangle2);
        sFRectangle.X = 0;
        sFRectangle.Y = 0;
        this.ayvv.aai(sFRectangle);
        this.ayvx.aai(sFRectangle);
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
    }
}


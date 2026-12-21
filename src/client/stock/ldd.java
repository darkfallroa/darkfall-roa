// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ldd
extends lcs {
    private final ldg bblm;
    private final ndk bbln;
    private final SFControlButton bblo;
    private final double bblp;
    private final double bblq;
    private final boolean bblr;
    private final double bbls;
    private final ndk bblt = new lde(this);
    private boolean Initialized;
    ldf bblu;
    private double axes;
    private double axeo;

    public ldd(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ldg ldg2, nki nki2, double d, double d2, boolean bl, double d3, double d4, ndk ndk2) {
        this(kbr2, string, sFPoint, sFSize, ldg2, nki2, d, d2, bl, d3, d4, ndk2, null);
    }

    public ldd(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ldg ldg2, nki nki2, double d, double d2, boolean bl, double d3, double d4, ndk ndk2, kdu kdu2) {
        super(kbr2, string, sFPoint, sFSize != null ? sFSize : nki2.btyc, ldg2.bblx.bbjh, kdu2);
        assert (d <= d3);
        assert (d3 <= d2);
        this.bblm = ldg2;
        this.bblp = d;
        this.bblq = d2;
        this.bblr = bl;
        this.bbls = d4;
        this.bbln = ndk2;
        this.axes = d3;
        this.bblo = new lft(kbr2, null, SFPoint.ZERO, sFSize, SFControlButton$Mode.Toggle, ldg2.bblx, nki2);
        this.aal(this.bblo);
    }

    public final double pul() {
        return this.axes;
    }

    public final void ahs(double d) {
        if (this.axes == d) {
            return;
        }
        this.axes = d;
        if (this.Initialized) {
            this.pum();
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bat(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    protected void pum() {
        this.bbln.observeEvent();
    }

    @Override
    protected void pty() {
        this.ahs(this.bblu.puv());
    }

    @Override
    protected void ptz() {
        this.ahs(this.axeo);
    }

    @Override
    protected SFComponent pua() {
        SFSize sFSize = new SFSize(16, 64);
        SFPoint sFPoint = new SFPoint((this.ovt() - sFSize.W) / 2, this.ovu());
        sFPoint = this.axfv.axln.aaa((SFComponent)this, sFPoint);
        this.bblu = new ldf(this.axfv, null, sFPoint, sFSize, this.bblm.bbly, this.bblp, this.bblq, this.bblr, this.axes, this.bbls, this.bblt);
        return this.bblu;
    }

    @Override
    protected void bgp(boolean bl) {
        if (bl) {
            this.axeo = this.axes;
        }
        this.bblo.bgn(bl);
        super.bgp(bl);
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
    }
}


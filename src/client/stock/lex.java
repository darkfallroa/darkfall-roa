// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class lex
extends koc {
    private final SFComponentBorder bbrt;
    private final ley bbru;
    private boolean Initialized;
    private SFComponent axtr;

    public lex(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ley ley2) {
        super(kbr2, string, sFPoint, sFSize, ley2.bbrw);
        this.bbru = ley2;
        this.bbrt = new SFComponentBorder(kbr2, null, SFPoint.ZERO, sFSize, this.bbru.bbrx);
        this.aal(this.bbrt);
    }

    public final SFComponent pvm() {
        return this.axtr;
    }

    public final void abf(SFComponent sFComponent) {
        this.axtr = sFComponent;
        this.aal(this.axtr);
        this.aar(this.axtr);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bat(true);
        this.Initialized = true;
        this.pry();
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
        this.pry();
    }

    @Override
    public SFRectangle getClientRect() {
        int n = this.bbru.bbrx.pim();
        int n2 = this.bbru.bbrx.pin();
        int n3 = this.bbru.bbrx.pio();
        int n4 = this.bbru.bbrx.pip();
        return new SFRectangle(n, n2, Math.max(0, this.ovt() - (n + n3)), Math.max(0, this.ovu() - (n2 + n4)));
    }

    private void pry() {
        SFRectangle sFRectangle = this.ovw();
        this.bbrt.aai(sFRectangle);
        sFRectangle = this.getClientRect();
        sFRectangle = this.bbrt.aaa((SFComponent)this, sFRectangle);
        this.axtr.aai(sFRectangle);
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
    }
}


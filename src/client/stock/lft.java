// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lft
extends SFControlButton {
    private final kvo bbva;
    private boolean Initialized;
    private nki aroj;

    public lft(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, lcp lcp2, nki nki2) {
        this(kbr2, string, sFPoint, sFSize, sFControlButton$Mode, lcp2, nki2, null);
    }

    public lft(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, lcp lcp2, nki nki2, kdu kdu2) {
        super(kbr2, string, sFPoint, sFSize != null ? sFSize : nki2.btyc, sFControlButton$Mode, lcp2, kdu2);
        this.aroj = nki2;
        this.bbva = new kvo(this.axfv, null, SFPoint.ZERO, this.ovl(), this.aroj.dyk(0));
        this.aal(this.bbva);
    }

    public final nki pvw() {
        return this.aroj;
    }

    public final void aaa(nki nki2) {
        this.aroj = nki2;
        this.pka();
    }

    public final void acd(SFColorRGBA sFColorRGBA) {
        this.bbva.abw(sFColorRGBA);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.pka();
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
        this.bbva.ahm(this.ovt(), this.ovu());
    }

    @Override
    protected void pka() {
        super.pka();
        int n = this.ptn() ? 1 : 0;
        nkh nkh2 = this.aroj.dyk(n);
        this.bbva.aag(nkh2);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}


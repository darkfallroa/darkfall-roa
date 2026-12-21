// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lfd
extends lff {
    private final kvo bbsm;
    private final lfe bbsn;
    private boolean Initialized;

    public lfd(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, lfe lfe2, nkh nkh2) {
        super(kbr2, string, sFPoint, sFSize, sFControlButton$Mode, lfe2.bbsp);
        assert (nkh2 != null);
        this.bbsn = lfe2;
        this.bbsm = new kvo(kbr2, null, SFPoint.ZERO, sFSize, nkh2);
        this.aal(this.bbsm);
    }

    public void aak(nkh nkh2) {
        assert (this.Initialized);
        this.bbsm.aag(nkh2);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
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
    public void ptm() {
        assert (this.Initialized);
        super.ptm();
        SFPoint sFPoint = SFPoint.ZERO;
        if (this.ptl()) {
            sFPoint = sFPoint.newAdded(this.bbsn.bbsq);
        }
        this.bbsm.abk(sFPoint);
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.bbsm.ahm(this.ovt(), this.ovu());
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}


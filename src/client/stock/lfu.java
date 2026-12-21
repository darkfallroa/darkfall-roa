// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lfu
extends SFControlButton {
    private final lfv bbvc;
    private final kvo bbvd;
    private boolean Initialized;

    public lfu(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lfv lfv2) {
        this(kbr2, string, sFPoint, sFSize, lfv2, null);
    }

    public lfu(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lfv lfv2, kdu kdu2) {
        super(kbr2, string, sFPoint, sFSize != null ? sFSize : lfv2.bbvg.dyk((int)0).btxx, SFControlButton$Mode.Toggle, lfv2.bbvf, kdu2);
        this.bbvc = lfv2;
        this.bbvd = new kvo(kbr2, null, new SFPoint(0, 0), sFSize, lfv2.bbvg.dyk(0));
        this.aal(this.bbvd);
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
    protected void pka() {
        super.pka();
        nki nki2 = this.ptk() ? this.bbvc.bbvh : this.bbvc.bbvg;
        int n = this.ptn() ? 1 : 0;
        nkh nkh2 = nki2.dyk(n);
        this.bbvd.aag(nkh2);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}


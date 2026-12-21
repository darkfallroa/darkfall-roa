// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lez
extends SFControlButton {
    private final lfa bbrz;
    private final kvo bbsa;
    private final SFComponentText bbsb;
    private boolean Initialized;

    public static SFSize aaa(kbr kbr2, lfa lfa2, String string) {
        SFSize sFSize = kbr2.aaa(lfa2.bbsg.bapz, string);
        int n = lfa2.bbse.btyc.W + lfa2.bbsf + sFSize.W;
        int n2 = Math.max(lfa2.bbse.btyc.H, sFSize.H);
        return new SFSize(n, n2);
    }

    public lez(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lfa lfa2, String string2) {
        this(kbr2, string, sFPoint, sFSize, lfa2, string2, null);
    }

    public lez(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lfa lfa2, String string2, kdu kdu2) {
        super(kbr2, string, sFPoint, sFSize, SFControlButton$Mode.Toggle, lfa2.bbsd, kdu2);
        assert (string2 != null);
        this.bbrz = lfa2;
        if (this.ovu() < lfa2.bbse.btyc.H) {
            this.ddx(lfa2.bbse.btyc.H);
        }
        this.bbsa = new kvo(kbr2, null, new SFPoint(0, (this.ovu() - lfa2.bbse.btyc.H) / 2), null, lfa2.bbse.dyk(0));
        this.aal(this.bbsa);
        int n = lfa2.bbse.btyc.W + lfa2.bbsf;
        this.bbsb = new SFComponentText(kbr2, null, new SFPoint(n, 0), new SFSize(this.ovt() - n, this.ovu()), lfa2.bbsg, string2);
        this.aal(this.bbsb);
    }

    public void setText(String string) {
        assert (this.Initialized);
        this.bbsb.bdx(string);
    }

    public int pqk() {
        if (this.bbsb != null) {
            return this.bbsb.pqk();
        }
        return 0;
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
        int n = this.ptn() ? 1 : 0;
        nkh nkh2 = this.bbrz.bbse.dyk(n);
        this.bbsa.aag(nkh2);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}


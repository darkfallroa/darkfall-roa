// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lfp
extends lff {
    protected final SFComponentText bbuc;
    private final lfq bbud;
    private boolean Initialized;

    public lfp(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, lfq lfq2, String string2) {
        super(kbr2, string, sFPoint, sFSize, sFControlButton$Mode, lfq2.bbuf);
        assert (string2 != null);
        this.bbud = lfq2;
        this.bbuc = new SFComponentText(kbr2, null, SFPoint.ZERO, SFSize.btwg, lfq2.bbug, string2);
        this.aal(this.bbuc);
    }

    public void setText(String string) {
        this.bbuc.bdx(string);
    }

    public String getText() {
        return this.bbuc.pqo();
    }

    public void aad(kwy kwy2) {
        this.bbuc.aab(kwy2);
    }

    public void acc(SFColorRGBA sFColorRGBA) {
        this.bbuc.abw(sFColorRGBA);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        this.mag();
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
        this.mag();
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.mag();
    }

    private void mag() {
        int n = this.bbud.bbuh;
        int n2 = this.bbud.bbui;
        if (this.ptl()) {
            n += this.bbud.bbul.W;
            n2 += this.bbud.bbul.H;
        }
        this.bbuc.aaj(n, n2, Math.max(0, this.ovt() - (this.bbud.bbuh + this.bbud.bbuj)), Math.max(0, this.ovu() - (this.bbud.bbui + this.bbud.bbuk)));
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}


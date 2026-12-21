// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lfr
extends lfp {
    private lfq bbud;
    private kvo bbuo;
    private lft arno;
    public boolean bbup;
    private List bbuq;
    private nkh axlw;
    private boolean Initialized;

    public lfr(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, lfq lfq2, String string2) {
        super(kbr2, string, sFPoint, sFSize, sFControlButton$Mode, lfq2, string2);
        assert (string2 != null);
        this.bbud = lfq2;
        this.pvu();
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

    public void pvu() {
        this.aaa("", null, null);
    }

    public void aaa(String string, SFSize sFSize, SFColorRGBA sFColorRGBA) {
        if (string == "") {
            string = "gui/main_menu/mainmenu_background.dds";
        }
        if (sFSize == null) {
            sFSize = new SFSize(352, 36);
        }
        this.aaa(new nkh(sFSize.W, sFSize.H, string, true, true), sFColorRGBA);
    }

    public void aaa(nkh nkh2, SFColorRGBA sFColorRGBA) {
        if (this.bbuo != null) {
            this.bbuo.ous();
            this.bbuo = null;
        }
        this.bbuo = new kvo(this.axfv, null, new SFPoint(0, 0), new SFSize(this.ovt(), this.ovu()), nkh2);
        this.aal(this.bbuo);
        this.bbuo.bew(true);
        if (sFColorRGBA != null) {
            this.bbuo.abw(sFColorRGBA);
        }
    }

    @Override
    public boolean bga(boolean bl) {
        if (this.bbuo != null) {
            this.bbuo.bew(!bl);
        }
        super.bga(bl);
        return true;
    }

    public void aeq(List list) {
        this.aab(null, list);
    }

    public void aab(nkh nkh2, List list) {
        if (list != null) {
            this.bbuq = list;
            this.bbup = true;
            if (nkh2 != null) {
                this.axlw = nkh2;
            }
        } else {
            this.bbup = false;
        }
    }

    public SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall pvv() {
        return this.lyt().mfz();
    }

    @Override
    public void lzu() {
        if (this.bbup) {
            assert (this.Initialized);
            assert (this.own());
            this.axfv.aaa(this.axlw, this.bbuq);
            return;
        }
        super.lzu();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}


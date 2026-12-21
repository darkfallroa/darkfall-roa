// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class khx
extends kgd {
    private lfp ayiu;
    private final SFGuiDarkfall ayiv;
    private final int ayiw = 200;

    public khx(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.ayiv = sFGuiDarkfall;
        this.abn(new SFPoint(0, 25));
    }

    private void abn(SFPoint sFPoint) {
        this.ayiu = new lfp(this.axfv, "Legacy journal button", sFPoint, new SFSize(200, 30), SFControlButton$Mode.Click, this.ayiv.awyx, nfb.bssa.fjh());
        this.pfm();
        this.aal(this.ayiu);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.pfm();
    }

    private void pfm() {
        this.ayiu.ddu(this.ovl().sjr().W - 100);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
    }

    private void bal(boolean bl) {
        if (this.ayiu != null) {
            this.ayiu.pti().aaa(bl, this.ayiv.ansj.amma);
        }
    }
}


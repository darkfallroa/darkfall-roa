// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class juf
extends hpd {
    private final ndk avxg = new jug(this);

    public juf(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "ENCHANTING", 372, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new hvc(nfb.bqtk), new kec(this.avxg), new hvd(true), new hva(this.cxe(256)));
        juh juh2 = new juh(this, this.amlx, null, SFPoint.ZERO, new SFSize(0, this.amlx.axco.asom.baox), this.amlx.axco.asom, false, false);
        ixk ixk2 = new ixk(this.amlx, null, SFPoint.ZERO, new SFSize(775, 555), this.amlx.axco, (kwm)juh2);
        ixk2.aaa(new juj(this));
        hus2.aaz(ixk2);
        ixk2.czy(0);
        SFSize sFSize = new SFSize(785, 565);
        sFSize = sFSize.aau(hus2.mpd().aorp.axdw.axud.piq());
        hus2.aak(sFSize);
        int n = 24;
        lft lft2 = new lft((kbr)this.amlx, null, new SFPoint(hus2.ovl().W - n - 100, 2), new SFSize(n, n), SFControlButton$Mode.Click, this.amlx.awyr, this.amlx.annr.ankm);
        lft2.pti().aaa(true, new juk(this));
        hus2.aal(lft2);
        SFPoint sFPoint = this.amlx.abn(sFSize);
        hus2.abk(sFPoint);
        return hus2;
    }

    @Override
    protected void lxh() {
        if (this.mfm()) {
            this.ogb();
        }
        super.lxh();
    }

    void ogb() {
        this.amlx.mfz().aofv.oje();
    }

    static /* synthetic */ SFGuiDarkfall aaa(juf juf2) {
        return juf2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aab(juf juf2) {
        return juf2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aac(juf juf2) {
        return juf2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aad(juf juf2) {
        return juf2.amlx;
    }
}


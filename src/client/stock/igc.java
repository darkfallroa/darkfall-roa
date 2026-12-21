// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class igc
extends lay {
    final ndp aqbw = new igd(this);
    final ndp aqbx = new ige(this);
    private final ixk aqby;
    private final ndk aqbz = new igf(this);
    private final ndk aqca = new igg(this);
    private igj aqcb = null;
    private hsc aqcc;
    private ndk aqcd;
    private final SFGuiDarkfall aqce;
    private kay aqcf;
    private lfp aqcg;
    private lfp aqch;

    void aah(hsc hsc2) {
        if (hsc2 == null) {
            return;
        }
        this.aqcc = hsc2;
    }

    public igc(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, ipi ipi2, ndk ndk2) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.aqby = new ixk(sFGuiDarkfall, "", new SFPoint(-8, 0), sFSize.ajy(18, -30), sFGuiDarkfall.axco, false, false);
        this.aqce = sFGuiDarkfall;
        this.aqcd = ndk2;
        this.aqcc = ipi2.ngb();
        SFRectangle sFRectangle = this.getClientRect();
        sFRectangle.setSize(sFRectangle.getSize().aav(new SFSize(26, 90)));
        kzr kzr2 = new kzr(sFGuiDarkfall.axch, 16, sFGuiDarkfall.awub, sFGuiDarkfall.awub, sFGuiDarkfall.awts, sFGuiDarkfall.awuc, sFGuiDarkfall.annr.awhl);
        this.aqby.aaa(new igh(this, sFGuiDarkfall));
        this.aqby.aaa(new igi(this, sFGuiDarkfall));
        this.aqby.czy(0);
        this.aal(this.aqby);
        this.aqcf = new kay(sFGuiDarkfall, null, new SFPoint(0, sFRectangle.H), new SFSize(sFSize.W, 42));
        this.aqcf.aaa(SFColorFactory$Color.OFF_BLACK.getColor(), sFGuiDarkfall.awtk.awhl);
        this.aal(this.aqcf);
        int n = this.aqcf.ovu();
        this.aqch = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() - 140, n -= sFGuiDarkfall.axav.azmj.H), sFGuiDarkfall.axav.azmj, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Close");
        this.aqcf.aal(this.aqch);
        this.aqcg = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.aqch.ovn() - 105, n), sFGuiDarkfall.axav.azml, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Next");
        this.aqcf.aal(this.aqcg);
        this.aqch.ahl(this.aqcf.ovt() - this.aqch.ovt() - 25, 8);
        this.aqcg.abk(this.aqch.ovm().newSubtracted(new SFSize(this.aqch.ovt() + 5, 0)));
        this.aqby.aak(this.ovl().ajy(10, -30));
        this.aqcf.ddw(this.aqby.ovt());
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.mze();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    @Override
    public void lzw() {
        this.mze();
        super.lzw();
    }

    private void mze() {
        this.aqby.aak(this.ovl().ajy(18, -30));
        this.aqcf.ddw(this.aqby.ovt());
        this.aqcf.aaa(SFColorFactory$Color.OFF_BLACK.getColor(), this.aqce.awtk.awhl);
        this.aqch.ahl(this.aqcf.ovt() - this.aqch.ovt() - 25, 8);
        this.aqcg.abk(this.aqch.ovm().newSubtracted(new SFSize(this.aqch.ovt() + 5, 0)));
        this.aqcf.abk(new SFPoint(0, this.oxx().H - this.aqcf.ovu()));
    }

    void mzf() {
        if (this.aqcb != null) {
            this.aqcb.close();
        }
        this.aqcd.observeEvent();
    }

    void mzg() {
        this.aqcb = igj.aaa(this.aqce, this.aqcc);
    }

    private void bal(boolean bl) {
        this.aqcg.pti().aaa(bl, this.aqbz);
        this.aqch.pti().aaa(bl, this.aqca);
    }

    private void mzh() {
        eqr eqr2 = (eqr)this.aqce.bcby.chs(2052);
        eqr2.bfa(net.bpbh);
        eqr2.aal(net.bpct);
        eqr2.afuq = SFCameraManager$CameraControllerTypes.DYE_CAM;
        eqr2.ConfigType = 1;
        eqr2.afur = false;
        this.aqce.mfz().aofz.abz(eqr2);
    }

    private void mzi() {
        eqr eqr2 = (eqr)this.aqce.bcby.chs(2052);
        eqr2.bfa(net.bpbh);
        eqr2.aal(net.bpct);
        eqr2.ConfigType = 2;
        eqr2.afur = true;
        eqr2.afus = SFCameraManager$CameraControllerTypes.DYE_CAM;
        this.aqce.mfz().aofz.abz(eqr2);
    }
}


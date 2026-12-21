// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class sin
extends hpd {
    private final ndk cvym = new hpi(this);
    private final ndk cvyn = new sio(this);
    private final ndk cvyo = new sip(this);
    private boolean cvyp;

    public sin(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "CROSSHAIR", 276, null);
        sFGuiDarkfall.crih.crcd.aaa(true, this.cvyn);
    }

    void cad(boolean bl) {
        if (bl == this.cvyp) {
            return;
        }
        this.cvyp = bl;
        this.amlx.axkj.rym().aaa(bl, this.cvyo);
    }

    @Override
    protected void lxh() {
        this.amlx.crih.xsf();
        this.cad(false);
        this.amlx.crih.crcd.aaa(false, this.cvyn);
        super.lxh();
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        ryi ryi2 = new ryi(this.amlx, null, SFPoint.ZERO);
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, SFSize.btwg, hvf2, new hvc(nfb.cxjr), new kec(this.cvym), new hvd(true), new hva(this.cxe(256)));
        hus2.aak(ryi2.ovl().aau(hvf2.aorp.axdw.axud.piq()));
        hus2.aaz(ryi2);
        hus2.abk(this.amlx.aae(this.amlx.annr.angk, hus2.ovl()));
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        if (!bl) {
            this.amlx.crih.xsf();
            this.cad(false);
        }
        this.amlx.crih.crce.say();
    }

    static /* synthetic */ SFGuiDarkfall aaa(sin sin2) {
        return sin2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aab(sin sin2) {
        return sin2.amlx;
    }
}


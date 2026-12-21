// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jxr
extends hpd {
    public final ndk awdl = new jxs(this);
    private final ndk awdm = new jxt(this);
    boolean amkw;

    public jxr(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "TRADING", 372, null);
        this.ahp(true);
        this.amkw = true;
    }

    @Override
    protected hus mfr() {
        assert (this.amkw);
        SFSize sFSize = ize.aab(this.amlx);
        ize ize2 = new ize(this.amlx, null, SFPoint.ZERO, sFSize);
        hvf hvf2 = this.amlx.anqt;
        sFSize = sFSize.aau(hvf2.aorp.axdw.axud.piq());
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.angm, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new hvc(nfb.bqtq), new kec(this.awdl), new hvd(true), new hva(this.cxe(256)));
        hus2.aaz(ize2);
        return hus2;
    }

    @Override
    protected void lxh() {
        assert (this.amkw);
        this.ahp(false);
        this.amkw = false;
        super.lxh();
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        boolean bl = super.aac(sFPersistence);
        if (sFPersistence.isReading()) {
            this.osj();
        }
        return bl;
    }

    public void osj() {
        boolean bl = this.amlx.mfz().aofq.oop();
        this.amlx.anta.bay(bl);
    }

    private void ahp(boolean bl) {
        this.amlx.mfz().aofq.oon().aaa(bl, this.awdm);
    }

    static /* synthetic */ SFGuiDarkfall aaa(jxr jxr2) {
        return jxr2.amlx;
    }
}


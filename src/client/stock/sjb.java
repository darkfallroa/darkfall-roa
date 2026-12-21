// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class sjb
extends hpd {
    private static final SFSize cvzx = new SFSize(760, 580);
    private final ndk cvzy = new sjc(this);
    private final ndk cvzz = new sjd(this);

    public sjb(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "SLAYERBOARD", 196, null);
        this.ahp(true);
        this.ort();
    }

    @Override
    protected void lxh() {
        this.ahp(false);
        super.lxh();
    }

    @Override
    protected void bax(boolean bl) {
        if (!bl && this.amlx.mfz().aofx.ojx() && this.amlx.mfz().aofx.ylp()) {
            this.amlx.mfz().aofx.ojv();
            return;
        }
        super.bax(bl);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anoz;
        SFSize sFSize = cvzx;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.ange, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new hvc(nfb.cxqn), new kec(this.cvzy), new hvd(true), new hva(this.cxe(256)));
        sla sla2 = new sla(this.amlx, null, cvzx, true);
        hus2.aaz(sla2);
        return hus2;
    }

    void ort() {
        boolean bl = this.amlx.mfz().aofx.ojx() && this.amlx.mfz().aofx.ylp();
        this.bay(bl);
    }

    private void ahp(boolean bl) {
        this.amlx.mfz().aofx.oju().aaa(bl, this.cvzz);
    }

    static /* synthetic */ SFGuiDarkfall aaa(sjb sjb2) {
        return sjb2.amlx;
    }
}


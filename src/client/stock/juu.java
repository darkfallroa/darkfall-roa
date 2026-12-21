// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class juu
extends hpd {
    private final ndk avyb = new juv(this);
    private final ndk avyc = new juw(this);

    public juu(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "INTERACTION", 204, null);
        this.ahp(true);
        this.ort();
    }

    @Override
    protected void lxh() {
        this.ahp(false);
        super.lxh();
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        SFSize sFSize = new SFSize(520, 610);
        SFPoint sFPoint = this.amlx.abn(sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(new SFSize(520, 610), new SFSize(520, 2210)), new hvc(nfb.bqti), new kec(this.avyb), new hvd(true), new hva(this.cxe(256)));
        ijd ijd2 = new ijd(this.amlx, null, SFPoint.ZERO, SFSize.btwg, this.amlx.mfz().aofx);
        hus2.aaz(ijd2);
        return hus2;
    }

    void ort() {
        boolean bl = this.lyu().aofx.ojx() && !this.lyu().aofx.ylp();
        this.bay(bl);
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        boolean bl = super.aac(sFPersistence);
        if (sFPersistence.isReading()) {
            this.ort();
        }
        return bl;
    }

    @Override
    protected void bax(boolean bl) {
        if (!bl && this.lyu().aofx.ojx()) {
            this.amlx.mfz().aofx.ojv();
            return;
        }
        super.bax(bl);
    }

    public void xyc() {
        if (!this.mfm() || this.mfl() == null) {
            return;
        }
        SFComponent sFComponent = this.mfl().pcu();
        if (sFComponent instanceof ijd) {
            ((ijd)sFComponent).xyc();
        }
    }

    private SFGuiManagerDarkfall lyu() {
        return this.amlx.mfz();
    }

    private void ahp(boolean bl) {
        this.lyu().aofx.oju().aaa(bl, this.avyc);
    }

    static /* synthetic */ SFGuiDarkfall aaa(juu juu2) {
        return juu2.amlx;
    }
}


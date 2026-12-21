// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jsd
extends hpd {
    private final jsg avtb;
    private final hjm avtc;
    private final hpi avtd = new hpi(this);
    private final ndk avte = new jse(this);
    private final ndk avtf = new jsf(this);

    void orc() {
        this.bes(this.amlx.mfz().aofn.mcu().sse());
    }

    private void bes(boolean bl) {
        if (this.avtc.lzg() == bl) {
            return;
        }
        if (bl) {
            this.avtc.ayn(this.avtb.avto);
        }
        this.avtc.aed(bl);
        assert (this.avtc.lzg() == bl);
    }

    public jsd(SFGuiDarkfall sFGuiDarkfall, jsg jsg2) {
        super(sFGuiDarkfall, jsg2.avtj, jsg2.avtk, 284, jsg2.avtp);
        this.avtb = jsg2;
        this.avtc = new hjm(sFGuiDarkfall);
        this.orc();
        this.ahp(true);
    }

    @Override
    protected hus mfr() {
        this.bes(true);
        hvf hvf2 = this.amlx.anpi;
        SFSize sFSize = this.avtb.avtm;
        SFPoint sFPoint = this.amlx.aae(this.avtb.avtl, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.amqx, this.amlx.annr.amqw), new hvc(this.avtb.avtn), new kec(this.avtd), new hvd(true), new hva(this.cxe(256)));
        hus2.pcs().aaa(true, this.avte);
        hkl hkl2 = new hkl(this.amlx, null, SFPoint.ZERO, this.avtb.avtm.aav(hvf2.aorp.axdw.axud.piq()), this.amlx.anqr, this.avtc, this.avtc.ehf(), this.avtb.avto);
        hus2.aaz(hkl2);
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        if (!bl) {
            this.mfl().pcs().aaa(false, this.avte);
        }
        super.bax(bl);
        if (bl) {
            hkl hkl2 = (hkl)this.mfl().pcu();
            hkl2.owt();
        }
        if (!bl) {
            this.orc();
        }
        ActionObservers$EVENT.HELP.triggerEvent();
    }

    @Override
    protected void lxh() {
        if (this.avtc.lzg()) {
            this.avtc.aed(false);
        }
        assert (!this.avtc.lzg());
        this.avtc.dispose();
        this.ahp(false);
        super.lxh();
    }

    final void ord() {
        hus hus2 = this.mfl();
        hkl hkl2 = (hkl)hus2.pcu();
        ian ian2 = hkl2.alny;
        boolean bl = hus2.pct();
        ian2.bbu(bl);
    }

    private void ahp(boolean bl) {
        this.amlx.mfz().aofn.mcu().sqw().aaa(bl, this.avtf);
    }
}


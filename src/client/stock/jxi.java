// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jxi
extends hpd {
    public final jxj awcr;

    public jxi(SFGuiDarkfall sFGuiDarkfall, jxj jxj2) {
        super(sFGuiDarkfall, null, jxj2.awct, 286, jxj2.awcz);
        this.awcr = jxj2;
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        SFSize sFSize = this.awcr.awcv;
        SFPoint sFPoint = this.amlx.aae(this.awcr.awcu, sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.amxw, this.amlx.annr.amxx), new hvc(this.awcr.awcw), new kec(new hpi(this)), new hvd(true), new hva(this.cxe(256)));
        iwz iwz2 = new iwz(this.amlx, null, SFPoint.ZERO, SFSize.btwg, this.awcr.awcx, this.awcr.awcy);
        hus2.aaz(iwz2);
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        ActionObservers$EVENT.SKILLS.triggerEvent();
        ActionObservers$EVENT.SPELLS.triggerEvent();
    }
}


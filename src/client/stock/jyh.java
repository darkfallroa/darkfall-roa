// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jyh
extends hpd {
    public ndk awat = new jyi(this);

    public jyh(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "VITALSTATS", 319, lll.bddg);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = jyh.aah(this.amlx);
        SFSize sFSize = this.amlx.annr.amya;
        sFSize = sFSize.aau(jyh.aah((SFGuiDarkfall)this.amlx).aorp.axdw.axud.piq());
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anft, sFSize);
        hxm hxm2 = new hxm(this.amlx, null, sFPoint, sFSize, hvf2, this.cxe(256), this.awat);
        jba jba2 = new jba(this.amlx, null, SFPoint.ZERO, this.amlx.annr.amya);
        hxm2.aaz(jba2);
        return hxm2;
    }

    public static hvf aah(SFGuiDarkfall sFGuiDarkfall) {
        return sFGuiDarkfall.anox;
    }

    final hxm osq() {
        return (hxm)this.mfl();
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        ActionObservers$EVENT.VITALSTATS.triggerEvent();
    }
}


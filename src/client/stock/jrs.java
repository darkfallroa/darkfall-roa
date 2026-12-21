// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jrs
extends hpd {
    private final ndk avsm = new jrt(this);
    protected final SFGuiDarkfall avsn;

    public jrs(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "STORERECEIVINGWINDOW", 276, lll.bddo);
        this.avsn = sFGuiDarkfall;
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.avsn.anpi;
        SFSize sFSize = new SFSize(400, 400);
        SFPoint sFPoint = this.avsn.aae(new SFPoint(0, 0), sFSize);
        hus hus2 = new hus(this.avsn, null, SFPoint.ZERO, sFSize, hvf2, new hvd(true), new ked(new SFSize(400, 400), new SFSize(400, 1500)), new jzq(true), new kec(this.avsm), new hvc(new nly("Deliveries")), new hva(this.cxe(256)));
        jro jro2 = new jro(this.avsn, null, SFPoint.ZERO, sFSize);
        hus2.aaz(jro2);
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        ActionObservers$EVENT.DELIVERIES.triggerEvent();
    }
}


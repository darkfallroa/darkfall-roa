// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hyb
extends hpd {
    private final ndk apbo = new hyc(this);
    protected final SFGuiDarkfall apbp;

    public hyb(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "ANNOUNCEMENTSWINDOW", 308, lll.bddp);
        this.apbp = sFGuiDarkfall;
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.apbp.anpi;
        SFSize sFSize = new SFSize(800, 600);
        SFPoint sFPoint = this.apbp.aae(new SFPoint((SFDarkfallConfig.bpja - sFSize.W) / 2, (SFDarkfallConfig.bpjb - sFSize.H) / 2), sFSize);
        hus hus2 = new hus(this.apbp, null, sFPoint, sFSize, hvf2, new hvd(true), new ked(new SFSize(800, 600), new SFSize(800, 1200)), new jzq(true), new kec(this.apbo), new hvc(new nly("Announcements")), new hva(this.cxe(256)));
        hxx hxx2 = new hxx(this.apbp, null, SFPoint.ZERO, sFSize);
        hus2.aaz(hxx2);
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        SFGuiManagerDarkfall sFGuiManagerDarkfall;
        super.bax(bl);
        ActionObservers$EVENT.ANNOUNCEMENTS.triggerEvent();
        if (!bl && (sFGuiManagerDarkfall = this.apbp.mfz()) != null && sFGuiManagerDarkfall.aogq != null) {
            sFGuiManagerDarkfall.aogq.nzw();
        }
    }
}


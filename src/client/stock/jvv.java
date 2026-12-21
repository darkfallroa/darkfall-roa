// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jvv
extends hpd {
    private SFGuiDarkfall anzq;
    private final ndk awaa = new jvw(this);
    private static final SFSize clqa = new SFSize(1160, 640);
    private static final SFSize awab = new SFSize(900, 520);
    private static final SFSize awac = new SFSize(2400, 1400);

    public jvv(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "ROA_JOURNAL", 348, null);
        this.anzq = sFGuiDarkfall;
    }

    @Override
    protected hus mfr() {
        SFSize sFSize = this.anzq.anoz.aorp.axdw.axud.piq();
        SFSize sFSize2 = clqa.aau(sFSize);
        SFSize sFSize3 = awab.aau(sFSize);
        SFSize sFSize4 = awac.aau(sFSize);
        SFPoint sFPoint = this.amlx.abn(sFSize2);
        this.anzq.mfz().aogb.oqo();
        hus hus2 = new hus(this.anzq, null, sFPoint, sFSize2, this.anzq.anpi, new ked(sFSize3, sFSize4), new hvc(nfb.bqtb), new kec(this.awaa), new hvd(true), new hva(this.cxe(256)));
        kgi kgi2 = new kgi(this.anzq, "Journal Window", sFSize2);
        hus2.aaz(kgi2);
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        ActionObservers$EVENT.JOURNAL.triggerEvent();
    }
}


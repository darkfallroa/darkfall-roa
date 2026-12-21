// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jtx
extends hpd {
    private final ndk avwq = new jty(this);
    private ipi avwr;
    igc avws;

    public jtx(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "CRAFTINGWINDOW", 324, null);
    }

    public void aab(ipi ipi2) {
        if (!this.mfm()) {
            this.avwr = ipi2;
        }
        this.mfn();
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpy;
        SFSize sFSize = new SFSize(600, 500);
        hus hus2 = new hus(this.amlx, null, SFPoint.ZERO, sFSize, hvf2, new hvc(new nly("Dye")), new kec(this.avwq), new hvd(false), new hva(this.cxe(256)));
        this.avws = new igc(this.amlx, "dye window", sFSize, this.avwr, this.avwq);
        hus2.aaz(this.avws);
        return hus2;
    }

    static /* synthetic */ SFGuiDarkfall aaa(jtx jtx2) {
        return jtx2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aab(jtx jtx2) {
        return jtx2.amlx;
    }
}


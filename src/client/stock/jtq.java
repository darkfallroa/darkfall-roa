// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jtq
extends hpd {
    kof apyt;
    kdw apvw = null;
    static final kuw avwi = new kuw(nfb.bqla);
    static final kuw avwj = new kuw(nfb.bqlb, false);
    final ndk avwk = new jtr(this);
    private final ndk avwl = new jts(this);

    void mxx() {
        this.amlx.mfz().aofs.ohw();
        this.mfp();
    }

    public jtq(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "CRAFTINGQUEUE", 276, null);
    }

    @Override
    protected hus mfr() {
        SFPoint sFPoint = new SFPoint(20, (SFDarkfallConfig.bpjb - 475) / 2);
        hus hus2 = new hus(this.amlx, null, sFPoint, new SFSize(350, 600), this.amlx.anoz, new ked(this.amlx.annr.aneb, this.amlx.annr.anec), new hvc(new nmc("Crafting Queue")), new kec(this.avwl), new hvd(true), new hva(this.cxe(256)));
        this.apyt = new kof(this.amlx, null, SFPoint.ZERO, new SFSize(350, 600), hus2);
        hus2.aaz(this.apyt);
        return hus2;
    }

    public void aaa(kok kok2) {
        if (this.apyt != null) {
            this.apyt.aag(kok2);
        }
    }

    public boolean myf() {
        return this.apyt.myf();
    }

    static /* synthetic */ SFGuiDarkfall aaa(jtq jtq2) {
        return jtq2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aab(jtq jtq2) {
        return jtq2.amlx;
    }
}


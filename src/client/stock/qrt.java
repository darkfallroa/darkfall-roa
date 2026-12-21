// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qrt
extends hpd {
    private final ndk chim = new qru(this);
    protected final SFGuiDarkfall chin;

    public qrt(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "PARTYWINDOW", 284, lll.chiu);
        this.chin = sFGuiDarkfall;
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.chin.anpi;
        SFSize sFSize = new SFSize(420, 620);
        SFPoint sFPoint = this.chin.aae(new SFPoint((SFDarkfallConfig.bpja - sFSize.W) / 2, (SFDarkfallConfig.bpjb - sFSize.H) / 2), sFSize);
        hus hus2 = new hus(this.chin, null, sFPoint, sFSize, hvf2, new hvd(true), new ked(new SFSize(420, 620), new SFSize(900, 1400)), new kec(this.chim), new hvc(nfb.chiv), new hva(this.cxe(256)));
        SFSize sFSize2 = hus2.pcy();
        qql qql2 = new qql(this.chin, null, SFPoint.ZERO, sFSize2);
        hus2.aaz(qql2);
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        ActionObservers$EVENT.PARTY.triggerEvent();
    }
}


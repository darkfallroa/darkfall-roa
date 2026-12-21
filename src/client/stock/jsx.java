// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jsx
extends hpd {
    private SFGuiDarkfall anzq;
    private final ndk avuy = new jsy(this);

    public jsx(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "CLAN_MANAGEMENT", 348, null);
        this.anzq = sFGuiDarkfall;
    }

    @Override
    protected hus mfr() {
        SFSize sFSize = new SFSize(920, 640);
        sFSize = sFSize.aau(this.anzq.anoz.aorp.axdw.axud.piq());
        SFPoint sFPoint = this.amlx.aae(this.anzq.annr.angc, sFSize);
        hus hus2 = new hus(this.anzq, null, sFPoint, sFSize, this.anzq.anpi, new hvc(new nmc("Clan")), new kec(this.avuy), new hvd(true), new hva(this.cxe(256)));
        kjr kjr2 = new kjr(this.anzq, "Clan Window", sFSize);
        hus2.aaz(kjr2);
        ActionObservers$EVENT.CLANS.triggerEvent();
        return hus2;
    }
}


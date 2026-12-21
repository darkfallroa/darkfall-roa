// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector2;

class irq
implements ndk {
    final /* synthetic */ SFVector2 ctvr;
    final /* synthetic */ irm cdtd;

    irq(irm irm2, SFVector2 sFVector2) {
        this.cdtd = irm2;
        this.ctvr = sFVector2;
    }

    @Override
    public void observeEvent() {
        this.cdtd.njo().mfz().aad("waypointat " + this.ctvr.x + " " + this.ctvr.y, null, "");
    }
}


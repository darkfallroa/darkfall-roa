// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector2;

class qcq
implements ndk {
    final /* synthetic */ SFVector2 ctvs;
    final /* synthetic */ irm cjjz;

    qcq(irm irm2, SFVector2 sFVector2) {
        this.cjjz = irm2;
        this.ctvs = sFVector2;
    }

    @Override
    public void observeEvent() {
        this.cjjz.njo().mfz().aad("commanderwaypointat " + this.ctvs.x + " " + this.ctvs.y, null, "");
    }
}


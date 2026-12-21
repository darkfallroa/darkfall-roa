// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class irp
implements ndk {
    final /* synthetic */ String ctvq;
    final /* synthetic */ irm arsk;

    irp(irm irm2, String string) {
        this.arsk = irm2;
        this.ctvq = string;
    }

    @Override
    public void observeEvent() {
        this.arsk.njo().mfz().aad("gm_quick_teleport_to_position " + this.ctvq, null, "");
    }
}


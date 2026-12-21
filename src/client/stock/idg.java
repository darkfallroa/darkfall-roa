// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class idg
implements ndk {
    final /* synthetic */ ide apsd;

    idg(ide ide2) {
        this.apsd = ide2;
    }

    @Override
    public final void observeEvent() {
        jzy jzy2 = this.apsd.aprs.puo().otx();
        if (jzy2 == null) {
            return;
        }
        idk idk2 = (idk)jzy2;
        this.apsd.mxh().aogm.aaa(idk2.apsi);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qih
implements ndk {
    final /* synthetic */ kkp cmcm;

    qih(kkp kkp2) {
        this.cmcm = kkp2;
    }

    @Override
    public void observeEvent() {
        if (this.cmcm.ayxd.getText() == null || this.cmcm.ayxd.getText().isEmpty()) {
            return;
        }
        this.cmcm.ayxd.setText("");
    }
}


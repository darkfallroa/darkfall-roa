// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class krp
implements ndk {
    final /* synthetic */ krm azvh;

    krp(krm krm2) {
        this.azvh = krm2;
    }

    @Override
    public void observeEvent() {
        String string = this.azvh.azun.getText();
        if (string == null || string.isEmpty()) {
            return;
        }
        this.azvh.azun.setText("");
    }
}


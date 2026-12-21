// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kro
implements ndk {
    final /* synthetic */ krm azvg;

    kro(krm krm2) {
        this.azvg = krm2;
    }

    @Override
    public void observeEvent() {
        String string;
        String string2 = this.azvg.azun.getText();
        String string3 = string = string2 == null ? "" : string2.trim().toLowerCase();
        if (!string.equals(this.azvg.azuq)) {
            this.azvg.azuq = string;
            this.azvg.pmd();
        }
    }
}


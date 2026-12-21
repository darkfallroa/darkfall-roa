// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ksw
implements ndk {
    final /* synthetic */ String baan;
    final /* synthetic */ int baao;
    final /* synthetic */ int baap;
    final /* synthetic */ krv baaq;

    ksw(krv krv2, String string, int n, int n2) {
        this.baaq = krv2;
        this.baan = string;
        this.baao = n;
        this.baap = n2;
    }

    @Override
    public void observeEvent() {
        this.baaq.aac("rename", this.baan, this.baao, this.baap);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ksc
implements ndk {
    final /* synthetic */ int azyw;
    final /* synthetic */ boolean cerk;
    final /* synthetic */ krv azyx;

    ksc(krv krv2, int n, boolean bl) {
        this.azyx = krv2;
        this.azyw = n;
        this.cerk = bl;
    }

    @Override
    public void observeEvent() {
        if (this.azyx.azuh != null) {
            this.azyx.azuh.abf(this.azyw, !this.cerk);
        }
    }
}


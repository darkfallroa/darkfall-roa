// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class skr {
    private final lfp cwog;
    final int cwoh;
    private boolean afns;
    private final ndk cwoi = new sks(this);
    final /* synthetic */ skp cwoj;

    skr(skp skp2, lfp lfp2, int n) {
        this.cwoj = skp2;
        this.cwog = lfp2;
        this.cwoh = n;
    }

    void bdb(boolean bl) {
        if (this.afns == bl) {
            return;
        }
        this.afns = bl;
        this.cwog.pti().aaa(bl, this.cwoi);
    }
}


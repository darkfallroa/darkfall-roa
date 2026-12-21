// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class ifh
implements ndk {
    public final hsa apyy;
    static final /* synthetic */ boolean apyz;
    final /* synthetic */ ife apza;

    public ifh(ife ife2, hsa hsa2) {
        this.apza = ife2;
        if (!apyz && hsa2 == null) {
            throw new AssertionError();
        }
        this.apyy = hsa2;
    }

    @Override
    public final void observeEvent() {
        this.apza.amkp.anum.aaa(this.apyy);
    }

    static {
        apyz = !ife.class.desiredAssertionStatus();
    }
}


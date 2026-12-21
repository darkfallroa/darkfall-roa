// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class iar
implements ndn {
    private final ndk apjr;
    static final /* synthetic */ boolean apjs;

    public iar(ndk ndk2) {
        if (!apjs && ndk2 == null) {
            throw new AssertionError();
        }
        this.apjr = ndk2;
    }

    @Override
    public final boolean lwu() {
        this.apjr.observeEvent();
        return true;
    }

    static {
        apjs = !iaq.class.desiredAssertionStatus();
    }
}


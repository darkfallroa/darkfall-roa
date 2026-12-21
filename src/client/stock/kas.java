// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kas {
    final kuo axfk;
    private boolean axfl;
    static final /* synthetic */ boolean axfm;
    final /* synthetic */ kar axfn;

    public kas(kar kar2, kuo kuo2) {
        this.axfn = kar2;
        this.axfk = kuo2;
        kar2.axfh.aaa(true, this.axfk);
        this.axfl = true;
    }

    public void abg() {
        if (!axfm && !this.axfl) {
            throw new AssertionError();
        }
        this.axfn.axfh.aaa(false, this.axfk);
        this.axfl = false;
    }

    static {
        axfm = !kar.class.desiredAssertionStatus();
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class di {
    public static final aej aP = xr.Xf;
    private final kki fq;
    private final eys fr = new eys();
    private final aps fs = new afi(this);
    private boolean Initialized;
    private lni[] ft = new lni[0];

    public di(kki kki2) {
        this.fq = kki2;
        this.d(true);
        this.Initialized = true;
    }

    public void dispose() {
        assert (this.Initialized);
        this.d(false);
        assert (this.fr.isEmpty());
        this.Initialized = false;
    }

    public final gve bU() {
        return this.fr;
    }

    public final void a(sk sk2) {
        this.fq.kyU.l(cee.a(this.fq.kyT, sk2));
    }

    public final lni[] bV() {
        return this.ft;
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, ech.class, this.fs);
    }

    static /* synthetic */ boolean a(di di2) {
        return di2.Initialized;
    }

    static /* synthetic */ lni[] a(di di2, lni[] lniArray) {
        di2.ft = lniArray;
        return lniArray;
    }

    static /* synthetic */ eys b(di di2) {
        return di2.fr;
    }
}


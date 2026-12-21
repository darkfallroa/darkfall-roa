// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jmq {
    public static final nhw auwy = hhq.akxy;
    private final njj auwz;
    final nfo auxa = new nfo();
    private final ndf auxb = new jmr(this);
    boolean Initialized;
    bpx[] auxc = new bpx[0];

    public jmq(njj njj2) {
        this.auwz = njj2;
        this.bal(true);
        this.Initialized = true;
    }

    public void dispose() {
        assert (this.Initialized);
        this.bal(false);
        assert (this.auxa.saz());
        this.Initialized = false;
    }

    public final ndi oge() {
        return this.auxa;
    }

    public final void aaa(bpz bpz2) {
        this.auwz.btqb.aah(ffe.aaa(this.auwz.btqa, bpz2));
    }

    public final bpx[] ogf() {
        return this.auxc;
    }

    private void bal(boolean bl) {
        this.auwz.btpz.aab(bl, fez.class, this.auxb);
    }
}


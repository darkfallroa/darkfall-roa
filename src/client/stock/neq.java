// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class neq
implements nde {
    private final nfo bopz = new nfo();
    private final nfo[] boqa = new nfo[]{new nfo(), new nfo()};
    private double icy;
    private double boqb;
    private int boqc;
    private int boqd;

    public final void aaf(double d, double d2, int n) {
        this.icy = d;
        this.boqb = d2;
        this.boqc = n;
        this.bopz.say();
        nfo nfo2 = this.boqa[this.boqd];
        this.boqd = this.boqd + 1 & 1;
        nfo2.bpe(true);
    }

    @Override
    public double ryj() {
        return this.icy;
    }

    @Override
    public double ryk() {
        return this.boqb;
    }

    @Override
    public int ryl() {
        return this.boqc;
    }

    @Override
    public ndi rym() {
        return this.bopz;
    }

    @Override
    public void aag(ndk ndk2) {
        nfo nfo2 = this.boqa[this.boqd];
        if (nfo2.aaa(ndk2)) {
            return;
        }
        nfo2.aaa(true, ndk2);
    }
}


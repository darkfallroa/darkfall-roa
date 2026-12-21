// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nko {
    final nkm btyq;
    private final nfo btyr = new nfo();
    private final nfo btys = new nfo();
    private final ndk btyt = new nkp(this);
    double Duration;

    public nko(nde nde2) {
        this.btyq = new nkm(nde2);
    }

    public final boolean skp() {
        return this.btyq.ski();
    }

    public final void aiu(double d) {
        this.Duration = d;
        if (!this.btyq.ski()) {
            this.bpo(true);
            this.btyq.skj();
        }
        assert (this.btyq.ski());
    }

    public final void skq() {
        if (this.btyq.ski()) {
            this.bpo(false);
            this.btyq.skk();
            assert (!this.btyq.ski());
        }
    }

    public final ndi skr() {
        return this.btyr;
    }

    public final ndi sks() {
        return this.btys;
    }

    public final double skt() {
        return this.Duration;
    }

    public final double sku() {
        return this.btyq.skm();
    }

    public final double skv() {
        double d = this.btyq.skn();
        if (d > this.Duration) {
            d = this.Duration;
        }
        return d;
    }

    protected void pxl() {
        assert (this.skp());
        this.btyr.say();
    }

    protected void skw() {
        assert (!this.skp());
        this.btys.say();
    }

    private void bpo(boolean bl) {
        this.btyq.skh().aaa(bl, this.btyt);
    }
}


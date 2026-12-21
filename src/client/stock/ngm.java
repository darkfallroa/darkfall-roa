// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ngm {
    protected static nhy Out = nhy.btjl;
    final nko btft;
    final nfo btfu = new nfo();
    final nfo btfv = new nfo();
    double btfw;
    double btfx;
    double btfy;
    private final ndk btfz = new ngn(this);
    private final ndk btga = new ngo(this);

    public ngm(nde nde2) {
        this.btft = new nko(nde2);
    }

    public ndi sfo() {
        return this.btfu;
    }

    public ndi nnv() {
        return this.btfv;
    }

    public final boolean sfp() {
        return this.btft.skp();
    }

    public final void aag(double d, double d2, double d3) {
        assert (d3 >= 0.0);
        this.btfw = d;
        this.btfx = d2;
        if (this.btft.skp()) {
            if (!nfi.aak(this.btft.skt(), d3)) {
                this.btft.skq();
                this.btft.aiu(d3);
            }
        } else {
            this.bal(true);
            this.btft.aiu(d3);
        }
        assert (this.btft.skp());
    }

    public final double sfq() {
        return this.btfx;
    }

    public final void sfr() {
        assert (this.btft.skp());
        this.btfy = this.btfx;
        this.btfu.say();
        if (this.btft.skp()) {
            this.sfs();
            assert (!this.btft.skp());
        }
        this.btfv.say();
        assert (!this.btft.skp());
    }

    public final void sfs() {
        assert (this.btft.skp());
        this.btft.skq();
        this.bal(false);
        assert (!this.btft.skp());
    }

    public final double sft() {
        assert (this.btft.skp());
        return this.btfy;
    }

    void bal(boolean bl) {
        this.btft.skr().aaa(bl, this.btfz);
        this.btft.sks().aaa(bl, this.btga);
    }
}


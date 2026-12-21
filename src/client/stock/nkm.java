// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nkm {
    private static final nhy btyj = nhy.btjl;
    final nde btyk;
    private final nfo btyl = new nfo();
    boolean ypm;
    double TimeStarted;
    private final ndk btym = new nkn(this);

    public nkm(nde nde2) {
        assert (nde2 != null);
        this.btyk = nde2;
    }

    public final ndi skh() {
        return this.btyl;
    }

    public final boolean ski() {
        return this.ypm;
    }

    public final void bpn(boolean bl) {
        assert (bl != this.ypm);
        this.ypm = bl;
        this.sko();
    }

    public final void skj() {
        this.bpn(true);
    }

    public final void skk() {
        this.bpn(false);
    }

    public final void skl() {
        this.TimeStarted = this.btyk.ryj();
    }

    public final double skm() {
        return this.TimeStarted;
    }

    public final double skn() {
        double d = this.btyk.ryj() - this.TimeStarted;
        assert (d >= 0.0);
        return d;
    }

    protected void sko() {
        this.btyk.rym().aaa(this.ypm, this.btym);
        if (this.ypm) {
            this.skl();
        }
    }

    protected void pxl() {
        assert (this.ypm);
        this.btyl.say();
    }

    static {
        nfe.ahn(btyj);
    }
}


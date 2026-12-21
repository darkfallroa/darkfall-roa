// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqw
extends nqs {
    private final nps bvid;
    private final int bvie;

    public nqw(nqx nqx2, nps nps2, int n) {
        super(nqx2);
        this.bvid = nps2;
        this.bvie = n;
    }

    public nqw(nqw nqw2) {
        this(nqw2.stg(), nqw2.bvid, nqw2.bvie);
    }

    public nqx stg() {
        return (nqx)this.sqv();
    }

    @Override
    protected final float stc() {
        return this.bvid.ead(this.bvie);
    }

    @Override
    protected final void ays(float f) {
        this.bvid.abi(this.bvie, f);
    }
}


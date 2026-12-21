// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class npy
extends npu {
    public final nps bvgh;
    public final int bvgi;

    public npy(npz npz2, nps nps2, int n) {
        super(npz2);
        this.bvgh = nps2;
        this.bvgi = n;
    }

    public npy(npy npy2) {
        this(npy2.ssj(), npy2.bvgh, npy2.bvgi);
    }

    public final npz ssj() {
        return (npz)this.sqv();
    }

    @Override
    protected final boolean ssg() {
        return this.bvgh.eab(this.bvgi);
    }

    @Override
    protected final void bqf(boolean bl) {
        this.bvgh.acb(this.bvgi, bl);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nqm
extends nqk {
    private ndw bvhk;

    public nqm(nqn nqn2) {
        this(nqn2, ((ndw[])nqn2.bvhi.getEnumConstants())[0]);
    }

    public nqm(nqn nqn2, ndw ndw2) {
        super(nqn2);
        this.bvhk = ndw2;
    }

    public nqm(nqm nqm2) {
        this(nqm2.ssw(), nqm2.bvhk);
    }

    public final nqn ssw() {
        return (nqn)this.sqv();
    }

    @Override
    protected final ndw ssu() {
        return this.bvhk;
    }

    @Override
    protected final void aab(ndw ndw2) {
        this.bvhk = ndw2;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nrd
extends nrb {
    public static final nrd bvit = new nrd();

    private nrd() {
        super(nrb.bvin);
    }

    public nrd(int n, int n2) {
        this(n, n2, 1);
    }

    public nrd(int n, int n2, int n3) {
        super(bvit, n, n2, n3);
    }

    public final nrc stq() {
        return new nrc(this);
    }

    @Override
    protected nra sto() {
        return this.stq();
    }

    @Override
    protected nov sqt() {
        return nrb.bvin;
    }
}


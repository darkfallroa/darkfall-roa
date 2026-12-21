// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class jti
extends hog {
    public final aoc hId;
    private boolean jQl = false;
    private ify glr = null;

    protected jti() {
        this.hId = this.LO.hId;
    }

    public final boolean bUr() {
        return this.jQl;
    }

    public final ify bUs() {
        return this.glr;
    }

    void f(ify ify2) {
        assert (this.glr == null);
        this.glr = ify2;
        this.jQl = true;
        this.start();
    }

    void g(ify ify2) {
        assert (this.glr == ify2);
        this.stop();
        this.glr = null;
        this.jQl = false;
    }

    protected abstract void start();

    protected abstract void stop();

    public abstract boolean aaa();

    public abstract boolean aab();
}


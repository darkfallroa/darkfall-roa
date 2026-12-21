// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class bwk
extends iya {
    public bwk(ibc ibc2) {
        super(ibc2);
    }

    public final long getValue() {
        return this.HN();
    }

    public final boolean i(long l2) {
        assert (this.Ya().v(l2));
        if (!this.j(l2)) {
            return false;
        }
        this.bLH();
        return true;
    }

    public final ibc Ya() {
        return (ibc)this.bLE();
    }

    public final boolean a(bwk bwk2) {
        if (!this.c(bwk2)) {
            return false;
        }
        this.bLH();
        return true;
    }

    public final boolean b(bwk bwk2) {
        assert (bwk2.h(this));
        return this.getValue() == bwk2.getValue();
    }

    @Override
    protected boolean a(iya iya2) {
        return this.c((bwk)iya2);
    }

    @Override
    protected boolean b(iya iya2) {
        if (iya2 instanceof bwk) {
            return this.b((bwk)iya2);
        }
        return false;
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        long l2 = sFPersistence.persist("Value", this.getValue());
        l2 = this.Ya().u(l2);
        return this.j(l2);
    }

    @Override
    protected String av() {
        return Long.toString(this.getValue());
    }

    protected abstract long HN();

    protected abstract void f(long var1);

    private boolean c(bwk bwk2) {
        long l2 = bwk2.getValue();
        l2 = this.Ya().u(l2);
        return this.j(l2);
    }

    private boolean j(long l2) {
        assert (l2 >= this.Ya().iIx);
        assert (l2 <= this.Ya().iIy);
        if (l2 == this.getValue()) {
            return false;
        }
        this.f(l2);
        return true;
    }
}


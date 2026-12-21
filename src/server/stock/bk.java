// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class bk
extends iya {
    public bk(blb blb2) {
        super(blb2);
    }

    public final int getValue() {
        return this.aw();
    }

    public final boolean l(int n2) {
        assert (this.as().isValidValue(n2));
        if (!this.o(n2)) {
            return false;
        }
        this.bLH();
        return true;
    }

    public final blb as() {
        return (blb)this.bLE();
    }

    public final boolean a(bk bk2) {
        if (!this.c(bk2)) {
            return false;
        }
        this.bLH();
        return true;
    }

    public final boolean b(bk bk2) {
        assert (bk2.h(this));
        return this.getValue() == bk2.getValue();
    }

    public final boolean m(int n2) {
        int n3 = this.getValue() + n2;
        n3 = this.as().in(n3);
        if (!this.o(n3)) {
            return false;
        }
        this.bLH();
        return true;
    }

    public final boolean at() {
        return this.getValue() >= this.as().cCD;
    }

    public final boolean au() {
        return this.getValue() <= this.as().cCC;
    }

    @Override
    protected boolean a(iya iya2) {
        return this.c((bk)iya2);
    }

    @Override
    protected boolean b(iya iya2) {
        if (iya2 instanceof bk) {
            return this.b((bk)iya2);
        }
        return false;
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        int n2 = sFPersistence.persist("Value", this.getValue());
        n2 = this.as().in(n2);
        return this.o(n2);
    }

    @Override
    protected String av() {
        return Integer.toString(this.getValue());
    }

    protected abstract int aw();

    protected abstract void n(int var1);

    private boolean c(bk bk2) {
        int n2 = bk2.getValue();
        n2 = this.as().in(n2);
        return this.o(n2);
    }

    private boolean o(int n2) {
        assert (n2 >= this.as().cCC);
        assert (n2 <= this.as().cCD);
        if (n2 == this.getValue()) {
            return false;
        }
        this.n(n2);
        return true;
    }
}


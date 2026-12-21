// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class jt
extends iya {
    public jt(gyb gyb2) {
        super(gyb2);
    }

    public final Enum gL() {
        return this.gN();
    }

    public final boolean a(Enum enum_) {
        boolean bl2 = this.c(enum_);
        if (bl2) {
            this.bLH();
        }
        return bl2;
    }

    public final gyb gM() {
        return (gyb)this.bLE();
    }

    public final boolean a(jt jt2) {
        if (!this.c(jt2)) {
            return false;
        }
        this.bLH();
        return true;
    }

    public final boolean b(jt jt2) {
        if (jt2.h(this)) {
            return this.gL() == jt2.gL();
        }
        return false;
    }

    @Override
    protected boolean a(iya iya2) {
        return this.c((jt)iya2);
    }

    @Override
    protected boolean b(iya iya2) {
        if (iya2 instanceof jt) {
            return this.b((jt)iya2);
        }
        return false;
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        Enum enum_ = sFPersistence.persist("Value", this.gL());
        return this.c(enum_);
    }

    @Override
    protected String av() {
        Enum enum_ = this.gL();
        if (enum_ == null) {
            return "null";
        }
        return enum_.toString();
    }

    protected abstract Enum gN();

    protected abstract void b(Enum var1);

    private boolean c(jt jt2) {
        assert (this.bLE().b(jt2.bLE()));
        return this.c(jt2.gL());
    }

    protected final boolean c(Enum enum_) {
        assert (this.gM().hNl.isInstance(enum_));
        if (enum_ == this.gL()) {
            return false;
        }
        this.b(enum_);
        return true;
    }
}


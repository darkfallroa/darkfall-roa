// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class bnf
extends iya {
    public bnf(lhs lhs2) {
        super(lhs2);
    }

    public final double getValue() {
        return this.dW();
    }

    public final boolean N(double d2) {
        assert (this.SX().cb(d2));
        if (!this.O(d2)) {
            return false;
        }
        this.bLH();
        return true;
    }

    public final lhs SX() {
        return (lhs)this.bLE();
    }

    public final boolean a(bnf bnf2) {
        if (bnf2.h(this)) {
            return hkv.d(this.getValue(), bnf2.getValue());
        }
        return false;
    }

    @Override
    protected boolean a(iya iya2) {
        return this.b((bnf)iya2);
    }

    @Override
    protected boolean b(iya iya2) {
        if (iya2 instanceof bnf) {
            return this.a((bnf)iya2);
        }
        return false;
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        double d2 = sFPersistence.persist("Value", this.dW());
        d2 = this.SX().cc(d2);
        return this.O(d2);
    }

    @Override
    protected String av() {
        return Double.toString(this.getValue());
    }

    protected abstract double dW();

    protected abstract void h(double var1);

    private boolean b(bnf bnf2) {
        double d2 = bnf2.getValue();
        d2 = this.SX().cc(d2);
        return this.O(d2);
    }

    private boolean O(double d2) {
        assert (d2 >= this.SX().dzY);
        assert (d2 <= this.SX().dzZ);
        if (hkv.d(d2, this.dW())) {
            return false;
        }
        this.h(d2);
        return true;
    }
}


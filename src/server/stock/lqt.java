// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class lqt
extends iya {
    public lqt(hpy hpy2) {
        super(hpy2);
    }

    public final boolean getValue() {
        return this.ajN();
    }

    public final boolean pi(boolean bl2) {
        if (!this.pj(bl2)) {
            return false;
        }
        this.bLH();
        return true;
    }

    public final void cpt() {
        this.pi(!this.getValue());
    }

    public final boolean a(lqt lqt2) {
        return this.getValue() == lqt2.getValue();
    }

    @Override
    protected boolean a(iya iya2) {
        return this.b((lqt)iya2);
    }

    @Override
    protected boolean b(iya iya2) {
        if (iya2 instanceof lqt) {
            return this.a((lqt)iya2);
        }
        return false;
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        return this.pj(sFPersistence.persist("Value", this.getValue()));
    }

    @Override
    protected String av() {
        return Boolean.toString(this.getValue());
    }

    protected abstract boolean ajN();

    protected abstract void eT(boolean var1);

    protected boolean b(lqt lqt2) {
        return this.pj(lqt2.getValue());
    }

    protected boolean pj(boolean bl2) {
        if (bl2 == this.getValue()) {
            return false;
        }
        this.eT(bl2);
        return true;
    }
}


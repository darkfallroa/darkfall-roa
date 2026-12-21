// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class iqv
extends iya {
    public iqv(itl itl2) {
        super(itl2);
    }

    public final float getValue() {
        return this.apL();
    }

    public final boolean ih(float f2) {
        assert (this.bIm().io(f2));
        if (!this.ii(f2)) {
            return false;
        }
        this.bLH();
        return true;
    }

    public final itl bIm() {
        return (itl)this.bLE();
    }

    public final boolean a(iqv iqv2) {
        if (!this.c(iqv2)) {
            return false;
        }
        this.bLH();
        return true;
    }

    public final boolean b(iqv iqv2) {
        assert (iqv2.h(this));
        return this.getValue() == iqv2.getValue();
    }

    @Override
    protected boolean a(iya iya2) {
        return this.c((iqv)iya2);
    }

    @Override
    protected boolean b(iya iya2) {
        if (iya2 instanceof iqv) {
            return this.b((iqv)iya2);
        }
        return false;
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        float f2 = sFPersistence.persist("Value", this.getValue());
        f2 = this.bIm().ip(f2);
        return this.ii(f2);
    }

    @Override
    protected String av() {
        return Float.toString(this.getValue());
    }

    protected abstract float apL();

    protected abstract void eP(float var1);

    private boolean c(iqv iqv2) {
        float f2 = iqv2.getValue();
        f2 = this.bIm().ip(f2);
        return this.ii(f2);
    }

    private boolean ii(float f2) {
        assert (f2 >= this.bIm().jfY);
        assert (f2 <= this.bIm().jfZ);
        if (koz.E(f2, this.getValue())) {
            return false;
        }
        this.eP(f2);
        return true;
    }
}


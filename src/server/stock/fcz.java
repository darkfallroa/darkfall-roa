// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class fcz
extends iya {
    public fcz(dcd dcd2) {
        super(dcd2);
    }

    public final String getValue() {
        return this.any();
    }

    public final boolean iN(String string) {
        if (!this.set_value(string)) {
            return false;
        }
        this.bLH();
        return true;
    }

    public final boolean a(fcz fcz2) {
        return eoq.f(this.getValue(), fcz2.getValue());
    }

    @Override
    protected boolean a(iya iya2) {
        return this.b((fcz)iya2);
    }

    @Override
    protected boolean b(iya iya2) {
        if (iya2 instanceof fcz) {
            return this.a((fcz)iya2);
        }
        return false;
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        return this.set_value(sFPersistence.persist("Value", this.getValue()));
    }

    @Override
    protected String av() {
        return this.getValue();
    }

    protected abstract String any();

    protected abstract void gn(String var1);

    protected boolean b(fcz fcz2) {
        return this.set_value(fcz2.getValue());
    }

    protected boolean set_value(String string) {
        if (string == this.getValue()) {
            return false;
        }
        this.gn(string);
        return true;
    }
}


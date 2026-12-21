// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class exf
extends dsy {
    protected boolean dYy = false;

    public exf() {
        super(0);
    }

    public boolean getBooleanValue() {
        return this.dYy;
    }

    public void hL(boolean bl2) {
        if (this.dYy == bl2) {
            return;
        }
        boolean bl3 = this.dYy;
        this.dYy = bl2;
        if (this.eDg != null) {
            this.eDg.b(this, bl3);
        }
    }

    @Override
    public final Object getValue() {
        return this.dYy;
    }

    @Override
    public final void setValue(Object object) {
        if (object == null) {
            dkh.c(5, "SFBooleanAttribute", "setValue() Value is null.");
        } else if (object instanceof Boolean) {
            this.hL((Boolean)object);
        } else {
            dkh.c(5, "SFBooleanAttribute", "setValue() Value is not a Boolean, it is: " + object.getClass().getName());
        }
    }

    @Override
    public dsy FE() {
        exf exf2 = new exf();
        this.b(exf2);
        return exf2;
    }

    @Override
    public dsy FF() {
        return this.FE();
    }

    public final void aKf() {
        this.hL(!this.dYy);
    }

    public String toString() {
        return Boolean.toString(this.getBooleanValue());
    }

    @Override
    protected void b(dsy dsy2) {
        super.b(dsy2);
        exf exf2 = (exf)dsy2;
        exf2.hL(this.dYy);
    }

    @Override
    public final String FG() {
        return "" + this.getBooleanValue();
    }

    @Override
    public final boolean cQ(String string) {
        this.hL(Boolean.parseBoolean(string));
        return true;
    }
}


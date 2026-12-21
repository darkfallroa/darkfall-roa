// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eme
extends dsy {
    private String Value = "";

    public eme() {
        super(7);
    }

    public String getStringValue() {
        return this.Value;
    }

    public void ib(String string) {
        if (eoq.f(this.Value, string)) {
            return;
        }
        this.Value = string;
        if (this.eDg != null) {
            this.eDg.e(this);
        }
    }

    @Override
    public dsy FE() {
        eme eme2 = new eme();
        this.b(eme2);
        return eme2;
    }

    @Override
    public dsy FF() {
        return this.FE();
    }

    @Override
    public Object getValue() {
        return this.Value;
    }

    @Override
    public void setValue(Object object) {
        if (object == null) {
            this.ib(null);
        } else if (object instanceof String) {
            this.ib((String)object);
        } else {
            dkh.c(5, "SFStringAttribute", "setValue() Value is not a String, it is: " + object.getClass().getName());
        }
    }

    public String toString() {
        if (this.Value == null) {
            return "null";
        }
        return this.Value;
    }

    @Override
    protected void b(dsy dsy2) {
        super.b(dsy2);
        eme eme2 = (eme)dsy2;
        eme2.ib(this.Value);
    }

    @Override
    public final String FG() {
        return this.getStringValue();
    }

    @Override
    public final boolean cQ(String string) {
        this.ib(string);
        return true;
    }
}


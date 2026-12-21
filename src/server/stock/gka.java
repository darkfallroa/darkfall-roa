// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gka
extends dsy {
    private dph cxx = null;

    public gka() {
        super(5);
    }

    @Override
    public Object getValue() {
        return this.cxx;
    }

    @Override
    public void setValue(Object object) {
        if (object instanceof dph) {
            this.cxx = (dph)object;
        } else {
            dkh.c(5, "SFPositionalInfoAttribute", "setValue() Value is not a SFPositionalInfo, it is: " + object.getClass().getName());
        }
    }

    @Override
    public dsy FE() {
        gka gka2 = new gka();
        this.b(gka2);
        return gka2;
    }

    @Override
    public dsy FF() {
        return this.FE();
    }

    public String toString() {
        if (this.cxx != null) {
            return this.cxx.toString();
        }
        return "SFPositionalInfoAttribute: Value=null";
    }

    @Override
    protected void b(dsy dsy2) {
        super.b(dsy2);
        if (this.cxx != null) {
            gka gka2 = (gka)dsy2;
            gka2.setValue(this.cxx.asf());
        }
    }

    @Override
    public final String FG() {
        assert (false);
        return null;
    }

    @Override
    public final boolean cQ(String string) {
        assert (false);
        return false;
    }
}


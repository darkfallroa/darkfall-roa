// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jeh
extends dsy {
    private SFGUID jxj = null;

    public jeh() {
        super(4);
    }

    public SFGUID bOW() {
        return this.jxj;
    }

    public void kF(SFGUID sFGUID) {
        if (eoq.f(this.jxj, sFGUID)) {
            return;
        }
        this.jxj = sFGUID;
        if (this.eDg != null) {
            this.eDg.e(this);
        }
    }

    @Override
    public dsy FE() {
        jeh jeh2 = new jeh();
        this.b(jeh2);
        return jeh2;
    }

    @Override
    public dsy FF() {
        return this.FE();
    }

    @Override
    public Object getValue() {
        return this.jxj;
    }

    @Override
    public void setValue(Object object) {
        if (object == null) {
            this.kF(null);
        } else if (object instanceof SFGUID) {
            this.kF((SFGUID)object);
        } else {
            dkh.c(5, "SFGUIDAttribute", "setValue() Value is not an SFGUID, it is: " + object.getClass().getName());
        }
    }

    public String toString() {
        if (this.jxj == null) {
            return "null";
        }
        return this.jxj.toString();
    }

    @Override
    protected void b(dsy dsy2) {
        super.b(dsy2);
        jeh jeh2 = (jeh)dsy2;
        jeh2.kF(this.jxj);
    }

    @Override
    public final String FG() {
        if (this.jxj == null) {
            return "null";
        }
        return this.jxj.toString();
    }

    @Override
    public final boolean cQ(String string) {
        if (string.equalsIgnoreCase("null")) {
            this.setValue(null);
        } else {
            SFGUID sFGUID = SFGUID.fromString(string);
            if (sFGUID == null) {
                dkh.c(5, "SFGUIDAttribute", "setDataAsString(): Data '" + string + "' isn't a valid GUID");
                return false;
            }
            this.setValue(sFGUID);
        }
        return true;
    }
}


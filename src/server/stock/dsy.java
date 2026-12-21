// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class dsy {
    private int eDf;
    protected int Type = -1;
    protected dxl eDg = null;

    public dsy(int n2) {
        this.eDf = n2;
    }

    private dsy() {
    }

    public final int getDataType() {
        return this.eDf;
    }

    public final int getType() {
        return this.Type;
    }

    public final void setType(int n2) {
        if (n2 < 0) {
            dkh.c(5, "SFAttribute", "setType() AttributeType is invalid.");
            return;
        }
        this.Type = n2;
    }

    public final dxl aup() {
        return this.eDg;
    }

    public final void a(dxl dxl2) {
        this.eDg = dxl2;
    }

    public abstract String FG();

    public abstract boolean cQ(String var1);

    public int hashCode() {
        return this.getValue().hashCode();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        dsy dsy2 = (dsy)object;
        if (this.Type != dsy2.Type) {
            return false;
        }
        return eoq.f(this.getValue(), dsy2.getValue());
    }

    public final String getName() {
        return nc.bg(this.Type);
    }

    public final String auq() {
        return nc.bh(this.eDf);
    }

    public abstract dsy FE();

    public abstract dsy FF();

    public abstract Object getValue();

    public abstract void setValue(Object var1);

    public String NU() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Name='");
        stringBuilder.append(this.getName());
        stringBuilder.append("' DataType='");
        stringBuilder.append(this.auq());
        stringBuilder.append("' Value=");
        stringBuilder.append(this.toString());
        return stringBuilder.toString();
    }

    protected void b(dsy dsy2) {
        dsy2.setType(this.Type);
    }
}


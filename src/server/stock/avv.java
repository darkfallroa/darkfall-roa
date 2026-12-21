// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class avv
extends dsy {
    private SFVector3 blw = null;

    public avv() {
        super(6);
    }

    public SFVector3 FD() {
        return this.blw;
    }

    public void M(SFVector3 sFVector3) {
        if (eoq.f(this.blw, sFVector3)) {
            return;
        }
        this.blw = sFVector3;
        if (this.eDg != null) {
            this.eDg.e(this);
        }
    }

    @Override
    public dsy FE() {
        avv avv2 = new avv();
        this.b(avv2);
        return avv2;
    }

    @Override
    public dsy FF() {
        return this.FE();
    }

    @Override
    public Object getValue() {
        return this.blw;
    }

    @Override
    public void setValue(Object object) {
        if (object == null) {
            this.M(null);
        } else if (object instanceof SFVector3) {
            this.M((SFVector3)object);
        } else {
            dkh.c(5, "SFVector3Attribute", "setValue() Value is not an SFVector3, it is: " + object.getClass().getName());
        }
    }

    public String toString() {
        if (this.blw == null) {
            return "null";
        }
        return this.blw.toString();
    }

    @Override
    protected void b(dsy dsy2) {
        super.b(dsy2);
        avv avv2 = (avv)dsy2;
        avv2.M(this.blw);
    }

    @Override
    public final String FG() {
        if (this.blw == null) {
            return "null";
        }
        return this.blw.toString();
    }

    @Override
    public final boolean cQ(String string) {
        if (string.equalsIgnoreCase("null")) {
            this.M(null);
        } else {
            SFVector3 sFVector3 = SFVector3.fromString(string);
            if (sFVector3 == null) {
                dkh.c(5, "SFVector3Attribute", "setDataAsString(): Data '" + string + "' isn't a valid SFVector3");
                return false;
            }
            this.M(sFVector3);
        }
        return true;
    }
}


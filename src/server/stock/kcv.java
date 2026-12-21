// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;

class kcv {
    private final Map bnf = new HashMap();

    private kcv(dsy[] dsyArray) {
        if (dsyArray != null) {
            for (int i2 = 0; i2 < dsyArray.length; ++i2) {
                dsy dsy2 = dsyArray[i2];
                if (dsy2 == null) continue;
                this.bnf.put(new Integer(dsy2.getType()), dsy2);
            }
        }
    }

    public final String GB(int n2) {
        Integer n3 = new Integer(n2);
        dsy dsy2 = (dsy)this.bnf.get(n3);
        if (dsy2 == null) {
            return null;
        }
        if (!(dsy2 instanceof eme)) {
            return null;
        }
        return ((eme)dsy2).getStringValue();
    }

    public final hbe GC(int n2) {
        String string = this.GB(n2);
        if (string == null) {
            return null;
        }
        return new lns(string);
    }

    public final Float GD(int n2) {
        Integer n3 = new Integer(n2);
        dsy dsy2 = (dsy)this.bnf.get(n3);
        if (dsy2 == null) {
            return null;
        }
        if (!(dsy2 instanceof efr)) {
            return null;
        }
        return new Float(((efr)dsy2).OX());
    }

    public final Integer GE(int n2) {
        Integer n3 = new Integer(n2);
        dsy dsy2 = (dsy)this.bnf.get(n3);
        if (dsy2 == null) {
            return null;
        }
        if (!(dsy2 instanceof biu)) {
            return null;
        }
        return new Integer(((biu)dsy2).NS());
    }

    public final Boolean GF(int n2) {
        Integer n3 = new Integer(n2);
        dsy dsy2 = (dsy)this.bnf.get(n3);
        if (dsy2 == null) {
            return null;
        }
        if (!(dsy2 instanceof exf)) {
            return null;
        }
        return ((exf)dsy2).getBooleanValue();
    }

    /* synthetic */ kcv(dsy[] dsyArray, jcd jcd2) {
        this(dsyArray);
    }
}


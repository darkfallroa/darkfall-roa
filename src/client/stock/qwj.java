// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qwj
extends mbb {
    public static final String cjll = "ENTERING";
    public static final String cjlm = "INSIDE";
    public static final String cjln = "RETURNING";
    public static final String cjlo = "ORPHANED";
    public int dfe;
    public String cjak = "";
    public String cjlp = "";
    public String cjlq = "";
    public int cjby = -1;
    public float cjlr;
    public float cjls;
    public float cjlt;
    public int cjlu = -1;
    public String acio = "ENTERING";
    public long cjlv;
    public long cjlw;

    public boolean vti() {
        return cjll.equals(this.acio) || cjlm.equals(this.acio);
    }

    public boolean cff(String string) {
        return this.acio != null && this.acio.equals(string);
    }

    public String toString() {
        return "Lease[character=" + this.dfe + " state=" + this.acio + " satellite=" + this.cjak + " match=" + this.cjlq + " slot=" + this.cjby + " heartbeat=" + this.cjlv + "]";
    }
}


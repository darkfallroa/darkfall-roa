// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bqk {
    private String Name = null;
    private String cLr = null;
    private String cLs = null;
    private gor[] cLt = null;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String getPackageName() {
        return this.cLr;
    }

    public void setPackageName(String string) {
        this.cLr = string;
    }

    public String Vg() {
        return this.cLs;
    }

    public void el(String string) {
        this.cLs = string;
    }

    public gor[] Vh() {
        return this.cLt;
    }

    public void a(gor[] gorArray) {
        this.cLt = gorArray;
    }

    public String toString() {
        assert (this.cLt != null);
        return "SFClass: Name='" + this.Name + "' PackageName='" + this.cLr + "' FieldCount=" + this.cLt.length;
    }
}


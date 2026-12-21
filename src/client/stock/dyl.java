// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dyl {
    private String Name = null;
    private String aanx = null;
    private String aany = null;
    private dyp[] aanz = null;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String kej() {
        return this.aanx;
    }

    public void asu(String string) {
        this.aanx = string;
    }

    public String kek() {
        return this.aany;
    }

    public void asv(String string) {
        this.aany = string;
    }

    public dyp[] kel() {
        return this.aanz;
    }

    public void aaa(dyp[] dypArray) {
        this.aanz = dypArray;
    }

    public String toString() {
        assert (this.aanz != null);
        return "SFClass: Name='" + this.Name + "' PackageName='" + this.aanx + "' FieldCount=" + this.aanz.length;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class noo {
    private noh[] bvdz = null;
    private nop[] bvea = null;
    private int aixi = 0;
    private int bveb = 0;

    public String toString() {
        Object object = this.bvdz == null ? "Columns=null" : this.bvdz.length + " columns";
        object = this.bvea == null ? (String)object + " Rows=null" : (String)object + " " + this.bvea.length + " rows";
        object = (String)object + " ErrorCode=" + this.aixi;
        object = (String)object + " RowsAffected=" + this.bveb;
        return object;
    }

    public noh[] sqk() {
        return this.bvdz;
    }

    public void aaa(noh[] nohArray) {
        this.bvdz = nohArray;
    }

    public nop[] sql() {
        return this.bvea;
    }

    public void aai(nop[] nopArray) {
        this.bvea = nopArray;
    }

    public int lrj() {
        return this.aixi;
    }

    public void cvd(int n) {
        this.aixi = n;
    }

    public int sqm() {
        return this.bveb;
    }

    public void dzt(int n) {
        this.bveb = n;
    }
}


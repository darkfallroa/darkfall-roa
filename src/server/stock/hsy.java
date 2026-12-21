// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hsy {
    private lps[] iyQ = null;
    private hiu[] iyR = null;
    private int pq = 0;
    private int iyS = 0;

    public String toString() {
        String string = this.iyQ == null ? "Columns=null" : "" + this.iyQ.length + " columns";
        string = this.iyR == null ? string + " Rows=null" : string + " " + this.iyR.length + " rows";
        string = string + " ErrorCode=" + this.pq;
        string = string + " RowsAffected=" + this.iyS;
        return string;
    }

    public lps[] bxa() {
        return this.iyQ;
    }

    public void a(lps[] lpsArray) {
        this.iyQ = lpsArray;
    }

    public hiu[] bxb() {
        return this.iyR;
    }

    public void h(hiu[] hiuArray) {
        this.iyR = hiuArray;
    }

    public int getErrorCode() {
        return this.pq;
    }

    public void bM(int n2) {
        this.pq = n2;
    }

    public int bxc() {
        return this.iyS;
    }

    public void AR(int n2) {
        this.iyS = n2;
    }
}


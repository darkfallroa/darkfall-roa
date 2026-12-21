// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fph
extends fpi
implements ekp {
    private int nhn = -1;
    private SFGUID ahxg = null;
    private cvn ahxh = null;

    fph() {
        super(19202);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID lcp() {
        return this.ahxg;
    }

    public void bhn(SFGUID sFGUID) {
        this.ahxg = sFGUID;
    }

    public cvn lcq() {
        return this.ahxh;
    }

    public void aaa(cvn cvn2) {
        this.ahxh = cvn2;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fis
extends fit
implements ekp {
    private int nhn = -1;
    public SFGUID lzc = null;
    public csj ahmt = null;

    fis() {
        super(24066);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final SFGUID laq() {
        return this.lzc;
    }

    public final void bhh(SFGUID sFGUID) {
        this.lzc = sFGUID;
    }

    public final csj lar() {
        return this.ahmt;
    }

    public final void aaa(csj csj2) {
        this.ahmt = csj2;
    }
}


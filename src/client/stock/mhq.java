// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mhq
extends mhj {
    public static final int bksd = 1;
    public static final int bkse = 2;
    public static final int bksf = 4;
    public static final int bksg = 8;
    public static final int bksh = 16;
    private int bksi = 0;
    private ngy[] bksj = null;
    private SFGUID[] bksk = null;

    mhq() {
        this.clt(2823);
    }

    public int rdj() {
        return this.bksi;
    }

    public void dpp(int n) {
        this.bksi = n;
    }

    public ngy[] rdk() {
        return this.bksj;
    }

    public void aaa(ngy[] ngyArray) {
        this.bksj = ngyArray;
    }

    public SFGUID[] rdl() {
        return this.bksk;
    }

    public void aay(SFGUID[] sFGUIDArray) {
        this.bksk = sFGUIDArray;
    }
}


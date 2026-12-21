// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ijh
extends v {
    public static final int ln = 1;
    public static final int lo = 2;
    public static final int fTA = 4;
    public static final int fTB = 8;
    public static final int fTC = 16;
    private int iTW = 0;
    private SFGUID dzd = null;
    private int aJg = 0;

    ijh() {
        this.cd(527);
    }

    public int bFj() {
        return this.iTW;
    }

    public void CR(int n2) {
        this.iTW = n2;
    }

    public SFGUID amg() {
        return this.dzd;
    }

    public void eq(SFGUID sFGUID) {
        this.dzd = sFGUID;
    }

    public int zS() {
        return this.aJg;
    }

    public void ep(int n2) {
        this.aJg = n2;
    }
}


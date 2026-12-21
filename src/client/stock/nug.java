// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nug
extends nui {
    public static final int bvsx = 1;
    public static final int bvsy = 2;
    public static final int bvsz = 4;
    public static final int bvta = 8;
    private int bvtb;
    private boolean bvtc;
    private boolean bvtd;
    private int bvte;
    public int bvtf;
    public int bvtg;

    public static nug aap(ndj ndj2) {
        return (nug)ndj2.atl(2);
    }

    nug() {
    }

    public boolean sxm() {
        return this.bvtd;
    }

    public void bql(boolean bl) {
        this.bvtd = bl;
    }

    public int sxn() {
        return this.bvtb;
    }

    public void ebk(int n) {
        this.bvtb = n;
    }

    public int getCursorType() {
        return this.bvte;
    }

    public void setCursorType(int n) {
        this.bvte = n;
    }

    public boolean sxo() {
        return this.bvtc;
    }

    public void setCursorVisible(boolean bl) {
        this.bvtc = bl;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gns
extends gsv {
    public static final int hvl = 1;
    public static final int hvm = 2;
    public static final int hvn = 4;
    public static final int hvo = 8;
    public static final int hvp = 16;
    public static final int hvq = 32;
    public static final int hvr = 64;
    public static final int hvs = 128;
    private int hvt;

    public static gns k(sf sf2) {
        return (gns)sf2.bR(1);
    }

    gns() {
    }

    public int bgU() {
        return this.hvt;
    }

    public void wM(int n2) {
        this.hvt = n2;
    }
}


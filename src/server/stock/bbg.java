// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bbg
extends dbf {
    public static final int buL = 1;
    public static final int buM = 2;
    public static final int buN = 4;
    public static final int buO = 8;
    public static final int buP = 16;
    public static final int buQ = 32;
    public static final int buR = 64;
    public static final int ModifyPosition = 128;
    public static final int buS = 256;
    public static final int buT = 512;
    public static final int buU = 1024;
    public static final int buV = 2048;
    public static final int buW = 4096;
    public static final int buX = 8192;
    protected int buY = -1;

    bbg() {
        this.cd(1538);
    }

    public int HQ() {
        return this.buY;
    }

    public void gM(int n2) {
        this.buY = n2;
    }
}


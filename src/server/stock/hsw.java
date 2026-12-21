// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hsw
extends hrv {
    public static final int iyD = 1;
    public static final int iyE = 2;
    public static final int iyF = 4;
    public static final int iyG = 8;
    public static final int iyH = 16;
    public static final int iyI = 32;
    public static final int iyJ = 64;
    private int iyK;
    private int Frequency;
    private long iyL;
    private long iyM;

    hsw() {
        this.cd(1280);
    }

    public int bwX() {
        return this.iyK;
    }

    public void AQ(int n2) {
        this.iyK = n2;
    }

    public int getFrequency() {
        return this.Frequency;
    }

    public void setFrequency(int n2) {
        this.Frequency = n2;
    }

    public long bwY() {
        return this.iyL;
    }

    public void s(long l2) {
        this.iyL = l2;
    }

    public long bwZ() {
        return this.iyM;
    }

    public void t(long l2) {
        this.iyM = l2;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mgm
extends mgr {
    public static final int bkio = 1;
    public static final int bkip = 2;
    public static final int bkiq = 4;
    public static final int bkir = 8;
    public static final int bkis = 16;
    public static final int bkit = 32;
    public static final int bkiu = 64;
    private int bkiv;
    private int Frequency;
    private long bkiw;
    private long bkix;

    mgm() {
        this.clt(1280);
    }

    public int raz() {
        return this.bkiv;
    }

    public void dor(int n) {
        this.bkiv = n;
    }

    public int getFrequency() {
        return this.Frequency;
    }

    public void setFrequency(int n) {
        this.Frequency = n;
    }

    public long rba() {
        return this.bkiw;
    }

    public void abz(long l) {
        this.bkiw = l;
    }

    public long rbb() {
        return this.bkix;
    }

    public void aca(long l) {
        this.bkix = l;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mpj
extends mpu {
    public static final int bmtn = 1;
    public static final int bmto = 2;
    public static final int bmtp = 4;
    public static final int bmtq = 8;
    private int akrp;
    private String qno;
    private String akrq;
    private boolean akrr;
    private float Scale;
    private boolean akrs;
    private float akrt;
    private boolean akru;

    mpj() {
        this.bmvd = 3;
    }

    public int lsy() {
        return this.akrp;
    }

    public void cvt(int n) {
        this.akrp = n;
    }

    public String kfe() {
        return this.qno;
    }

    public void ata(String string) {
        this.qno = string;
    }

    public String lsz() {
        return this.akrq;
    }

    public void awx(String string) {
        this.akrq = string;
    }

    public boolean lta() {
        return this.akrr;
    }

    public void azs(boolean bl) {
        this.akrr = bl;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
    }

    public boolean ltb() {
        return this.akrs;
    }

    public void azt(boolean bl) {
        this.akrs = bl;
    }

    public float ltc() {
        return this.akrt;
    }

    public void asr(float f) {
        this.akrt = f;
    }

    public boolean ltd() {
        return this.akru;
    }

    public void azu(boolean bl) {
        this.akru = bl;
    }
}


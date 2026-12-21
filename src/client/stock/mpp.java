// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mpp
extends mpu {
    public static final int bmui = 1;
    public static final int bmuj = 2;
    public static final int bmuk = 3;
    private int akth;
    private String qno;
    private String akrq;
    private int akti;

    public mpp() {
        this.bmvd = 17;
    }

    public final String rna() {
        return this.qno;
    }

    public final void bmo(String string) {
        this.qno = string;
    }

    public final String rnb() {
        return this.akrq;
    }

    public final void bmp(String string) {
        this.akrq = string;
    }

    public final int rnc() {
        return this.akti;
    }

    public final void duf(int n) {
        this.akti = n;
    }

    public final int rnd() {
        return this.akth;
    }

    public final void dug(int n) {
        this.akth = n;
    }
}


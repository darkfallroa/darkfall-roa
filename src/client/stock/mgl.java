// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mgl
extends mge {
    public static final int bkhu = 1;
    public static final int bkhv = 2;
    public static final int bkhw = 4;
    public static final int bkhx = 8;
    public static final int bkhy = 16;
    public static final int bkhz = 32;
    public static final int bkia = 64;
    public static final int bkib = 128;
    public static final int bkic = 256;
    public static final int bkid = 512;
    public static final int bkie = 1024;
    public static final int bkif = 2048;
    public static final int bkig = 1;
    public static final int bkih = 2;
    public static final int bkii = 0;
    public static final int bkij = 1;
    public static final int bkik = 2;
    public static final String[] bkil = new String[]{"Forward", "BackWard", "PingPong"};
    private int afqv = 0;
    private int afqw = 0;
    private int bkim = 0;
    private int afqy = 1;
    private float hlv;
    private String SetName = "normal_idle";
    private boolean afqz;
    private int afqx;
    private double afrc;
    private float afra;
    private float afrb;
    private int bkin;

    mgl() {
        this.clt(3076);
    }

    public int kpn() {
        return this.afqw;
    }

    public void cii(int n) {
        this.afqw = n;
    }

    public int kpo() {
        return this.afqv;
    }

    public void cij(int n) {
        this.afqv = n;
    }

    public int kpp() {
        return this.afqx;
    }

    public void cik(int n) {
        this.afqx = n;
    }

    public boolean kpr() {
        return this.afqz;
    }

    public void avj(boolean bl) {
        this.afqz = bl;
    }

    public float kps() {
        return this.afra;
    }

    public void ari(float f) {
        this.afra = f;
    }

    public float kpt() {
        return this.afrb;
    }

    public void arj(float f) {
        this.afrb = f;
    }

    public double kpu() {
        return this.afrc;
    }

    public void agf(double d) {
        this.afrc = d;
    }

    public int rax() {
        return this.bkin;
    }

    public void dop(int n) {
        this.bkin = n;
    }

    public float lhz() {
        return this.hlv;
    }

    public void arz(float f) {
        this.hlv = f;
    }

    public int ray() {
        return this.bkim;
    }

    public void doq(int n) {
        this.bkim = n;
    }

    public String getSetName() {
        return this.SetName;
    }

    public void setSetName(String string) {
        this.SetName = string;
    }
}


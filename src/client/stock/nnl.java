// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nnl
implements Cloneable {
    public static final int bvbj = 1;
    public static final int bvbk = 2;
    public static final int bvbl = 0;
    public static final int bvbm = 1;
    public static final int bvbn = 2;
    public static final String[] bvbo = new String[]{"Forward", "Backward", "PingPong"};
    private int afqw = 0;
    private float hlv = 1.0f;
    private int bvbp;
    private int buhi = 0;
    private String SetName;
    private boolean afqz = true;
    private int afqx = 0;
    private double afrc = 0.0;
    private float afra = 0.0f;
    private float afrb = 0.0f;

    public int kpn() {
        return this.afqw;
    }

    public void cii(int n) {
        assert (this.afqw == 0) : "Trying to set the Track priority two times!!!";
        this.afqw = n;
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

    public int soo() {
        return this.buhi;
    }

    public void dza(int n) {
        this.buhi = n;
    }

    public String ral() {
        return this.SetName;
    }

    public void blt(String string) {
        this.SetName = string;
    }

    public float lhz() {
        return this.hlv;
    }

    public void arz(float f) {
        this.hlv = f;
    }

    public int spb() {
        return this.bvbp;
    }

    public void dzm(int n) {
        this.bvbp = n;
    }

    public String toString() {
        return "TrackNr = " + this.afqx + ", SetName = " + this.SetName;
    }

    protected final Object clone() {
        nnl nnl2 = (nnl)super.clone();
        return nnl2;
    }
}


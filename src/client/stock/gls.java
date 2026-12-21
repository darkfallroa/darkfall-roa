// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gls
extends gmg
implements ekp {
    private int ajht = 0;
    private int nhn = -1;
    public static final int ajhu = 0;
    public static final int ajhv = 1;
    public static final int ajhw = 2;
    public static final int ajhx = 3;
    public static final int ajhy = 4;
    public static final int ajhz = 5;
    public static final int cqyh = 6;
    public static final int cqyi = 7;
    private String ajia;
    private int ajib = 0;
    private int gcr = -1;
    private int gcv = -1;

    gls() {
        super(10272);
    }

    public int ljy() {
        return this.ajht;
    }

    public void cru(int n) {
        this.ajht = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public String ljz() {
        return this.ajia;
    }

    public void avz(String string) {
        this.ajia = string;
    }

    public int lka() {
        return this.ajib;
    }

    public void crv(int n) {
        this.ajib = n;
    }

    public int lkb() {
        return this.gcr;
    }

    public void crw(int n) {
        this.gcr = n;
    }

    public int lkc() {
        return this.gcv;
    }

    public void crx(int n) {
        this.gcv = n;
    }

    public int xro() {
        return this.ajib;
    }

    public void fkq(int n) {
        this.ajib = n;
    }

    public boolean xrp() {
        return this.gcv == 1;
    }

    public void bxv(boolean bl) {
        this.gcv = bl ? 1 : 0;
    }
}


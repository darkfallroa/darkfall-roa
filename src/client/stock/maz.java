// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class maz {
    public static final int bizt = 0;
    public static final int bizu = 1;
    public static final int bizv = 2;
    public static final int bizw = 3;
    public static final int bizx = 4;
    public static final int bizy = 5;
    public static final int bizz = 6;
    public static final int bjaa = 7;
    public static final int bjab = 8;
    public static final int bjac = 9;
    public static final int bjad = 10;
    public static final int bjae = 11;
    public static final int bjaf = 12;
    public static final int bjag = 13;
    public static final int bjah = 14;
    public static final int bjai = 1;
    public static final int bjaj = 2;
    public static final int bjak = 3;
    public static final int bjal = 4;
    public static final int bjam = 5;
    public static final int cjlj = 6;
    public static final int cjlk = 7;
    public static final int cxgt = 8;
    private String bjan;
    private int rjq;
    private SFGUID eer;
    private String bjao;
    private mbb bjap;

    public mbb qrv() {
        return this.bjap;
    }

    public void aac(mbb mbb2) {
        this.bjap = mbb2;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public int kkn() {
        return this.rjq;
    }

    public void chy(int n) {
        this.rjq = n;
    }

    public String qrw() {
        return this.bjan;
    }

    public void blk(String string) {
        this.bjan = string;
    }

    public String toString() {
        String string = null;
        if (this.bjap != null) {
            string = this.bjap.getClass().getSimpleName();
        }
        return "OperationType = " + this.rjq + ", ObjectGUID = " + String.valueOf(this.eer) + ", Data class = " + string + ", Data = " + String.valueOf(this.bjap);
    }

    public String qrx() {
        return this.bjao;
    }

    public void bll(String string) {
        this.bjao = string;
    }
}


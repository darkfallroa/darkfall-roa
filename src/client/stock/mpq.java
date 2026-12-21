// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mpq
extends mpu {
    public static int aktj = 1;
    public static int aktk = 2;
    public static int aktl = 4;
    public static int aktm = 8;
    private String aktn;
    private int akto;
    private boolean aktp;
    private String aktq;
    private String aktr;
    private String akts;
    private String aktt;
    private String aktu;
    private float aktv;
    private String XMLFileName;
    private nec[] aktw;

    public mpq() {
        this.bmvd = 13;
    }

    public nec[] luh() {
        return this.aktw;
    }

    public void aaa(nec[] necArray) {
        this.aktw = necArray;
    }

    public int lui() {
        return this.akto;
    }

    public void cwb(int n) {
        this.akto = n;
    }

    public boolean luj() {
        return this.aktp;
    }

    public void bac(boolean bl) {
        this.aktp = bl;
    }

    public String luk() {
        return this.aktt;
    }

    public void axk(String string) {
        this.aktt = string;
    }

    public String lul() {
        return this.aktr;
    }

    public void axl(String string) {
        this.aktr = string;
    }

    public String lum() {
        return this.aktu;
    }

    public void axm(String string) {
        this.aktu = string;
    }

    public float lun() {
        return this.aktv;
    }

    public void ast(float f) {
        this.aktv = f;
    }

    public String getXMLFileName() {
        return this.XMLFileName;
    }

    public void setXMLFileName(String string) {
        this.XMLFileName = string;
    }

    public String lup() {
        return this.akts;
    }

    public void axo(String string) {
        this.akts = string;
    }

    public String luq() {
        return this.aktn;
    }

    public void axp(String string) {
        this.aktn = string;
    }

    public String lur() {
        return this.aktq;
    }

    public void axq(String string) {
        this.aktq = string;
    }
}


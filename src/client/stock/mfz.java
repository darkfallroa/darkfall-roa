// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mfz
extends mge {
    public static final int bkex = 1;
    public static final int bkey = 2;
    public static final int bkez = 4;
    public static final int bkfa = 8;
    public static final int bkfb = 16;
    public static final int bkfc = 32;
    public static final int bkfd = 64;
    public static final int bkfe = 128;
    public static final int bkff = 256;
    public static final int bkfg = 0;
    public static final int bkfh = 1;
    private int bkfi = 0;
    private int bkfj = 0;
    private boolean bkfk;
    private boolean afqz;
    private boolean njs;
    private boolean Active;
    private SFGUID evk;
    private double bkfl;
    private String SetName;
    private int bkfm;

    mfz() {
        this.clt(3079);
    }

    public int qzq() {
        return this.bkfi;
    }

    public void doc(int n) {
        this.bkfi = n;
    }

    public int qzr() {
        return this.bkfj;
    }

    public void dod(int n) {
        this.bkfj = n;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public SFGUID jaj() {
        return this.evk;
    }

    public void bbw(SFGUID sFGUID) {
        this.evk = sFGUID;
    }

    public double qzs() {
        return this.bkfl;
    }

    public void aif(double d) {
        this.bkfl = d;
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }

    public boolean kpr() {
        return this.afqz;
    }

    public void avj(boolean bl) {
        this.afqz = bl;
    }

    public boolean qzt() {
        return this.bkfk;
    }

    public void blu(boolean bl) {
        this.bkfk = bl;
    }

    public String getSetName() {
        return this.SetName;
    }

    public void setSetName(String string) {
        this.SetName = string;
    }

    public int kpp() {
        return this.bkfm;
    }

    public void cik(int n) {
        this.bkfm = n;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dad {
    private SFGUID dbz;
    private String dqb;
    private SFGUID jik;
    private SFGUID esz;
    private String fjk;
    private boolean tbb = false;
    private int dak = 0;
    private boolean tbc = true;
    private int tbd = 0;
    private float tbe = 0.0f;
    private int tbf = 0;
    private boolean tbg = false;

    public boolean hyk() {
        return this.tbg;
    }

    public void apx(boolean bl) {
        this.tbg = bl;
    }

    public dad(SFGUID sFGUID) {
        this.dbz = sFGUID;
    }

    public SFGUID boo() {
        return this.dbz;
    }

    public String awb() {
        return this.dqb;
    }

    public void akn(String string) {
        this.dqb = string;
    }

    public SFGUID azj() {
        return this.jik;
    }

    public void azo(SFGUID sFGUID) {
        this.jik = sFGUID;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public boolean hyl() {
        return this.tbb;
    }

    public void apy(boolean bl) {
        this.tbb = bl;
    }

    public int aqf() {
        return this.dak;
    }

    public void afb(int n) {
        this.dak = n;
    }

    public boolean hym() {
        return this.tbc;
    }

    public void apz(boolean bl) {
        this.tbc = bl;
    }

    public void aay(int n, float f) {
        this.tbd = n;
        this.tbe = f;
    }

    public int hyn() {
        return this.tbd;
    }

    public float hyo() {
        return this.tbe;
    }

    public int axk() {
        return this.tbf;
    }

    public void bmn(int n) {
        if (!this.hyk()) {
            this.tbf = n;
        }
    }

    public String toString() {
        String string = "Character [" + String.valueOf(this.dbz) + "]";
        if (this.dqb != null) {
            string = string + " Name: " + this.dqb;
        }
        if (this.jik != null) {
            string = string + " from party [" + String.valueOf(this.jik) + "]";
        }
        if (this.esz != null) {
            string = string + " of clan [" + this.fjk + "]";
        }
        string = string + " Equipment Tier [" + this.tbf + "]";
        return string;
    }
}


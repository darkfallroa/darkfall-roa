// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mpe
extends mpu {
    public static final int bmsc = 1;
    public static final int bmsd = 2;
    public static final int bmse = 16;
    public static final int bmsf = 32;
    protected int bmsg = 0;
    protected int bmsh = 0;
    protected boolean bmry;
    protected SFGUID eer = null;
    protected String bmrz = null;
    protected String bmsa = null;
    protected String bmsb = null;
    protected int ObjectType = 0;
    protected boolean njs = false;
    protected SFGUID saj = null;
    protected mjj pot = null;

    mpe() {
        this.bmvd = 10;
    }

    public int rmq() {
        return this.bmsg;
    }

    public void dub(int n) {
        this.bmsg = n;
    }

    public int rmr() {
        return this.bmsh;
    }

    public void duc(int n) {
        this.bmsh = n;
    }

    public boolean rmm() {
        return this.bmry;
    }

    public void bnr(boolean bl) {
        this.bmry = bl;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public String rmn() {
        return this.bmrz;
    }

    public void bmk(String string) {
        this.bmrz = string;
    }

    public String rmo() {
        return this.bmsa;
    }

    public void bml(String string) {
        this.bmsa = string;
    }

    public String rmp() {
        return this.bmsb;
    }

    public void bmm(String string) {
        this.bmsb = string;
    }

    public int ccj() {
        return this.ObjectType;
    }

    public void amu(int n) {
        this.ObjectType = n;
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }

    public mjj rms() {
        return this.pot;
    }

    public void aab(mjj mjj2) {
        this.pot = mjj2;
    }

    public SFGUID hlg() {
        return this.saj;
    }

    @Override
    public void blu(SFGUID sFGUID) {
        super.blu(sFGUID);
        this.saj = this.afs;
    }

    public void axp(SFGUID sFGUID) {
        this.saj = sFGUID;
    }
}


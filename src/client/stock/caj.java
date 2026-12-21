// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class caj {
    private String khc = null;
    private SFGUID nxn = null;
    private int nxo = 0;
    private boolean nxp = false;
    private boolean nxq = false;
    private boolean nxr = false;
    private SFGUID nxl = null;
    private boolean nxs = false;
    private boolean ChainQuest = false;
    private boolean cnkq = false;

    public abstract int fhk();

    public boolean wvp() {
        return this.cnkq;
    }

    public void bwm(boolean bl) {
        this.cnkq = bl;
    }

    public SFGUID fhx() {
        return this.nxn;
    }

    public void aqr(SFGUID sFGUID) {
        this.nxn = sFGUID;
    }

    public String fhc() {
        return this.khc;
    }

    public void alh(String string) {
        this.khc = string;
    }

    public int fhy() {
        return this.nxo;
    }

    public void bah(int n) {
        this.nxo = n;
    }

    public boolean fhz() {
        return this.nxp;
    }

    public void akd(boolean bl) {
        this.nxp = bl;
    }

    public boolean fia() {
        return this.nxq;
    }

    public void ake(boolean bl) {
        this.nxq = bl;
    }

    public boolean fib() {
        return this.nxr;
    }

    public void akf(boolean bl) {
        this.nxr = bl;
    }

    public SFGUID fhv() {
        return this.nxl;
    }

    public void aqq(SFGUID sFGUID) {
        this.nxl = sFGUID;
    }

    public boolean isChainQuest() {
        return this.ChainQuest;
    }

    public void setChainQuest(boolean bl) {
        this.ChainQuest = bl;
    }

    public boolean fic() {
        return this.nxs;
    }

    public void akg(boolean bl) {
        this.nxs = bl;
    }
}


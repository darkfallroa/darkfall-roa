// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class kss {
    private String aAN = null;
    private SFGUID kJH = null;
    private int kJI = 0;
    private boolean kJJ = false;
    private boolean eER = false;
    private boolean kJK = false;
    private SFGUID iOn = null;
    private boolean kJL = false;

    public abstract int IF();

    public SFGUID cfT() {
        return this.kJH;
    }

    public void mt(SFGUID sFGUID) {
        this.kJH = sFGUID;
    }

    public String aQG() {
        return this.aAN;
    }

    public void fm(String string) {
        this.aAN = string;
    }

    public int cfU() {
        return this.kJI;
    }

    public void Ib(int n2) {
        this.kJI = n2;
    }

    public boolean cfV() {
        return this.kJJ;
    }

    public void oe(boolean bl2) {
        this.kJJ = bl2;
    }

    public boolean avE() {
        return this.eER;
    }

    public void gl(boolean bl2) {
        this.eER = bl2;
    }

    public boolean cfW() {
        return this.kJK;
    }

    public void of(boolean bl2) {
        this.kJK = bl2;
    }

    public SFGUID bCK() {
        return this.iOn;
    }

    public void jT(SFGUID sFGUID) {
        this.iOn = sFGUID;
    }

    public boolean cfX() {
        return this.kJL;
    }

    public void og(boolean bl2) {
        this.kJL = bl2;
    }
}


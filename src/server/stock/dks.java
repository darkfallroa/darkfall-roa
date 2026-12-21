// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dks
extends eoj {
    public static final int pD = 1;
    public static final int pE = 2;
    public static final int etK = 4;
    public static final int etL = 8;
    public static final int etM = 16;
    public static final int etN = 32;
    public static final int etO = 64;
    public static final int etP = 128;
    public static final int etQ = 256;
    public static final int etR = 512;
    public static final int etS = 1024;
    private int etT;
    private SFGUID el;
    private SFGUID eo;
    private boolean etU;
    private SFGUID em;
    private SFGUID ep;
    private int etV;

    dks() {
        this.cd(3083);
    }

    public int aqB() {
        return this.etT;
    }

    public void oe(int n2) {
        this.etT = n2;
    }

    public boolean aqC() {
        return this.etU;
    }

    public void fp(boolean bl2) {
        this.etU = bl2;
    }

    public SFGUID Th() {
        return this.el;
    }

    public void dx(SFGUID sFGUID) {
        this.el = sFGUID;
    }

    public SFGUID Ti() {
        return this.em;
    }

    public void dy(SFGUID sFGUID) {
        this.em = sFGUID;
    }

    public SFGUID Tj() {
        return this.eo;
    }

    public void dz(SFGUID sFGUID) {
        this.eo = sFGUID;
    }

    public SFGUID Tk() {
        return this.ep;
    }

    public void dA(SFGUID sFGUID) {
        this.ep = sFGUID;
    }

    public int aqD() {
        return this.etV;
    }

    public void of(int n2) {
        this.etV = n2;
    }
}


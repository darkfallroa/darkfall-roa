// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gmk
extends gmg {
    public static final int ajka = 0;
    public static final int ajkb = 1;
    public static final int ajkc = 2;
    public static final int ajkd = 3;
    public static final int ajke = 4;
    public static final int ajkf = 5;
    public static final int ajkg = 6;
    public static final int ajkh = 7;
    public static final int ajki = 8;
    public static final int ajkj = 9;
    private int ajkk = 0;
    private SFGUID ComplexQuestGUID = null;
    private SFGUID ajjx = null;
    private int ajkl = -1;
    private int ajjy = -1;
    private boolean ajkm = false;
    private String gct = null;
    private int dcl = 0;
    private int dfe = 0;

    gmk() {
        super(10244);
    }

    public int lla() {
        return this.ajkk;
    }

    public void csm(int n) {
        this.ajkk = n;
    }

    public SFGUID llb() {
        return this.ComplexQuestGUID;
    }

    public void bij(SFGUID sFGUID) {
        this.ComplexQuestGUID = sFGUID;
    }

    public boolean llc() {
        return this.ajkm;
    }

    public void ayf(boolean bl) {
        this.ajkm = bl;
    }

    public SFGUID lld() {
        return this.ajjx;
    }

    public void bik(SFGUID sFGUID) {
        this.ajjx = sFGUID;
    }

    public String fge() {
        return this.gct;
    }

    public void alg(String string) {
        this.gct = string;
    }

    public int bwp() {
        return this.ajkl;
    }

    public void csn(int n) {
        this.ajkl = n;
    }

    public int lle() {
        return this.ajjy;
    }

    public void cso(int n) {
        this.ajjy = n;
    }

    public int axt() {
        return this.dcl;
    }

    public void agk(int n) {
        this.dcl = n;
    }

    public int bnx() {
        return this.dfe;
    }

    public void aiv(int n) {
        this.dfe = n;
    }
}


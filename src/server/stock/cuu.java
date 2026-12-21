// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cuu
extends ebm {
    public static final int eaj = 0;
    public static final int eak = 1;
    public static final int eal = 2;
    public static final int eam = 3;
    public static final int ean = 4;
    public static final int eao = 5;
    public static final int eap = 6;
    public static final int eaq = 7;
    public static final int ear = 8;
    public static final int eas = 9;
    private int eat = 0;
    private SFGUID ComplexQuestGUID = null;
    private SFGUID eau = null;
    private int rk = -1;
    private int eav = -1;
    private boolean eaw = false;
    private String ph = null;

    cuu() {
        super(10244);
    }

    public int ajC() {
        return this.eat;
    }

    public void mv(int n2) {
        this.eat = n2;
    }

    public SFGUID ajD() {
        return this.ComplexQuestGUID;
    }

    public void eQ(SFGUID sFGUID) {
        this.ComplexQuestGUID = sFGUID;
    }

    public boolean ajE() {
        return this.eaw;
    }

    public void eS(boolean bl2) {
        this.eaw = bl2;
    }

    public SFGUID ajF() {
        return this.eau;
    }

    public void eR(SFGUID sFGUID) {
        this.eau = sFGUID;
    }

    public String getVendorName() {
        return this.ph;
    }

    public void fM(String string) {
        this.ph = string;
    }

    public int Fy() {
        return this.rk;
    }

    public void gX(int n2) {
        this.rk = n2;
    }

    public int ajG() {
        return this.eav;
    }

    public void mw(int n2) {
        this.eav = n2;
    }
}


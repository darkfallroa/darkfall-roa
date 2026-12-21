// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class aya
extends gsv {
    public static final int boC = 0;
    public static final int boD = 1;
    public static final int boE = 2;
    public static final int boF = 0;
    public static final int boG = 1;
    public static final int boH = 2;
    public static final int boI = 3;
    public static final int boJ = 4;
    public static final int boK = 5;
    public static final int boL = 6;
    public static final int boM = 1;
    public static final int boN = 2;
    public static final int boO = 4;
    public static final int boP = 8;
    public static final int boQ = 16;
    public static final int boR = 32;
    public static final int boS = 64;
    private int boT;
    private int boU;
    private SFGUID ab;

    public static aya c(sf sf2) {
        aya aya2 = (aya)sf2.bR(4);
        return aya2;
    }

    aya() {
    }

    public int Gn() {
        return this.boT;
    }

    public void gw(int n2) {
        this.boT = n2;
    }

    public SFGUID l() {
        return this.ab;
    }

    public void a(SFGUID sFGUID) {
        this.ab = sFGUID;
    }

    public int Go() {
        return this.boU;
    }

    public void gx(int n2) {
        this.boU = n2;
    }
}


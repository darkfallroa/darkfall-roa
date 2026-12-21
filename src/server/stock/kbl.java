// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kbl
extends erq {
    public static final int jYs = 0;
    public static final int jYt = 1;
    public static final int jYu = 2;
    public static final int jYv = 0;
    public static final int jYw = 1;
    public static final int jYx = 2;
    public static final int jYy = 3;
    public static final int jYz = 4;
    public static final int jYA = 5;
    public static final int jYB = 6;
    public static final int jYC = 7;
    public static final int jYD = 1;
    public static final int jYE = 2;
    public static final int jYF = 4;
    public static final int jYG = 8;
    public static final int jYH = 16;
    public static final int jYI = 32;
    public static final int jYJ = 64;
    public static final int jYK = 128;
    private SFGUID DeviceGUID;
    private SFGUID ab;
    private int boT;
    private int boU;

    public static kbl o(sf sf2) {
        return (kbl)sf2.bR(2);
    }

    kbl() {
    }

    public SFGUID Td() {
        return this.DeviceGUID;
    }

    public void dw(SFGUID sFGUID) {
        this.DeviceGUID = sFGUID;
    }

    public int Gn() {
        return this.boT;
    }

    public void gw(int n2) {
        this.boT = n2;
    }

    public int Go() {
        return this.boU;
    }

    public void gx(int n2) {
        this.boU = n2;
    }

    public SFGUID l() {
        return this.ab;
    }

    public void a(SFGUID sFGUID) {
        this.ab = sFGUID;
    }
}


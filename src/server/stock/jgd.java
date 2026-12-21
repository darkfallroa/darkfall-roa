// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jgd
extends v {
    public static final int ln = 1;
    public static final int lo = 2;
    public static final int fTA = 4;
    public static final int fTB = 8;
    public static final int fTC = 16;
    public static final int esr = 1;
    private int jyO = 0;
    private int jyP = 0;
    private SFGUID dzd = null;
    private float foF = 0.0f;
    private int aJg = 0;

    jgd() {
        this.cd(520);
    }

    public int bPC() {
        return this.jyO;
    }

    public void EZ(int n2) {
        this.jyO = n2;
    }

    public int bPD() {
        return this.jyP;
    }

    public void Fa(int n2) {
        this.jyP = n2;
    }

    public SFGUID amg() {
        return this.dzd;
    }

    public void eq(SFGUID sFGUID) {
        this.dzd = sFGUID;
    }

    public float bPE() {
        return this.foF;
    }

    public void iH(float f2) {
        this.foF = f2;
    }

    public int zS() {
        return this.aJg;
    }

    public void ep(int n2) {
        this.aJg = n2;
    }
}


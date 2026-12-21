// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class csx
extends ebm {
    public static final int dYZ = 1;
    public static final int dZa = 2;
    private int csA = 0;
    private SFGUID csy = null;
    private SFGUID csz = null;
    private int ef = -1;

    csx() {
        super(10256);
    }

    public int Mg() {
        return this.csA;
    }

    public void hH(int n2) {
        this.csA = n2;
    }

    public SFGUID Mi() {
        return this.csz;
    }

    public void cQ(SFGUID sFGUID) {
        this.csz = sFGUID;
    }

    public SFGUID Mh() {
        return this.csy;
    }

    public void cP(SFGUID sFGUID) {
        this.csy = sFGUID;
    }

    public int ajt() {
        return this.ef;
    }

    public void mm(int n2) {
        this.ef = n2;
    }

    public String aju() {
        return hsj.bvJ().getName(this.ef);
    }
}


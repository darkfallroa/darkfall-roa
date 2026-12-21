// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kqp
extends ebm {
    public static final int csB = 1;
    public static final int csC = 2;
    private int csA = 0;
    private SFGUID aaC = null;
    private SFGUID csy = null;
    private SFGUID csz = null;

    kqp() {
        super(10243);
    }

    public int Mg() {
        return this.csA;
    }

    public void hH(int n2) {
        this.csA = n2;
    }

    public SFGUID ajv() {
        return this.aaC;
    }

    public void eP(SFGUID sFGUID) {
        this.aaC = sFGUID;
    }

    public SFGUID Mh() {
        return this.csy;
    }

    public void cP(SFGUID sFGUID) {
        this.csy = sFGUID;
    }

    public SFGUID Mi() {
        return this.csz;
    }

    public void cQ(SFGUID sFGUID) {
        this.csz = sFGUID;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class laa
extends ebm {
    public static final int dYZ = 1;
    public static final int dZa = 2;
    private int csA = 0;
    private SFGUID csy = null;
    private SFGUID csz = null;
    private boolean kSG = false;
    private int kSH = -1;

    laa() {
        super(10254);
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

    public int cjz() {
        return this.kSH;
    }

    public void ID(int n2) {
        this.kSH = n2;
    }

    public String cjA() {
        return hsj.bvJ().getName(this.kSH);
    }

    public boolean cjB() {
        return this.kSG;
    }

    public void ox(boolean bl2) {
        this.kSG = bl2;
    }
}


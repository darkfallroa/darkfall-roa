// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bhn
extends ebm {
    private SFGUID csy = null;
    private SFGUID csz = null;
    private int TargetResourceType = -1;
    private int csA = 0;
    public static final int csB = 1;
    public static final int csC = 2;

    bhn() {
        super(10248);
    }

    public int Mg() {
        return this.csA;
    }

    public void hH(int n2) {
        this.csA = n2;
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

    public int getTargetResourceType() {
        return this.TargetResourceType;
    }

    public void K(int n2) {
        this.TargetResourceType = n2;
    }
}


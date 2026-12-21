// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kvo
extends ebm {
    private int csA = 0;
    public static final int dYZ = 1;
    public static final int dZa = 2;
    private int tF = -1;
    private int tG = -1;
    private SFGUID csy = null;
    private SFGUID csz = null;

    kvo() {
        super(10252);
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

    public int Mg() {
        return this.csA;
    }

    public void hH(int n2) {
        this.csA = n2;
    }

    public int getSkillResourceType() {
        return this.tF;
    }

    public void aR(int n2) {
        this.tF = n2;
    }

    public int ir() {
        return this.tG;
    }

    public void aS(int n2) {
        this.tG = n2;
    }
}


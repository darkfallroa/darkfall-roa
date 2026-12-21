// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mht
extends mhj {
    public static int ahld = 1;
    private int ahle = 0;
    private SFGUID eer = null;
    private SFVector3[] bksz = null;

    mht() {
        this.clt(2820);
    }

    public void cnf(int n) {
        this.ahle = n;
    }

    public int lae() {
        return this.ahle;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public void aaj(SFVector3[] sFVector3Array) {
        this.bksz = sFVector3Array;
    }

    public SFVector3[] rdo() {
        return this.bksz;
    }
}


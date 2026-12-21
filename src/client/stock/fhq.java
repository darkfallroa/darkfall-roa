// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fhq
extends fho {
    public static int ahld = 1;
    SFVector3[] aghs = null;
    SFGUID eer = null;
    private int ahle = 0;

    public fhq() {
        super(3330);
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public int lae() {
        return this.ahle;
    }

    public void cnf(int n) {
        this.ahle = n;
    }

    public SFVector3[] laf() {
        return this.aghs;
    }

    public void aaf(SFVector3[] sFVector3Array) {
        this.aghs = sFVector3Array;
    }
}


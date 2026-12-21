// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dkg
extends gcc {
    public static int ets = 1;
    private int ett = 0;
    private SFGUID bT = null;
    private SFVector3[] etu = null;

    dkg() {
        this.cd(2820);
    }

    public void ob(int n2) {
        this.ett = n2;
    }

    public int aqv() {
        return this.ett;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public void d(SFVector3[] sFVector3Array) {
        this.etu = sFVector3Array;
    }

    public SFVector3[] aqw() {
        return this.etu;
    }
}


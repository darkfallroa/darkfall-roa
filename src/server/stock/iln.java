// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class iln
extends kkv {
    public static int ets = 1;
    SFVector3[] cKs = null;
    SFGUID bT = null;
    private int ett = 0;

    public iln() {
        super(3330);
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public int aqv() {
        return this.ett;
    }

    public void ob(int n2) {
        this.ett = n2;
    }

    public SFVector3[] bFW() {
        return this.cKs;
    }

    public void i(SFVector3[] sFVector3Array) {
        this.cKs = sFVector3Array;
    }
}


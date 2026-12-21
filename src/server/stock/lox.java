// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class lox
extends egv {
    public static final int lpN = 1;
    public static final int lpO = 2;
    private int efE;
    private int efF;
    private int efG;
    private String aCn;
    private SFVector3 lpP;
    private ddx[] lpQ;

    lox() {
        this.flA = 5;
    }

    public int alg() {
        return this.efF;
    }

    public void mI(int n2) {
        this.efF = n2;
    }

    public int alh() {
        return this.efG;
    }

    public void mJ(int n2) {
        this.efG = n2;
    }

    public ddx[] coP() {
        return this.lpQ;
    }

    public void a(ddx[] ddxArray) {
        this.lpQ = ddxArray;
    }

    public int alj() {
        return this.efE;
    }

    public void mK(int n2) {
        this.efE = n2;
    }

    public String cln() {
        return this.aCn;
    }

    public void rW(String string) {
        this.aCn = string;
    }

    public SFVector3 coQ() {
        return this.lpP;
    }

    public void da(SFVector3 sFVector3) {
        this.lpP = sFVector3;
    }
}


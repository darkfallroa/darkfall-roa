// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class lkx
extends age {
    public static final int ddR = 1;
    public static final int ddU = 2;
    public static final int lmW = 4;
    private int lmX = 0;
    private String li = null;
    private SFVector3 lj = null;
    private SFVector3 lmY = null;
    private boolean ModifyDirection = false;

    lkx() {
        this.cd(780);
    }

    @Override
    public String toString() {
        return "Trans= " + this.lj + ", Dir= " + this.lmY + ", Type= " + this.lmX;
    }

    public String oo() {
        return this.li;
    }

    public void bd(String string) {
        this.li = string;
    }

    public SFVector3 cmW() {
        return this.lmY;
    }

    public void cY(SFVector3 sFVector3) {
        this.lmY = sFVector3;
    }

    public SFVector3 bpB() {
        return this.lj;
    }

    public void bT(SFVector3 sFVector3) {
        this.lj = sFVector3;
    }

    public int cmX() {
        return this.lmX;
    }

    public void Lr(int n2) {
        this.lmX = n2;
    }

    public boolean isModifyDirection() {
        return this.ModifyDirection;
    }

    public void setModifyDirection(boolean bl2) {
        this.ModifyDirection = bl2;
    }
}


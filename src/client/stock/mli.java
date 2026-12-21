// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mli
extends mlk {
    public static final int blzm = 1;
    public static final int blzn = 2;
    public static final int blzo = 4;
    private int blzp = 0;
    private String bgz = null;
    private SFVector3 gpu = null;
    private SFVector3 blzq = null;
    private boolean ModifyDirection = false;

    mli() {
        this.clt(780);
    }

    @Override
    public String toString() {
        return "Trans= " + String.valueOf(this.gpu) + ", Dir= " + String.valueOf(this.blzq) + ", Type= " + this.blzp;
    }

    public String amx() {
        return this.bgz;
    }

    public void aby(String string) {
        this.bgz = string;
    }

    public SFVector3 rhx() {
        return this.blzq;
    }

    public void ail(SFVector3 sFVector3) {
        this.blzq = sFVector3;
    }

    public SFVector3 lll() {
        return this.gpu;
    }

    public void abq(SFVector3 sFVector3) {
        this.gpu = sFVector3;
    }

    public int rhy() {
        return this.blzp;
    }

    public void drs(int n) {
        this.blzp = n;
    }

    public boolean isModifyDirection() {
        return this.ModifyDirection;
    }

    public void setModifyDirection(boolean bl) {
        this.ModifyDirection = bl;
    }
}


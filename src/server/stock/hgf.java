// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class hgf
extends age {
    public static final int ddR = 1;
    public static final int ddU = 2;
    public static final int hWM = 4;
    public int hWN = 0;
    public int lh = 0;
    public boolean ll = false;
    public String li = null;
    public SFVector3 lj = null;
    public SFVector3 lk = null;
    public SFVector3 bhH = null;

    hgf() {
        this.cd(775);
    }

    public int bpA() {
        return this.hWN;
    }

    public void ze(int n2) {
        this.hWN = n2;
    }

    public int wc() {
        return this.lh;
    }

    public void dK(int n2) {
        this.lh = n2;
    }

    public boolean os() {
        return this.ll;
    }

    public void ac(boolean bl2) {
        this.ll = bl2;
    }

    public String oo() {
        return this.li;
    }

    public void bd(String string) {
        this.li = string;
    }

    public SFVector3 bpB() {
        return this.lj;
    }

    public void bT(SFVector3 sFVector3) {
        this.lj = sFVector3;
    }

    public SFVector3 bpC() {
        return this.lk;
    }

    public void bU(SFVector3 sFVector3) {
        this.lk = sFVector3;
    }

    public SFVector3 getScale() {
        return this.bhH;
    }

    public void setScale(SFVector3 sFVector3) {
        this.bhH = sFVector3;
    }

    @Override
    public String toString() {
        return super.toString() + " Trans= " + this.lj + ", Rot= " + this.lk + ", Scale= " + this.bhH + ", Type= " + this.hWN;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mlc
extends mlk {
    public static final int blxw = 1;
    public static final int blxx = 2;
    public static final int blxy = 4;
    public int ajlq = 0;
    public int gpt = 0;
    public boolean gpw = false;
    public String bgz = null;
    public SFVector3 gpu = null;
    public SFVector3 gpv = null;
    public SFVector3 zrn = null;

    mlc() {
        this.clt(775);
    }

    public int llk() {
        return this.ajlq;
    }

    public void csq(int n) {
        this.ajlq = n;
    }

    public int grl() {
        return this.gpt;
    }

    public void alc(int n) {
        this.gpt = n;
    }

    public boolean lln() {
        return this.gpw;
    }

    public void aev(boolean bl) {
        this.gpw = bl;
    }

    public String amx() {
        return this.bgz;
    }

    public void aby(String string) {
        this.bgz = string;
    }

    public SFVector3 lll() {
        return this.gpu;
    }

    public void abq(SFVector3 sFVector3) {
        this.gpu = sFVector3;
    }

    public SFVector3 llm() {
        return this.gpv;
    }

    public void abr(SFVector3 sFVector3) {
        this.gpv = sFVector3;
    }

    public SFVector3 getScale() {
        return this.zrn;
    }

    public void setScale(SFVector3 sFVector3) {
        this.zrn = sFVector3;
    }

    @Override
    public String toString() {
        return super.toString() + " Trans= " + String.valueOf(this.gpu) + ", Rot= " + String.valueOf(this.gpv) + ", Scale= " + String.valueOf(this.zrn) + ", Type= " + this.ajlq;
    }
}


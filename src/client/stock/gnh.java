// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gnh
extends gng {
    public static final int ajln = 1;
    public static final int ajlo = 2;
    public static final int ajlp = 4;
    public int ajlq = 0;
    public int gpt = 0;
    public String bgz = null;
    public SFVector3 gpu = null;
    public SFVector3 gpv = null;
    public boolean gpw = false;

    gnh() {
        super(774);
    }

    public int grl() {
        return this.gpt;
    }

    public void alc(int n) {
        this.gpt = n;
    }

    public int llk() {
        return this.ajlq;
    }

    public void csq(int n) {
        this.ajlq = n;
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

    public boolean lln() {
        return this.gpw;
    }

    public void aev(boolean bl) {
        this.gpw = bl;
    }
}


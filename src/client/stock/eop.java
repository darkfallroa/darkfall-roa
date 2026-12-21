// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class eop
extends epb
implements ekp {
    public int afsc = -1;
    public SFVector3 jmx = null;
    public boolean qvt = false;
    public int gan = -1;
    public String gao = null;
    public int nhn = -1;

    eop() {
        super(17425);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int kqf() {
        return this.afsc;
    }

    public void ciu(int n) {
        this.afsc = n;
    }

    public SFVector3 gwv() {
        return this.jmx;
    }

    public void aej(SFVector3 sFVector3) {
        this.jmx = sFVector3;
    }

    public boolean gww() {
        return this.qvt;
    }

    public void aoe(boolean bl) {
        this.qvt = bl;
    }

    public int bvu() {
        return this.gan;
    }

    public void ajy(int n) {
        this.gan = n;
    }

    public String bvv() {
        return this.gao;
    }

    public void aeo(String string) {
        this.gao = string;
    }
}


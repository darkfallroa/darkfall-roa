// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class glg
extends glk
implements ekp {
    public SFVector3 aggx = null;
    public nir ajgx = null;
    public SFVector3[] ajgy = null;
    public String ajgz = null;
    public boolean ouo = false;
    public String ajha = null;
    public int aggy = -1;
    public int nhn = -1;
    public SFGUID afuh = null;

    glg() {
        super(23041);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFVector3 ljj() {
        return this.aggx;
    }

    public void ahj(SFVector3 sFVector3) {
        this.aggx = sFVector3;
    }

    public nir ljk() {
        return this.ajgx;
    }

    public void acb(nir nir2) {
        this.ajgx = nir2;
    }

    public SFVector3[] ljl() {
        return this.ajgy;
    }

    public void aag(SFVector3[] sFVector3Array) {
        this.ajgy = sFVector3Array;
    }

    public String ljm() {
        return this.ajgz;
    }

    public void avx(String string) {
        this.ajgz = string;
    }

    public boolean hlp() {
        return this.ouo;
    }

    public void aph(boolean bl) {
        this.ouo = bl;
    }

    public String ljn() {
        return this.ajha;
    }

    public void avy(String string) {
        this.ajha = string;
    }

    public int ljo() {
        return this.aggy;
    }

    public void crq(int n) {
        this.aggy = n;
    }

    public SFGUID kqz() {
        return this.afuh;
    }

    public void bgj(SFGUID sFGUID) {
        this.afuh = sFGUID;
    }
}


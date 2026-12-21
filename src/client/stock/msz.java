// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class msz
extends mtm {
    private SFGUID bnev = null;
    private SFVector3 bnfm = null;
    private SFVector3 bnfn = null;
    private SFVector3 bnfo = null;
    private int bnfp = -1;
    private int bnfq = -1;

    public msz() {
        this.bmzb = 515;
    }

    public SFGUID roy() {
        return this.bnev;
    }

    public void bmn(SFGUID sFGUID) {
        this.bnev = sFGUID;
    }

    public SFVector3 roz() {
        return this.bnfm;
    }

    public void aiz(SFVector3 sFVector3) {
        this.bnfm = sFVector3;
    }

    public SFVector3 rpa() {
        return this.bnfn;
    }

    public void aja(SFVector3 sFVector3) {
        this.bnfn = sFVector3;
    }

    public SFVector3 rpb() {
        return this.bnfo;
    }

    public void ajb(SFVector3 sFVector3) {
        this.bnfo = sFVector3;
    }

    public int rpc() {
        return this.bnfp;
    }

    public void dup(int n) {
        this.bnfp = n;
    }

    public int rpd() {
        return this.bnfq;
    }

    public void duq(int n) {
        this.bnfq = n;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ky
extends fwe {
    private SFGUID rc = null;
    private SFVector3 rd = null;
    private SFVector3 re = null;
    private SFVector3 rf = null;
    private int rg = -1;
    private int rh = -1;

    public ky() {
        this.fdI = 515;
    }

    public SFGUID hg() {
        return this.rc;
    }

    public void A(SFGUID sFGUID) {
        this.rc = sFGUID;
    }

    public SFVector3 hh() {
        return this.rd;
    }

    public void h(SFVector3 sFVector3) {
        this.rd = sFVector3;
    }

    public SFVector3 hi() {
        return this.re;
    }

    public void i(SFVector3 sFVector3) {
        this.re = sFVector3;
    }

    public SFVector3 hj() {
        return this.rf;
    }

    public void j(SFVector3 sFVector3) {
        this.rf = sFVector3;
    }

    public int hk() {
        return this.rg;
    }

    public void aw(int n2) {
        this.rg = n2;
    }

    public int hl() {
        return this.rh;
    }

    public void ax(int n2) {
        this.rh = n2;
    }
}


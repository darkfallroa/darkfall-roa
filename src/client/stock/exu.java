// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class exu
extends ewy {
    private SFGUID esz = null;
    private SFGUID ablw = null;
    private SFGUID lms = null;
    private int aghx = -1;
    private int lem = 0;

    exu() {
        super(18742);
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public SFGUID kle() {
        return this.ablw;
    }

    public void bgp(SFGUID sFGUID) {
        this.ablw = sFGUID;
    }

    public int ktk() {
        return this.aghx;
    }

    public void ckk(int n) {
        this.aghx = n;
    }

    public int eff() {
        return this.lem;
    }

    public void ckp(int n) {
        this.lem = n;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }
}


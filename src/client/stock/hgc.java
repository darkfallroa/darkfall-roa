// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

public class hgc
extends hge {
    SFResponseBase aknp = null;
    mfr aknq = null;
    mpu aknr = null;
    mez akns = null;
    hgd aknt = null;
    Object aknu = null;

    hgc() {
        super(4126);
    }

    public void aad(SFResponseBase sFResponseBase) {
        this.aknp = sFResponseBase;
    }

    public hgd lrt() {
        return this.aknt;
    }

    public SFResponseBase lru() {
        return this.aknp;
    }

    public Object lrv() {
        return this.aknu;
    }

    public mfr lrw() {
        return this.aknq;
    }

    public void aaa(hgd hgd2) {
        this.aknt = hgd2;
    }

    public void aaw(Object object) {
        this.aknu = object;
    }

    public void aad(mfr mfr2) {
        this.aknq = mfr2;
    }

    public void aac(mpu mpu2) {
        this.aknr = mpu2;
    }

    public void aad(mez mez2) {
        this.akns = mez2;
    }

    public mpu lrx() {
        return this.aknr;
    }

    public mez lry() {
        return this.akns;
    }

    public hgc(mfr mfr2, hgd hgd2, Object object) {
        this.aknq = mfr2;
        this.aknt = hgd2;
        this.aknu = object;
    }
}


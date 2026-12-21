// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class exn
extends ewy
implements ekp {
    public static final int agiw = 1;
    public static final int agix = 2;
    private int rjq = -1;
    private int nhn = -1;
    private int agiy = 0;
    private SFGUID ablw = null;
    private SFGUID esz = null;
    private int jtn = -1;

    exn() {
        super(18748);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int ava() {
        return this.jtn;
    }

    public void cjr(int n) {
        this.jtn = n;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public SFGUID kle() {
        return this.ablw;
    }

    public void bgp(SFGUID sFGUID) {
        this.ablw = sFGUID;
    }

    public int kkn() {
        return this.rjq;
    }

    public void chy(int n) {
        this.rjq = n;
    }

    public int ktv() {
        return this.agiy;
    }

    public void ckn(int n) {
        this.agiy = n;
    }
}


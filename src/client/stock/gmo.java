// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gmo
extends gmg {
    public static final int ajld = 1;
    public static final int ajle = 2;
    private int ajip = 0;
    private SFGUID acji = null;
    private SFGUID oai = null;
    private SFGUID ajiq = null;

    gmo() {
        super(10243);
    }

    public int lko() {
        return this.ajip;
    }

    public void csd(int n) {
        this.ajip = n;
    }

    public SFGUID llf() {
        return this.acji;
    }

    public void bil(SFGUID sFGUID) {
        this.acji = sFGUID;
    }

    public SFGUID fio() {
        return this.oai;
    }

    public void arp(SFGUID sFGUID) {
        this.oai = sFGUID;
    }

    public SFGUID lkp() {
        return this.ajiq;
    }

    public void bii(SFGUID sFGUID) {
        this.ajiq = sFGUID;
    }
}


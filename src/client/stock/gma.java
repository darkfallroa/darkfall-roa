// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class gma
extends gmg {
    public static final int ajiv = 1;
    public static final int ajiw = 2;
    private int ajip = 0;
    private SFGUID oai = null;
    private SFGUID ajiq = null;
    private boolean ajix = false;
    private int ajiy = -1;

    gma() {
        super(10254);
    }

    public int lko() {
        return this.ajip;
    }

    public void csd(int n) {
        this.ajip = n;
    }

    public SFGUID lkp() {
        return this.ajiq;
    }

    public void bii(SFGUID sFGUID) {
        this.ajiq = sFGUID;
    }

    public SFGUID fio() {
        return this.oai;
    }

    public void arp(SFGUID sFGUID) {
        this.oai = sFGUID;
    }

    public int lkr() {
        return this.ajiy;
    }

    public void csg(int n) {
        this.ajiy = n;
    }

    public String lks() {
        return SFGamelogicInfo.sby().dww(this.ajiy);
    }

    public boolean lkt() {
        return this.ajix;
    }

    public void aye(boolean bl) {
        this.ajix = bl;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gme
extends gmg {
    private SFGUID oai = null;
    private SFGUID ajiq = null;
    private int TargetResourceType = -1;
    private int ajip = 0;
    public static final int ajjv = 1;
    public static final int ajjw = 2;

    gme() {
        super(10248);
    }

    public int lko() {
        return this.ajip;
    }

    public void csd(int n) {
        this.ajip = n;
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

    public int getTargetResourceType() {
        return this.TargetResourceType;
    }

    public void csk(int n) {
        this.TargetResourceType = n;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gmr
extends gmg {
    private int ajip = 0;
    public static final int ajlh = 1;
    public static final int ajli = 2;
    private int nxt = -1;
    private int nxu = -1;
    private SFGUID oai = null;
    private SFGUID ajiq = null;

    gmr() {
        super(10252);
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

    public int lko() {
        return this.ajip;
    }

    public void csd(int n) {
        this.ajip = n;
    }

    public int getSkillResourceType() {
        return this.nxt;
    }

    public void bai(int n) {
        this.nxt = n;
    }

    public int fie() {
        return this.nxu;
    }

    public void baj(int n) {
        this.nxu = n;
    }
}


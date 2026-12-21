// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class glu
extends gmg {
    public static final int ajin = 1;
    public static final int ajio = 2;
    private int ajip = 0;
    private SFGUID oai = null;
    private SFGUID ajiq = null;
    private int qmq = -1;

    glu() {
        super(10256);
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

    public int gsw() {
        return this.qmq;
    }

    public void cse(int n) {
        this.qmq = n;
    }

    public String gsv() {
        return SFGamelogicInfo.sby().dww(this.qmq);
    }
}


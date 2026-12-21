// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bpi {
    private SFGUID lzt = SFGUID.DUMMY_GUID;
    private String lzu = "";
    private int lzv = -1;
    private boolean lzw = false;
    private int lzx = 0;
    private SFGUID hnr = SFGUID.DUMMY_GUID;

    public SFGUID era() {
        return this.lzt;
    }

    public void ant(SFGUID sFGUID) {
        this.lzt = sFGUID;
    }

    public String erb() {
        return this.lzu;
    }

    public void akb(String string) {
        this.lzu = string;
    }

    public int erc() {
        return this.lzv;
    }

    public void aww(int n) {
        this.lzv = n;
    }

    public boolean erd() {
        return this.lzw;
    }

    public void aix(boolean bl) {
        this.lzw = bl;
    }

    public int ere() {
        return this.lzx;
    }

    public void awx(int n) {
        this.lzx = n;
    }

    public SFGUID auz() {
        return this.hnr;
    }

    public void ahp(SFGUID sFGUID) {
        this.hnr = sFGUID;
    }

    public String toString() {
        return "SFClanGlyphInfo{glyphGUID=" + String.valueOf(this.lzt) + ", areaName='" + this.lzu + "', glyphRule=" + this.lzv + ", taxOption=" + this.lzw + ", taxAmount=" + this.lzx + ", clanGUID=" + String.valueOf(this.hnr) + "}";
    }
}


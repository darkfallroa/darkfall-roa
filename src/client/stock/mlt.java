// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;

public class mlt
extends mlr {
    public static final int bmcr = 1;
    public static final int bmcs = 2;
    public static final int bmct = 4;
    public static final int bmcu = 8;
    public static final int bmcv = 16;
    public static final int bmcw = 32;
    public static final int bmcx = 64;
    public static final int bmcy = 128;
    private int bmcz;
    private SFVector2 vty;
    private int bmda;
    private int bmdb;
    private boolean bllj;
    private SFColorRGBA Color;
    private String vua;
    private SFGUID FontGUID;

    mlt() {
        this.clt(258);
    }

    public SFVector2 iln() {
        return this.vty;
    }

    public void setPosition(SFVector2 sFVector2) {
        this.vty = sFVector2;
    }

    public int rih() {
        return this.bmda;
    }

    public void dsb(int n) {
        this.bmda = n;
    }

    public int rii() {
        return this.bmdb;
    }

    public void dsc(int n) {
        this.bmdb = n;
    }

    public boolean rij() {
        return this.bllj;
    }

    public void bnc(boolean bl) {
        this.bllj = bl;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public String ilp() {
        return this.vua;
    }

    public void aqo(String string) {
        this.vua = string;
    }

    public int rik() {
        return this.bmcz;
    }

    public void dsd(int n) {
        this.bmcz = n;
    }

    public SFGUID ilq() {
        return this.FontGUID;
    }

    public void bas(SFGUID sFGUID) {
        this.FontGUID = sFGUID;
    }
}


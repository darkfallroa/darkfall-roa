// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;

public class mlw
extends mlr {
    public static final int bmes = 1;
    public static final int bmet = 2;
    public static final int bmeu = 4;
    public static final int bmev = 8;
    public static final int bmew = 16;
    public static final int bmex = 32;
    public static final int bmey = 64;
    public static final int bmez = 128;
    public static final int bmfa = 256;
    public static final int bmfb = 512;
    public static final int bmfc = 1024;
    public static final int bmfd = 2048;
    public static final int bmfe = 4096;
    public static final int bmff = 1;
    public static final int bmfg = 2;
    public static final int bmfh = 4;
    public static final int bmfi = 8;
    public static final int bmfj = 16;
    public static final int bmfk = 32;
    public static final int bmfl = 64;
    public static final int bmfm = 128;
    public static final int bmfn = 256;
    public boolean bmfo = false;
    public int bmfp;
    public int bmfq;
    public int bmfr;
    public int bmfs;
    public SFVector2 vty;
    public SFVector2 vtz;
    public SFColorRGBA Color;
    public int vtx;
    public String vua;
    public int vtw;
    public SFGUID FontGUID;

    mlw() {
        this.clt(257);
    }

    public int lly() {
        return this.vtw;
    }

    public void csy(int n) {
        this.vtw = n;
    }

    public void aab(mlw mlw2) {
        this.bmfo = mlw2.bmfo;
        this.bmfp = mlw2.bmfp;
        this.bmfq = mlw2.bmfq;
        this.bmfr = mlw2.bmfr;
        this.bmfs = mlw2.bmfs;
        this.vty = mlw2.vty;
        this.vtz = mlw2.vtz;
        this.Color = mlw2.Color;
        this.vtx = mlw2.vtx;
        this.vua = mlw2.vua;
        this.vtw = mlw2.vtw;
        this.FontGUID = mlw2.FontGUID;
        super.aac(mlw2);
    }

    public void csz(int n) {
        this.vty.x = n;
    }

    public void cta(int n) {
        this.vty.y = n;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public void setText(String string) {
        this.vua = string;
    }

    public void bas(SFGUID sFGUID) {
        this.FontGUID = sFGUID;
    }

    public void setDisplayMethod(int n) {
        this.vtx = n;
    }

    public void setRectStop(SFVector2 sFVector2) {
        this.vtz = sFVector2;
    }

    public void setPosition(SFVector2 sFVector2) {
        this.vty = sFVector2;
    }

    @Override
    public String toString() {
        return null;
    }

    private static String dsp(int n) {
        return null;
    }

    private static String dsq(int n) {
        return null;
    }

    public int riy() {
        return this.bmfs;
    }

    public void setPostClippingRectangleBottom(int n) {
        this.bmfs = n;
    }

    public int riz() {
        return this.bmfp;
    }

    public void setPostClippingRectangleLeft(int n) {
        this.bmfp = n;
    }

    public int rja() {
        return this.bmfq;
    }

    public void setPostClippingRectangleRight(int n) {
        this.bmfq = n;
    }

    public int rjb() {
        return this.bmfr;
    }

    public void setPostClippingRectangleTop(int n) {
        this.bmfr = n;
    }

    public boolean rjc() {
        return this.bmfo;
    }

    public void setUsePostClippingRectangle(boolean bl) {
        this.bmfo = bl;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;

public class gqa
extends gpy {
    public static final int ajom = 1;
    public static final int ajon = 2;
    public static final int ajoo = 4;
    public static final int ajop = 8;
    public static final int ajoq = 16;
    public static final int ajor = 32;
    public static final int ajos = 64;
    public static final int ajot = 128;
    public static final int ajou = 256;
    public static final int ajov = 1;
    public static final int ajow = 2;
    public static final int ajox = 4;
    public static final int ajoy = 8;
    public static final int ajoz = 16;
    public static final int ajpa = 32;
    public static final int ajpb = 64;
    public static final int ajpc = 128;
    protected int vtw = -1;
    protected int vtx = -1;
    protected SFVector2 vty = null;
    protected SFVector2 vtz = null;
    protected SFColorRGBA Color = null;
    protected String vua = null;
    protected SFGUID FontGUID = null;

    gqa() {
        super(257);
    }

    public void csy(int n) {
        this.vtw = n;
    }

    public int lly() {
        return this.vtw;
    }

    public void csz(int n) {
        this.vty.x = n;
    }

    public int llz() {
        return (int)this.vty.x;
    }

    public void cta(int n) {
        this.vty.y = n;
    }

    public int lma() {
        return (int)this.vty.y;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public float lmb() {
        return this.Color.a;
    }

    public float getR() {
        return this.Color.r;
    }

    public float getG() {
        return this.Color.g;
    }

    public float getB() {
        return this.Color.b;
    }

    public void setText(String string) {
        this.vua = string;
    }

    public String getText() {
        return this.vua;
    }

    public void bas(SFGUID sFGUID) {
        this.FontGUID = sFGUID;
    }

    public SFGUID ilq() {
        return this.FontGUID;
    }

    public int ilm() {
        return this.vtx;
    }

    public void setDisplayMethod(int n) {
        this.vtx = n;
    }

    public SFVector2 ilo() {
        return this.vtz;
    }

    public void setRectStop(SFVector2 sFVector2) {
        this.vtz = sFVector2;
    }

    public SFVector2 iln() {
        return this.vty;
    }

    public void setPosition(SFVector2 sFVector2) {
        this.vty = sFVector2;
    }
}


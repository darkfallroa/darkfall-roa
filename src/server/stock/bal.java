// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;

public class bal
extends idf {
    public static final int bsr = 1;
    public static final int bss = 2;
    public static final int ModifyPosition = 4;
    public static final int bst = 8;
    public static final int bsu = 16;
    public static final int oU = 32;
    public static final int bsv = 64;
    public static final int bsw = 128;
    public static final int bsx = 256;
    public static final int bsy = 1;
    public static final int bsz = 2;
    public static final int bsA = 4;
    public static final int bsB = 8;
    public static final int bsC = 16;
    public static final int bsD = 32;
    public static final int bsE = 64;
    public static final int bsF = 128;
    protected int bsG = -1;
    protected int bsH = -1;
    protected SFVector2 bsI = null;
    protected SFVector2 bsJ = null;
    protected SFColorRGBA Color = null;
    protected String bsK = null;
    protected SFGUID FontGUID = null;

    bal() {
        super(257);
    }

    public void gG(int n2) {
        this.bsG = n2;
    }

    public int Hu() {
        return this.bsG;
    }

    public void gH(int n2) {
        this.bsI.x = n2;
    }

    public int Hv() {
        return (int)this.bsI.x;
    }

    public void gI(int n2) {
        this.bsI.y = n2;
    }

    public int Hw() {
        return (int)this.bsI.y;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public float Hx() {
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
        this.bsK = string;
    }

    public String getText() {
        return this.bsK;
    }

    public void cw(SFGUID sFGUID) {
        this.FontGUID = sFGUID;
    }

    public SFGUID Hy() {
        return this.FontGUID;
    }

    public int Hz() {
        return this.bsH;
    }

    public void setDisplayMethod(int n2) {
        this.bsH = n2;
    }

    public SFVector2 HA() {
        return this.bsJ;
    }

    public void setRectStop(SFVector2 sFVector2) {
        this.bsJ = sFVector2;
    }

    public SFVector2 HB() {
        return this.bsI;
    }

    public void setPosition(SFVector2 sFVector2) {
        this.bsI = sFVector2;
    }
}


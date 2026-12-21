// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;

public class eep
extends cld {
    public static final int bsr = 1;
    public static final int bss = 2;
    public static final int ModifyPosition = 4;
    public static final int bst = 8;
    public static final int bsu = 16;
    public static final int oU = 32;
    public static final int fgH = 64;
    public static final int bsw = 128;
    public static final int bsx = 256;
    public static final int fgI = 512;
    public static final int fgJ = 1024;
    public static final int fgK = 2048;
    public static final int fgL = 4096;
    public static final int bsy = 1;
    public static final int bsz = 2;
    public static final int bsA = 4;
    public static final int bsB = 8;
    public static final int bsC = 16;
    public static final int bsD = 32;
    public static final int bsE = 64;
    public static final int bsF = 128;
    public static final int fgM = 256;
    public boolean fgN = false;
    public int fgO;
    public int fgP;
    public int fgQ;
    public int fgR;
    public SFVector2 bsI;
    public SFVector2 bsJ;
    public SFColorRGBA Color;
    public int bsH;
    public String bsK;
    public int bsG;
    public SFGUID FontGUID;

    eep() {
        this.cd(257);
    }

    public int Hu() {
        return this.bsG;
    }

    public void gG(int n2) {
        this.bsG = n2;
    }

    public void a(eep eep2) {
        this.fgN = eep2.fgN;
        this.fgO = eep2.fgO;
        this.fgP = eep2.fgP;
        this.fgQ = eep2.fgQ;
        this.fgR = eep2.fgR;
        this.bsI = eep2.bsI;
        this.bsJ = eep2.bsJ;
        this.Color = eep2.Color;
        this.bsH = eep2.bsH;
        this.bsK = eep2.bsK;
        this.bsG = eep2.bsG;
        this.FontGUID = eep2.FontGUID;
        super.b(eep2);
    }

    public void gH(int n2) {
        this.bsI.x = n2;
    }

    public void gI(int n2) {
        this.bsI.y = n2;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public void setText(String string) {
        this.bsK = string;
    }

    public void cw(SFGUID sFGUID) {
        this.FontGUID = sFGUID;
    }

    public void setDisplayMethod(int n2) {
        this.bsH = n2;
    }

    public void setRectStop(SFVector2 sFVector2) {
        this.bsJ = sFVector2;
    }

    public void setPosition(SFVector2 sFVector2) {
        this.bsI = sFVector2;
    }

    @Override
    public String toString() {
        return null;
    }

    private static String pZ(int n2) {
        return null;
    }

    private static String qa(int n2) {
        return null;
    }

    public int aBa() {
        return this.fgR;
    }

    public void setPostClippingRectangleBottom(int n2) {
        this.fgR = n2;
    }

    public int aBb() {
        return this.fgO;
    }

    public void setPostClippingRectangleLeft(int n2) {
        this.fgO = n2;
    }

    public int aBc() {
        return this.fgP;
    }

    public void setPostClippingRectangleRight(int n2) {
        this.fgP = n2;
    }

    public int aBd() {
        return this.fgQ;
    }

    public void setPostClippingRectangleTop(int n2) {
        this.fgQ = n2;
    }

    public boolean aBe() {
        return this.fgN;
    }

    public void setUsePostClippingRectangle(boolean bl2) {
        this.fgN = bl2;
    }
}


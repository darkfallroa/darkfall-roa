// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;

public class hgg
extends cld {
    public static final int hWO = 1;
    public static final int bss = 2;
    public static final int ModifyPosition = 4;
    public static final int bst = 8;
    public static final int buR = 16;
    public static final int hWP = 32;
    public static final int hWQ = 64;
    public static final int fgH = 128;
    private int hWR;
    private SFVector2 bsI;
    private int hWS;
    private int hWT;
    private boolean elI;
    private SFColorRGBA Color;
    private String bsK;
    private SFGUID FontGUID;

    hgg() {
        this.cd(258);
    }

    public SFVector2 HB() {
        return this.bsI;
    }

    public void setPosition(SFVector2 sFVector2) {
        this.bsI = sFVector2;
    }

    public int bpD() {
        return this.hWS;
    }

    public void zf(int n2) {
        this.hWS = n2;
    }

    public int bpE() {
        return this.hWT;
    }

    public void zg(int n2) {
        this.hWT = n2;
    }

    public boolean bpF() {
        return this.elI;
    }

    public void lg(boolean bl2) {
        this.elI = bl2;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public String bpG() {
        return this.bsK;
    }

    public void lC(String string) {
        this.bsK = string;
    }

    public int bpH() {
        return this.hWR;
    }

    public void zh(int n2) {
        this.hWR = n2;
    }

    public SFGUID Hy() {
        return this.FontGUID;
    }

    public void cw(SFGUID sFGUID) {
        this.FontGUID = sFGUID;
    }
}


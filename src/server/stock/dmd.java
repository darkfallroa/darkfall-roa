// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class dmd
extends lyx {
    public static final int evJ = 1;
    public static final int evK = 2;
    public static final int evL = 4;
    public static final int evM = 8;
    public static final int evN = 16;
    public static final int evO = 32;
    private int evP;
    private SFColorRGBA evQ;
    private SFColorRGBA evR;
    private float evS;
    private float evT;
    private String evU;
    private float evV;

    public dmd() {
        this.cd(1804);
    }

    public int arc() {
        return this.evP;
    }

    public void ol(int n2) {
        this.evP = n2;
    }

    public String ard() {
        return this.evU;
    }

    public void gF(String string) {
        this.evU = string;
    }

    public float are() {
        return this.evS;
    }

    public void eV(float f2) {
        this.evS = f2;
    }

    public float arf() {
        return this.evT;
    }

    public void eW(float f2) {
        this.evT = f2;
    }

    public float arg() {
        return this.evV;
    }

    public void eX(float f2) {
        this.evV = f2;
    }

    public SFColorRGBA arh() {
        return this.evQ;
    }

    public void F(SFColorRGBA sFColorRGBA) {
        this.evQ = sFColorRGBA;
    }

    public SFColorRGBA ari() {
        return this.evR;
    }

    public void G(SFColorRGBA sFColorRGBA) {
        this.evR = sFColorRGBA;
    }
}


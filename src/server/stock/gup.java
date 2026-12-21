// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gup
extends aeq {
    public static final int we = 1;
    public static final int hIP = 4;
    public static final int hIQ = 8;
    public static final int hIR = 16;
    public static final int hIS = 32;
    public static final int hIT = 64;
    private int hIU = 0;
    private SFGUID wp = null;
    private int[] hIV = null;
    private SFVector3[] hIW = null;
    private jei[] hIX = null;
    private int[] hIY = null;
    private float[] hIZ = null;
    private int hJa = 0;
    private int hJb = 0;

    gup() {
        this.cd(2053);
    }

    public int bkb() {
        return this.hIU;
    }

    public void xC(int n2) {
        this.hIU = n2;
    }

    public void fg(SFGUID sFGUID) {
        this.wp = sFGUID;
    }

    public SFGUID Tg() {
        return this.wp;
    }

    public void J(int[] nArray) {
        this.hIV = nArray;
    }

    public int[] bkc() {
        return this.hIV;
    }

    public void f(SFVector3[] sFVector3Array) {
        this.hIW = sFVector3Array;
    }

    public SFVector3[] bkd() {
        return this.hIW;
    }

    public void a(jei[] jeiArray) {
        this.hIX = jeiArray;
    }

    public jei[] bke() {
        return this.hIX;
    }

    public void K(int[] nArray) {
        this.hIY = nArray;
    }

    public int[] bkf() {
        return this.hIY;
    }

    public void g(float[] fArray) {
        this.hIZ = fArray;
    }

    public float[] bkg() {
        return this.hIZ;
    }

    public void xD(int n2) {
        this.hJa = n2;
    }

    public int bkh() {
        return this.hJa;
    }

    public void xE(int n2) {
        this.hJb = n2;
    }

    public int bki() {
        return this.hJb;
    }
}


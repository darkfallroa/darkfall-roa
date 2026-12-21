// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ahp
extends lub {
    public static int axx = 1;
    public static int axy = 2;
    public static int axz = 4;
    public static int axA = 8;
    public static int axB = 16;
    private int axC = 0;
    private SFGUID bT = null;
    private int lh = 0;
    private String Hj = null;
    private int dh = 0;
    private int axD = 0;
    private boolean axE = false;
    private boolean axF = false;

    ahp() {
        super(6913);
    }

    public void aZ(boolean bl2) {
        this.axF = bl2;
    }

    public boolean wa() {
        return this.axF;
    }

    public int wb() {
        return this.axC;
    }

    public void dJ(int n2) {
        this.axC = n2;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public int wc() {
        return this.lh;
    }

    public void dK(int n2) {
        this.lh = n2;
    }

    public String kG() {
        return this.Hj;
    }

    public void setShaderName(String string) {
        this.Hj = string;
    }

    public int aQ() {
        return this.dh;
    }

    public void p(int n2) {
        this.dh = n2;
    }

    public int wd() {
        return this.axD;
    }

    public void dL(int n2) {
        this.axD = n2;
    }

    public boolean we() {
        return this.axE;
    }

    public void ba(boolean bl2) {
        this.axE = bl2;
    }
}


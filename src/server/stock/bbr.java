// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bbr
extends eoj {
    public static final int bvI = 1;
    public static final int bvJ = 2;
    public static final int bvK = 4;
    public static final int pF = 8;
    public static final int bvL = 16;
    public static final int bvM = 32;
    public static final int bvN = 64;
    public static final int bvO = 128;
    public static final int bvP = 256;
    public static final int bvQ = 0;
    public static final int bvR = 1;
    private int bvS = 0;
    private int bvT = 0;
    private boolean bvU;
    private boolean jv;
    private boolean V;
    private boolean Active;
    private SFGUID dt;
    private double bvV;
    private String SetName;
    private int bvW;

    bbr() {
        this.cd(3079);
    }

    public int Ia() {
        return this.bvS;
    }

    public void gO(int n2) {
        this.bvS = n2;
    }

    public int Ib() {
        return this.bvT;
    }

    public void gP(int n2) {
        this.bvT = n2;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public SFGUID Ic() {
        return this.dt;
    }

    public void cy(SFGUID sFGUID) {
        this.dt = sFGUID;
    }

    public double Id() {
        return this.bvV;
    }

    public void I(double d2) {
        this.bvV = d2;
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }

    public boolean dO() {
        return this.jv;
    }

    public void o(boolean bl2) {
        this.jv = bl2;
    }

    public boolean Ie() {
        return this.bvU;
    }

    public void ca(boolean bl2) {
        this.bvU = bl2;
    }

    public String getSetName() {
        return this.SetName;
    }

    public void setSetName(String string) {
        this.SetName = string;
    }

    public int dN() {
        return this.bvW;
    }

    public void W(int n2) {
        this.bvW = n2;
    }
}


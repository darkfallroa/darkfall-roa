// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kxf
extends eoj {
    public static final int kOL = 1;
    public static final int kOM = 2;
    public static final int kON = 4;
    public static final int kOO = 8;
    public static final int kOP = 16;
    public static final int kOQ = 32;
    public static final int pF = 64;
    public static final int bvK = 128;
    protected int kOR = 0;
    protected double hT = 0.0;
    protected boolean Active = false;
    protected SFGUID kOS = null;
    protected boolean V = false;

    kxf() {
        this.cd(3073);
    }

    public double cid() {
        return this.hT;
    }

    public void bQ(double d2) {
        this.hT = d2;
    }

    public int cie() {
        return this.kOR;
    }

    public void It(int n2) {
        this.kOR = n2;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public SFGUID cif() {
        return this.kOS;
    }

    public void mw(SFGUID sFGUID) {
        this.kOS = sFGUID;
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }
}


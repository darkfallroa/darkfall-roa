// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class crr
extends gsv {
    public static final int dXM = 1;
    public static final int dXN = 2;
    public static final int dXO = 4;
    public static final int dXP = 8;
    private int dXQ;
    private boolean dXR;
    private boolean dXS;
    private int NC;
    public int dXT;
    public int dXU;

    public static crr f(sf sf2) {
        return (crr)sf2.bR(2);
    }

    crr() {
    }

    public boolean aiZ() {
        return this.dXS;
    }

    public void eN(boolean bl2) {
        this.dXS = bl2;
    }

    public int aja() {
        return this.dXQ;
    }

    public void mh(int n2) {
        this.dXQ = n2;
    }

    public int getCursorType() {
        return this.NC;
    }

    public void setCursorType(int n2) {
        this.NC = n2;
    }

    public boolean ajb() {
        return this.dXR;
    }

    public void setCursorVisible(boolean bl2) {
        this.dXR = bl2;
    }
}


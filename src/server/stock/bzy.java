// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bzy {
    public static final int drQ = 1;
    public static final int drR = 2;
    public static final int drS = 3;
    public static final int drT = 1;
    public static final int drU = 2;
    public static final int drV = 3;
    private String drW = "n/a";
    private hhc bA = null;
    private int drX = 0;
    private int drY = 0;
    private int drZ = 2;

    public void eW(String string) {
        this.drW = string;
    }

    public String getModuleName() {
        return this.drW;
    }

    public void a(hhc hhc2) {
        this.bA = hhc2;
    }

    public hhc aam() {
        return this.bA;
    }

    public void kA(int n2) {
        this.drX = n2;
    }

    public int aan() {
        return this.drX;
    }

    public void kB(int n2) {
        this.drY = n2;
    }

    public int aao() {
        return this.drY;
    }

    public int getDirection() {
        return this.drZ;
    }

    public void setDirection(int n2) {
        this.drZ = n2;
    }
}


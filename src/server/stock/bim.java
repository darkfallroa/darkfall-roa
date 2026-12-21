// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bim
extends gky {
    public static final int cuB = 0;
    public static final int WARNING_MESSAGE = 1;
    public static final int ERROR_MESSAGE = 2;
    public static final int cuC = 3;
    private String cuD = "No Status Message";
    private String cuE = "No title";
    private boolean cuF = false;
    private int bxp = 0;
    public boolean cuG = true;
    public int cuH = 0;
    public int cuI = 0;

    bim() {
        super(4098);
    }

    public String NI() {
        return this.cuD;
    }

    public void dQ(String string) {
        this.cuD = string;
    }

    public String NJ() {
        return this.cuE;
    }

    public void dR(String string) {
        this.cuE = string;
    }

    public boolean NK() {
        return this.cuF;
    }

    public void cL(boolean bl2) {
        this.cuF = bl2;
    }

    public int getMessageType() {
        return this.bxp;
    }

    public void setMessageType(int n2) {
        this.bxp = n2;
    }

    @Override
    public String toString() {
        return "<HTML><B>" + this.cuE + " :</B> " + this.cuD + "</HTML>";
    }
}


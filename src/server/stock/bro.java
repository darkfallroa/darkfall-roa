// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bro {
    public static final int cNw = 0;
    public static final int cNx = 1;
    public static final int cNy = 2;
    public static final int cNz = 3;
    public static final int cNA = 4;
    public static final int cNB = 5;
    public static final int cNC = 6;
    public static final int cND = 7;
    public static final int cNE = 8;
    public static final int cNF = 9;
    public static final int cNG = 10;
    public static final int cNH = 11;
    public static final int cNI = 12;
    public static final int cNJ = 13;
    public static final int cNK = 14;
    public static final int OP_READ = 1;
    public static final int OP_WRITE = 2;
    public static final int cNL = 3;
    private int FO;
    private SFGUID bT;
    private dox cNM;

    public dox Vz() {
        return this.cNM;
    }

    public void a(dox dox2) {
        this.cNM = dox2;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public int VA() {
        return this.FO;
    }

    public void iY(int n2) {
        this.FO = n2;
    }

    public String toString() {
        String string = null;
        if (this.cNM != null) {
            string = this.cNM.getClass().getSimpleName();
        }
        return "OperationType = " + this.FO + ", ObjectGUID = " + this.bT + ", Data class = " + string + ", Data = " + this.cNM;
    }
}


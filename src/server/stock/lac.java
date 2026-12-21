// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lac
extends gky {
    public static final int kSI = 1;
    public static final int kSJ = 2;
    public static final int kSK = 3;
    public static final int kSL = 4;
    public static final int kSM = 5;
    private int kSN = 0;
    private int hJj = 0;
    private SFGUID UG = null;

    lac() {
        super(4102);
    }

    public int cjC() {
        return this.kSN;
    }

    public void IE(int n2) {
        this.kSN = n2;
    }

    public SFGUID DV() {
        return this.UG;
    }

    public void mx(SFGUID sFGUID) {
        this.UG = sFGUID;
    }

    public int bkB() {
        return this.hJj;
    }

    public void xF(int n2) {
        this.hJj = n2;
    }
}


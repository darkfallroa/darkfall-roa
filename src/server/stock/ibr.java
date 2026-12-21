// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ibr
extends bxm {
    private int cW = -1;
    public static final int iIR = 0;
    public static final int iIS = 1;
    private SFGUID fqx = null;
    private SFGUID cT = null;

    ibr() {
        super(17934);
    }

    public int getResult() {
        return this.cW;
    }

    public void aM(int n2) {
        this.cW = n2;
    }

    public SFGUID aEe() {
        return this.cT;
    }

    public void ge(SFGUID sFGUID) {
        this.cT = sFGUID;
    }

    public SFGUID aEf() {
        return this.fqx;
    }

    public void gf(SFGUID sFGUID) {
        this.fqx = sFGUID;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class emx
extends ena
implements ekp {
    private int lge = -1;
    public static final int afpo = 0;
    public static final int afpp = 1;
    public static final int afpq = 2;
    public static final int afpr = 3;
    public static final int afps = 4;
    public static final int afpt = 5;
    private int afpu = -1;
    private SFGUID ldr = null;

    emx() {
        super(30210);
    }

    @Override
    public int hqo() {
        return this.lge;
    }

    @Override
    public void blt(int n) {
        this.lge = n;
    }

    public int kpk() {
        return this.afpu;
    }

    public void cic(int n) {
        this.afpu = n;
    }

    public SFGUID eeu() {
        return this.ldr;
    }

    public void akv(SFGUID sFGUID) {
        this.ldr = sFGUID;
    }
}


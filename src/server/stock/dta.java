// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dta
extends jnc
implements hbm {
    private int bu = -1;
    public static final int eDK = 0;
    public static final int eDL = 1;
    public static final int eDM = 2;
    public static final int eDN = 3;
    public static final int eDO = 4;
    public static final int eDP = 5;
    public static final int eDQ = 6;
    public static final int eDR = 7;
    public static final int eDS = 8;
    public int eDT = -1;
    public String Ui = null;
    public SFGUID abb = null;

    dta() {
        super(13924);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }
}


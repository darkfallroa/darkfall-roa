// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class tv
extends luw
implements hbm {
    private int bu = -1;
    public static int Rf = 1;
    public static int Rg = 1;
    private int ia;
    private SFGUID Rh = null;

    public tv() {
        super(10498);
    }

    public SFGUID ny() {
        return this.Rh;
    }

    public void aj(SFGUID sFGUID) {
        this.Rh = sFGUID;
    }

    public int getRequestType() {
        return this.ia;
    }

    public void cd(int n2) {
        this.ia = n2;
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


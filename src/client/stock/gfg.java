// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gfg
extends gga {
    private int agn = -1;
    public static final int aizx = 0;
    public static final int aizy = 1;
    private SFGUID aizw = null;
    private SFGUID stv = null;

    gfg() {
        super(17934);
    }

    public int kph() {
        return this.agn;
    }

    public void cib(int n) {
        this.agn = n;
    }

    public SFGUID lih() {
        return this.stv;
    }

    public void bid(SFGUID sFGUID) {
        this.stv = sFGUID;
    }

    public SFGUID lii() {
        return this.aizw;
    }

    public void bie(SFGUID sFGUID) {
        this.aizw = sFGUID;
    }
}


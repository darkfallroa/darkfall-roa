// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mgj
extends mge {
    public static final int bkgu = 1;
    public static final int bkgv = 2;
    public static final int bkgw = 4;
    public static final int bkgx = 8;
    public static final int bkgy = 16;
    public static final int bkgz = 32;
    public static final int bkha = 64;
    public static final int bkhb = 128;
    protected int bkhc = 0;
    protected double dbh = 0.0;
    protected boolean Active = false;
    protected SFGUID bkhd = null;
    protected boolean njs = false;

    mgj() {
        this.clt(3073);
    }

    public double kyp() {
        return this.dbh;
    }

    public void agl(double d) {
        this.dbh = d;
    }

    public int ran() {
        return this.bkhc;
    }

    public void dok(int n) {
        this.bkhc = n;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public SFGUID rao() {
        return this.bkhd;
    }

    public void bmc(SFGUID sFGUID) {
        this.bkhd = sFGUID;
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }
}


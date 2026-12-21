// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class kgr
extends jad {
    public SFGUID dt = null;
    public boolean kre = false;
    public boolean V = false;

    kgr() {
        this.cd(2304);
    }

    public SFGUID Ic() {
        return this.dt;
    }

    public void cy(SFGUID sFGUID) {
        this.dt = sFGUID;
    }

    public boolean caz() {
        return this.kre;
    }

    public void nE(boolean bl2) {
        this.kre = bl2;
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }
}


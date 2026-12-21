// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class mpb
extends mfr {
    public SFGUID evk = null;
    public boolean bmrl = false;
    public boolean njs = false;

    mpb() {
        this.clt(2304);
    }

    public SFGUID jaj() {
        return this.evk;
    }

    public void bbw(SFGUID sFGUID) {
        this.evk = sFGUID;
    }

    public boolean rmj() {
        return this.bmrl;
    }

    public void bnq(boolean bl) {
        this.bmrl = bl;
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }
}


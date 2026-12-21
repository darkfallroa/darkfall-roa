// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class mnf
extends mfr {
    public boolean njs = false;
    public boolean bmle = false;
    public SFGUID dhk = null;

    mnf() {
        this.clt(512);
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }

    public boolean rkp() {
        return this.bmle;
    }

    public void bni(boolean bl) {
        this.bmle = bl;
    }

    public SFGUID qkw() {
        return this.dhk;
    }

    public void bll(SFGUID sFGUID) {
        this.dhk = sFGUID;
    }
}


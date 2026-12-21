// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class mjq
extends mfr {
    protected SFGUID aaak = null;
    protected boolean njs = false;

    mjq() {
    }

    public void aaa(mjq mjq2) {
        this.aaak = mjq2.aaak;
        this.njs = mjq2.njs;
        super.aae(mjq2);
    }

    public SFGUID lig() {
        return this.aaak;
    }

    public void bic(SFGUID sFGUID) {
        this.aaak = sFGUID;
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }
}


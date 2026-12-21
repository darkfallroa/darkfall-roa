// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class mje
extends mfr {
    public SFGUID eer = null;

    mje() {
        this.clt(1024);
    }

    public void aaa(mje mje2) {
        this.eer = mje2.eer;
        super.aae(mje2);
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public SFGUID bsf() {
        return this.eer;
    }
}


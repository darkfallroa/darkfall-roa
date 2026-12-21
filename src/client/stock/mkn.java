// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class mkn
extends mfr {
    public SFGUID eer = null;

    mkn() {
        this.clt(3328);
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public void aaa(mkn mkn2) {
        this.eer = mkn2.eer;
        super.aae(mkn2);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class mnq
extends mfr {
    protected SFGUID eer = null;
    protected int gpt = -1;

    mnq() {
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public int grl() {
        return this.gpt;
    }

    public void alc(int n) {
        this.gpt = n;
    }
}


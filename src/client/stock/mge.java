// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mge
extends mfr {
    private SFGUID eer = null;
    private int gpt = 0;

    mge() {
        this.clt(3072);
    }

    public final SFGUID rai() {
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


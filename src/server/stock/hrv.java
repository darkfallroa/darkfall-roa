// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class hrv
extends jad {
    private SFGUID fVT = null;

    hrv() {
        this.cd(1280);
    }

    public SFGUID aMQ() {
        return this.fVT;
    }

    public void gH(SFGUID sFGUID) {
        this.fVT = sFGUID;
    }
}


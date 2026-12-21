// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class lmp
extends esw {
    protected final drx aZn;

    public lmp(drx drx2) {
        this.aZn = drx2;
    }

    public final drx bKm() {
        return this.aZn;
    }

    public final boolean isServerObject() {
        return this.aZn.isServerObject();
    }

    public void w(int n2) {
        dkh.c(5, "SFControllerManager", "notifyLifeModeChanged() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public void cF(int n2) {
        dkh.c(5, "SFControllerManager", "notifyPostureModeChanged() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public void bIP() {
    }

    public void bEA() {
    }
}


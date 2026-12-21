// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class bpz {
    public final SFGUID mfc;
    public int aft = 0;

    public bpz(SFGUID sFGUID) {
        assert (sFGUID != null);
        this.mfc = sFGUID;
    }

    public bpz() {
        this.mfc = null;
        this.aft = 0;
    }
}


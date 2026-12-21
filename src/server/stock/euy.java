// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class euy
extends acn {
    public boolean apc = false;
    public SFGUID RZ = null;

    euy() {
        super(24067);
    }

    public final boolean isExternal() {
        return this.apc;
    }

    public final void aQ(boolean bl2) {
        this.apc = bl2;
    }

    public final SFGUID aIA() {
        return this.RZ;
    }

    public final void gq(SFGUID sFGUID) {
        this.RZ = sFGUID;
    }
}


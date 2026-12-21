// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class eby
extends fil {
    public boolean apc;
    public SFGUID kp;

    eby() {
        super(26115);
    }

    public final boolean isExternal() {
        return this.apc;
    }

    public final void aQ(boolean bl2) {
        this.apc = bl2;
    }

    public final SFGUID ahS() {
        return this.kp;
    }

    public final void eF(SFGUID sFGUID) {
        this.kp = sFGUID;
    }
}


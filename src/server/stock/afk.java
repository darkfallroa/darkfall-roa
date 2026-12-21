// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class afk
extends ccu {
    public boolean apc;
    public SFGUID apd;

    afk() {
        super(25091);
    }

    public final boolean isExternal() {
        return this.apc;
    }

    public final void aQ(boolean bl2) {
        this.apc = bl2;
    }

    public final SFGUID vg() {
        return this.apd;
    }

    public final void bg(SFGUID sFGUID) {
        this.apd = sFGUID;
    }
}


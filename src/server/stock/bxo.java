// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bxo
extends cmn {
    public boolean apc;
    public SFGUID blE;

    bxo() {
        super(25859);
    }

    public final boolean isExternal() {
        return this.apc;
    }

    public final void aQ(boolean bl2) {
        this.apc = bl2;
    }

    public final SFGUID FH() {
        return this.blE;
    }

    public final void ca(SFGUID sFGUID) {
        this.blE = sFGUID;
    }
}


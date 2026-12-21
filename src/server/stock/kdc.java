// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kdc
extends amq {
    public boolean apc;
    public SFGUID fo;

    kdc() {
        super(25347);
    }

    public final boolean isExternal() {
        return this.apc;
    }

    public final void aQ(boolean bl2) {
        this.apc = bl2;
    }

    public final SFGUID bS() {
        return this.fo;
    }

    public final void k(SFGUID sFGUID) {
        this.fo = sFGUID;
    }
}


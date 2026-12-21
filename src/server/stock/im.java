// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class im
extends fwe {
    private boolean nP;
    private SFGUID bT;
    private int ObjectType;

    public im() {
        this.fdI = 521;
    }

    public final boolean isLoaded() {
        return this.nP;
    }

    public final void z(boolean bl2) {
        this.nP = bl2;
    }

    public final SFGUID aj() {
        return this.bT;
    }

    public final void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public final int getObjectType() {
        return this.ObjectType;
    }

    public final void setObjectType(int n2) {
        this.ObjectType = n2;
    }
}


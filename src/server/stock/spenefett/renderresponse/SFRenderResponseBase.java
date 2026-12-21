// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.renderresponse;

import spenefett.util.SFGUID;

public class SFRenderResponseBase {
    public int TQ;
    public SFGUID erA = SFGUID.DUMMY_GUID;
    public SFGUID ada = SFGUID.DUMMY_GUID;

    public final SFGUID GC() {
        return this.ada;
    }

    public final void i(SFGUID sFGUID) {
        this.ada = sFGUID;
    }

    public final SFGUID apR() {
        return this.erA;
    }

    public final void ft(SFGUID sFGUID) {
        this.erA = sFGUID;
    }

    public int apS() {
        return this.TQ;
    }
}


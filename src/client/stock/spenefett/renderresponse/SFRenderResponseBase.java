// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.renderresponse;

import spenefett.util.SFGUID;

public class SFRenderResponseBase {
    public int ago;
    public SFGUID dph = SFGUID.DUMMY_GUID;
    public SFGUID afs = SFGUID.DUMMY_GUID;

    public final SFGUID qzi() {
        return this.afs;
    }

    public final void blw(SFGUID sFGUID) {
        this.afs = sFGUID;
    }

    public final SFGUID qzj() {
        return this.dph;
    }

    public final void blx(SFGUID sFGUID) {
        this.dph = sFGUID;
    }

    public int abi() {
        return this.ago;
    }
}


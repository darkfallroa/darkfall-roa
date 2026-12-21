// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.resource.response;

import spenefett.util.SFGUID;

public class SFResourceResponseBase {
    protected int bmya = 0;
    protected SFGUID afs = null;

    public int rnu() {
        return this.bmya;
    }

    public SFGUID qvt() {
        return this.afs;
    }

    public void blu(SFGUID sFGUID) {
        this.afs = sFGUID;
    }
}


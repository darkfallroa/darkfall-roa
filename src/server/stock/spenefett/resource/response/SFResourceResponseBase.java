// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.resource.response;

import spenefett.util.SFGUID;

public class SFResourceResponseBase {
    protected int fuk = 0;
    protected SFGUID ada = null;

    public int aFn() {
        return this.fuk;
    }

    public SFGUID GC() {
        return this.ada;
    }

    public void i(SFGUID sFGUID) {
        this.ada = sFGUID;
    }
}


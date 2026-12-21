// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.middlewaremessage;

import spenefett.util.SFGUID;

public abstract class SFMiddlewareMessage {
    private int ajwp = 0;
    private SFGUID aok = null;
    private SFGUID ssa = null;

    private SFMiddlewareMessage() {
        this.ctw(256);
    }

    public SFMiddlewareMessage(int n) {
        this.ajwp = n;
    }

    public int log() {
        return this.ajwp;
    }

    public void ctw(int n) {
        this.ajwp = n;
    }

    public SFGUID aej() {
        return this.aok;
    }

    public void aal(SFGUID sFGUID) {
        this.aok = sFGUID;
    }

    public SFGUID ess() {
        return this.ssa;
    }

    public void bfa(SFGUID sFGUID) {
        this.ssa = sFGUID;
    }
}


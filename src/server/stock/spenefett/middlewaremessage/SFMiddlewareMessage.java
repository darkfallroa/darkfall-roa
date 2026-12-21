// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.middlewaremessage;

import spenefett.util.SFGUID;

public abstract class SFMiddlewareMessage {
    private int bxp = 0;
    private SFGUID gO = null;
    private SFGUID vj = null;

    private SFMiddlewareMessage() {
        this.setMessageType(256);
    }

    public SFMiddlewareMessage(int n2) {
        this.bxp = n2;
    }

    public int getMessageType() {
        return this.bxp;
    }

    public void setMessageType(int n2) {
        this.bxp = n2;
    }

    public SFGUID cC() {
        return this.gO;
    }

    public void l(SFGUID sFGUID) {
        this.gO = sFGUID;
    }

    public SFGUID alC() {
        return this.vj;
    }

    public void hD(SFGUID sFGUID) {
        this.vj = sFGUID;
    }
}


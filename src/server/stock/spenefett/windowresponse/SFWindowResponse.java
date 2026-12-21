// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.windowresponse;

import spenefett.util.SFGUID;

public class SFWindowResponse {
    protected int Type = 0;
    private SFGUID Lq;
    private SFGUID Lr;
    private int pq;
    private String ml;

    public int getErrorCode() {
        return this.pq;
    }

    public void bM(int n2) {
        this.pq = n2;
    }

    public String getErrorMessage() {
        return this.ml;
    }

    public void aJ(String string) {
        this.ml = string;
    }

    public SFGUID md() {
        return this.Lr;
    }

    public void W(SFGUID sFGUID) {
        this.Lr = sFGUID;
    }

    public SFGUID me() {
        return this.Lq;
    }

    public void X(SFGUID sFGUID) {
        this.Lq = sFGUID;
    }

    public int getType() {
        return this.Type;
    }
}


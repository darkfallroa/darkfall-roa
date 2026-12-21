// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.windowresponse;

import spenefett.util.SFGUID;

public class SFWindowResponse {
    protected int Type = 0;
    private SFGUID beiz;
    private SFGUID behm;
    private int aixi;
    private String fte;

    public int lrj() {
        return this.aixi;
    }

    public void cvd(int n) {
        this.aixi = n;
    }

    public String lai() {
        return this.fte;
    }

    public void avj(String string) {
        this.fte = string;
    }

    public SFGUID qkt() {
        return this.behm;
    }

    public void blk(SFGUID sFGUID) {
        this.behm = sFGUID;
    }

    public SFGUID qlh() {
        return this.beiz;
    }

    public void blm(SFGUID sFGUID) {
        this.beiz = sFGUID;
    }

    public int getType() {
        return this.Type;
    }
}


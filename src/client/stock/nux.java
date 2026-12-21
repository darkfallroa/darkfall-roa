// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.windowresponse.SFWindowResponse;

public class nux
extends SFWindowResponse {
    private SFGUID dhk;
    private int bein;
    private int aixb;

    public int qku() {
        return this.bein;
    }

    public void dkz(int n) {
        this.bein = n;
    }

    public int qkv() {
        return this.aixb;
    }

    public void dla(int n) {
        this.aixb = n;
    }

    public SFGUID qkw() {
        return this.dhk;
    }

    public void bll(SFGUID sFGUID) {
        this.dhk = sFGUID;
    }
}


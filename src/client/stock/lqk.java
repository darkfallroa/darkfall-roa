// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.inputresponse.SFInputResponse;
import spenefett.util.SFGUID;

public class lqk
extends SFInputResponse {
    private int aixb;
    private int bein;
    private SFGUID DeviceGUID;
    private SFGUID dhk;

    lqk() {
        this.Type = 2;
    }

    public SFGUID qks() {
        return this.DeviceGUID;
    }

    public void blj(SFGUID sFGUID) {
        this.DeviceGUID = sFGUID;
    }

    public int qku() {
        return this.bein;
    }

    public void dkz(int n) {
        this.bein = n;
    }

    public SFGUID qkw() {
        return this.dhk;
    }

    public void bll(SFGUID sFGUID) {
        this.dhk = sFGUID;
    }

    public int qkv() {
        return this.aixb;
    }

    public void dla(int n) {
        this.aixb = n;
    }
}


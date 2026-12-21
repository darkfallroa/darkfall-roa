// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.inputresponse.SFInputResponse;
import spenefett.util.SFGUID;

public class lqh
extends SFInputResponse {
    private SFGUID dhk;
    private SFGUID DeviceGUID;
    private int beix;
    private int euk;

    public SFGUID qks() {
        return this.DeviceGUID;
    }

    public void blj(SFGUID sFGUID) {
        this.DeviceGUID = sFGUID;
    }

    public int qle() {
        return this.beix;
    }

    public void dlj(int n) {
        this.beix = n;
    }

    public SFGUID qkw() {
        return this.dhk;
    }

    public void bll(SFGUID sFGUID) {
        this.dhk = sFGUID;
    }

    public int qlf() {
        return this.euk;
    }

    public void dlk(int n) {
        this.euk = n;
    }
}


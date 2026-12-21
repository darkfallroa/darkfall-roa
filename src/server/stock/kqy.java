// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.inputresponse.SFInputResponse;
import spenefett.util.SFGUID;

public class kqy
extends SFInputResponse {
    private int boU;
    private int boT;
    private SFGUID DeviceGUID;
    private SFGUID ab;

    kqy() {
        this.Type = 2;
    }

    public SFGUID Td() {
        return this.DeviceGUID;
    }

    public void dw(SFGUID sFGUID) {
        this.DeviceGUID = sFGUID;
    }

    public int Gn() {
        return this.boT;
    }

    public void gw(int n2) {
        this.boT = n2;
    }

    public SFGUID l() {
        return this.ab;
    }

    public void a(SFGUID sFGUID) {
        this.ab = sFGUID;
    }

    public int Go() {
        return this.boU;
    }

    public void gx(int n2) {
        this.boU = n2;
    }
}


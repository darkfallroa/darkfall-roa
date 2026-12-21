// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.inputresponse.SFInputResponse;
import spenefett.util.SFGUID;

public class bnj
extends SFInputResponse {
    private SFGUID ab;
    private SFGUID DeviceGUID;
    private int cFB;
    private int cFC;

    public SFGUID Td() {
        return this.DeviceGUID;
    }

    public void dw(SFGUID sFGUID) {
        this.DeviceGUID = sFGUID;
    }

    public int Te() {
        return this.cFB;
    }

    public void iA(int n2) {
        this.cFB = n2;
    }

    public SFGUID l() {
        return this.ab;
    }

    public void a(SFGUID sFGUID) {
        this.ab = sFGUID;
    }

    public int Tf() {
        return this.cFC;
    }

    public void iB(int n2) {
        this.cFC = n2;
    }
}


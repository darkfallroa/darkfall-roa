// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.inputresponse.SFInputResponse;
import spenefett.util.SFGUID;

public class etz
extends SFInputResponse {
    private SFGUID DeviceGUID;

    public SFGUID Td() {
        return this.DeviceGUID;
    }

    public void dw(SFGUID sFGUID) {
        this.DeviceGUID = sFGUID;
    }
}


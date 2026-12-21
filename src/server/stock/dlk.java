// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.SFInputDeviceInfo;
import spenefett.inputresponse.SFInputResponse;

public class dlk
extends SFInputResponse {
    SFInputDeviceInfo[] euL;

    dlk() {
        this.Type = 3;
    }

    public SFInputDeviceInfo[] aqF() {
        return this.euL;
    }

    public void a(SFInputDeviceInfo[] sFInputDeviceInfoArray) {
        this.euL = sFInputDeviceInfoArray;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.SFInputDeviceObject;
import spenefett.input.spenefett.SFDeviceDirectInput;
import spenefett.util.SFGUID;

public class loq
extends SFDeviceDirectInput {
    public final lox bedn;
    public final lox bedo;
    public final lox bedp;

    public loq(lpe lpe2, SFGUID sFGUID, ndf ndf2, String string, String string2, String string3, short s, short s2, int n, SFInputDeviceObject[] sFInputDeviceObjectArray) {
        super(lpe2, sFGUID, ndf2, string, string2, string3, s, s2, n, sFInputDeviceObjectArray);
        assert (string != null);
        this.bedn = (lox)this.bep("AXIS_X_0");
        this.bedo = (lox)this.bep("AXIS_Y_0");
        this.bedp = (lox)this.bep("AXIS_Z_0");
    }
}


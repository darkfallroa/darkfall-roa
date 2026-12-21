// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.SFInputDeviceObject;
import spenefett.util.SFGUID;

public class asx
extends fsu {
    public final akk bbl;
    public final akk bbm;
    public final akk bbn;

    public asx(asp asp2, SFGUID sFGUID, aps aps2, String string, String string2, String string3, short s2, short s3, int n2, SFInputDeviceObject[] sFInputDeviceObjectArray) {
        super(asp2, sFGUID, aps2, string, string2, string3, s2, s3, n2, sFInputDeviceObjectArray);
        assert (string != null);
        this.bbl = (akk)this.jD("AXIS_X_0");
        this.bbm = (akk)this.jD("AXIS_Y_0");
        this.bbn = (akk)this.jD("AXIS_Z_0");
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bpy
extends bpx {
    public String Title;
    public final String Caption;
    public final String[] mez;
    public int mfa = 1;
    public String mfb = null;

    public bpy(SFGUID sFGUID, double d, String string, String[] stringArray) {
        super(sFGUID, d);
        String[] stringArray2 = string.split("::");
        if (stringArray2.length > 1) {
            this.Title = stringArray2[0];
            string = stringArray2[1];
        }
        this.Caption = string;
        this.mez = stringArray;
    }

    private bpy() {
        this.Title = null;
        this.Caption = null;
        this.mez = null;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public final class ril {
    public SFVector3 Offset = new SFVector3();
    public SFColorRGBA Color = new SFColorRGBA(1.0f, 0.42f, 0.08f, 1.0f);
    public float Radius = 3.0f;
    public float zrr = 0.6f;
    public float cmzv = 0.0f;
    public float cmzw = 4.0f;
    public int bkxz = 64;

    public String toString() {
        return "Light " + String.valueOf(this.Color) + " radius " + this.Radius + " intensity " + this.zrr + " at " + String.valueOf(this.Offset) + (String)(this.cmzv > 0.0f ? " pulse " + this.cmzv + "/" + this.cmzw + "s" : "") + " colour number " + this.bkxz;
    }
}


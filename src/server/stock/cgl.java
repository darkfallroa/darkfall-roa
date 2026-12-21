// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class cgl {
    public String dDB = "";
    public String DisplayName;
    public double Duration = 0.0;
    public float lB = 0.0f;

    public cgl(String string, double d2, String string2, float f2) {
        this.dDB = string;
        this.Duration = d2;
        this.DisplayName = string2;
        this.lB = f2;
    }

    public String toString() {
        String string = this.DisplayName + "(" + this.dDB + ")";
        if (this.Duration != 0.0) {
            string = string + "(" + this.Duration + ")";
        }
        if (this.lB != 0.0f) {
            string = string + " Dist:" + this.lB;
        }
        return string;
    }
}


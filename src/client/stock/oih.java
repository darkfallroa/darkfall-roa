// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class oih {
    public String bxgh = "";
    public String DisplayName;
    public double Duration = 0.0;
    public float avy = 0.0f;

    public oih(String string, double d, String string2, float f) {
        this.bxgh = string;
        this.Duration = d;
        this.DisplayName = string2;
        this.avy = f;
    }

    public String toString() {
        String string = this.DisplayName + "(" + this.bxgh + ")";
        if (this.Duration != 0.0) {
            string = string + "(" + this.Duration + ")";
        }
        if (this.avy != 0.0f) {
            string = string + " Dist:" + this.avy;
        }
        return string;
    }
}


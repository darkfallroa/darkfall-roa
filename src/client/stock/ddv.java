// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ddv {
    public float uab;
    public String uac = "";
    public dea uad;
    public int uae;
    public float Probability = 0.0f;

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + Float.floatToIntBits(this.uab);
        n2 = 31 * n2 + (this.uad == null ? 0 : this.uad.hashCode());
        return n2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        ddv ddv2 = (ddv)object;
        if (Float.floatToIntBits(this.uab) != Float.floatToIntBits(ddv2.uab)) {
            return false;
        }
        return !(this.uad == null ? ddv2.uad != null : !this.uad.equals(ddv2.uad));
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class jra {
    public float jOm = 0.0f;
    public float jOn = 0.0f;
    public float jOo = 0.0f;
    public float jOp = 0.0f;
    public float jOq = 0.0f;
    public float jOr = 0.0f;

    public SFVector3 bTK() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = this.jOm + (this.jOp - this.jOm) / 2.0f;
        sFVector3.y = this.jOn + (this.jOq - this.jOn) / 2.0f;
        sFVector3.z = this.jOo + (this.jOr - this.jOo) / 2.0f;
        return sFVector3;
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + Float.floatToIntBits(this.jOp);
        n3 = 31 * n3 + Float.floatToIntBits(this.jOq);
        n3 = 31 * n3 + Float.floatToIntBits(this.jOr);
        n3 = 31 * n3 + Float.floatToIntBits(this.jOm);
        n3 = 31 * n3 + Float.floatToIntBits(this.jOn);
        n3 = 31 * n3 + Float.floatToIntBits(this.jOo);
        return n3;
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
        jra jra2 = (jra)object;
        if (Float.floatToIntBits(this.jOp) != Float.floatToIntBits(jra2.jOp)) {
            return false;
        }
        if (Float.floatToIntBits(this.jOq) != Float.floatToIntBits(jra2.jOq)) {
            return false;
        }
        if (Float.floatToIntBits(this.jOr) != Float.floatToIntBits(jra2.jOr)) {
            return false;
        }
        if (Float.floatToIntBits(this.jOm) != Float.floatToIntBits(jra2.jOm)) {
            return false;
        }
        if (Float.floatToIntBits(this.jOn) != Float.floatToIntBits(jra2.jOn)) {
            return false;
        }
        return Float.floatToIntBits(this.jOo) == Float.floatToIntBits(jra2.jOo);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class cfo {
    public float osx = 0.0f;
    public float osy = 0.0f;
    public float osz = 0.0f;
    public float ota = 0.0f;
    public float otb = 0.0f;
    public float otc = 0.0f;

    public SFVector3 fub() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = this.osx + (this.ota - this.osx) / 2.0f;
        sFVector3.y = this.osy + (this.otb - this.osy) / 2.0f;
        sFVector3.z = this.osz + (this.otc - this.osz) / 2.0f;
        return sFVector3;
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + Float.floatToIntBits(this.ota);
        n2 = 31 * n2 + Float.floatToIntBits(this.otb);
        n2 = 31 * n2 + Float.floatToIntBits(this.otc);
        n2 = 31 * n2 + Float.floatToIntBits(this.osx);
        n2 = 31 * n2 + Float.floatToIntBits(this.osy);
        n2 = 31 * n2 + Float.floatToIntBits(this.osz);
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
        cfo cfo2 = (cfo)object;
        if (Float.floatToIntBits(this.ota) != Float.floatToIntBits(cfo2.ota)) {
            return false;
        }
        if (Float.floatToIntBits(this.otb) != Float.floatToIntBits(cfo2.otb)) {
            return false;
        }
        if (Float.floatToIntBits(this.otc) != Float.floatToIntBits(cfo2.otc)) {
            return false;
        }
        if (Float.floatToIntBits(this.osx) != Float.floatToIntBits(cfo2.osx)) {
            return false;
        }
        if (Float.floatToIntBits(this.osy) != Float.floatToIntBits(cfo2.osy)) {
            return false;
        }
        return Float.floatToIntBits(this.osz) == Float.floatToIntBits(cfo2.osz);
    }
}


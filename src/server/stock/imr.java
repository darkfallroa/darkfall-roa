// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class imr {
    public int ResourceType = 0;
    public int jW = 0;
    public int eqC = 0;
    public int eqB = 0;
    public float Probability = 0.0f;
    public dsy[] jZ = null;
    public s[] iXz = null;
    public imr[] iXA = null;

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + Arrays.hashCode(this.jZ);
        n3 = 31 * n3 + Arrays.hashCode(this.iXA);
        n3 = 31 * n3 + Arrays.hashCode(this.iXz);
        n3 = 31 * n3 + this.eqC;
        n3 = 31 * n3 + this.eqB;
        n3 = 31 * n3 + Float.floatToIntBits(this.Probability);
        n3 = 31 * n3 + this.jW;
        n3 = 31 * n3 + this.ResourceType;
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
        imr imr2 = (imr)object;
        if (this.ResourceType != imr2.ResourceType) {
            return false;
        }
        if (this.jW != imr2.jW) {
            return false;
        }
        if (this.eqC != imr2.eqC) {
            return false;
        }
        if (this.eqB != imr2.eqB) {
            return false;
        }
        if (Float.floatToIntBits(this.Probability) != Float.floatToIntBits(imr2.Probability)) {
            return false;
        }
        if (!Arrays.equals(this.jZ, imr2.jZ)) {
            return false;
        }
        if (!Arrays.equals(this.iXA, imr2.iXA)) {
            return false;
        }
        return Arrays.equals(this.iXz, imr2.iXz);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLootableItemInfo: ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("'");
        if (this.jW > 0) {
            stringBuilder.append(" Quantity=");
            stringBuilder.append(this.jW);
        } else {
            stringBuilder.append(" MaxQuantity=");
            stringBuilder.append(this.eqC);
            stringBuilder.append(" MinQuantity=");
            stringBuilder.append(this.eqB);
        }
        stringBuilder.append(" Probability=");
        stringBuilder.append(this.Probability);
        return stringBuilder.toString();
    }
}


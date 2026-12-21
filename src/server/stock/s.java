// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class s {
    public int AttributeType = 0;
    public int P = 0;
    public float Q = 0.0f;

    public String getAttributeName() {
        return nc.bg(this.AttributeType);
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + this.AttributeType;
        n3 = 31 * n3 + Float.floatToIntBits(this.Q);
        n3 = 31 * n3 + this.P;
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
        s s2 = (s)object;
        if (this.AttributeType != s2.AttributeType) {
            return false;
        }
        if (Float.floatToIntBits(this.Q) != Float.floatToIntBits(s2.Q)) {
            return false;
        }
        return this.P == s2.P;
    }

    public kop i() {
        if (this.AttributeType == 1616) {
            kop kop2 = (kop)hsj.bvQ().get(this.P);
            if (kop2 == null) {
                dkh.c(5, "SFEnchantmentAttributeInfo", "getRecipe() Could not find transmutation recipe with type=" + this.P);
                return null;
            }
            return kop2;
        }
        kop kop3 = (kop)hsj.bvP().get(this.P);
        if (kop3 == null) {
            dkh.c(5, "SFEnchantmentAttributeInfo", "getRecipe() Could not find enchantment recipe with type=" + this.P);
            return null;
        }
        return kop3;
    }
}


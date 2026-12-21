// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGamelogicInfo;

public class ddq {
    public int AttributeType = 0;
    public int twq = 0;
    public float cxh = 0.0f;

    public String getAttributeName() {
        return SFAttributeTypes.adx(this.AttributeType);
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + this.AttributeType;
        n2 = 31 * n2 + Float.floatToIntBits(this.cxh);
        n2 = 31 * n2 + this.twq;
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
        ddq ddq2 = (ddq)object;
        if (this.AttributeType != ddq2.AttributeType) {
            return false;
        }
        if (Float.floatToIntBits(this.cxh) != Float.floatToIntBits(ddq2.cxh)) {
            return false;
        }
        return this.twq == ddq2.twq;
    }

    public dej ifn() {
        if (this.AttributeType == 1616) {
            dej dej2 = (dej)SFGamelogicInfo.sce().get(this.twq);
            if (dej2 == null) {
                nhv.aav(5, "SFEnchantmentAttributeInfo", "getRecipe() Could not find transmutation recipe with type=" + this.twq);
                return null;
            }
            return dej2;
        }
        dej dej3 = (dej)SFGamelogicInfo.scd().get(this.twq);
        if (dej3 == null) {
            nhv.aav(5, "SFEnchantmentAttributeInfo", "getRecipe() Could not find enchantment recipe with type=" + this.twq);
            return null;
        }
        return dej3;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hou
implements Comparable {
    public static final float itD = 10.0f;
    public int ResourceType = 0;
    public int jW = 0;
    public float itE = 0.0f;

    public final String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public int compareTo(Object object) {
        if (object instanceof hou) {
            hou hou2 = (hou)object;
            if (this.ResourceType < hou2.ResourceType) {
                return -1;
            }
            if (this.ResourceType == hou2.ResourceType) {
                return 0;
            }
            return 1;
        }
        return -1;
    }

    public hou btL() {
        hou hou2 = new hou();
        hou2.ResourceType = this.ResourceType;
        hou2.jW = this.jW;
        hou2.itE = this.itE;
        return hou2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFIngredient: ResourceName='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.jW);
        stringBuilder.append(" FractionLoss=");
        stringBuilder.append(this.itE);
        return stringBuilder.toString();
    }
}


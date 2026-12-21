// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ecf {
    public final int ResourceType;
    public final float fea;
    public final float feb;

    public ecf(int n2, float f2, float f3) {
        this.ResourceType = n2;
        this.fea = f2;
        this.feb = f3;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectDistanceConstraint: ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' RepairDistance=");
        stringBuilder.append(this.fea);
        stringBuilder.append(" UsableDistance=");
        stringBuilder.append(this.feb);
        return stringBuilder.toString();
    }
}


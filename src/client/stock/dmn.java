// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dmn {
    public final int xot;
    public final float xou;
    public final float xov;

    public dmn(int n, float f, float f2) {
        this.xot = n;
        this.xou = f;
        this.xov = f2;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.xot);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectDistanceConstraint: ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' RepairDistance=");
        stringBuilder.append(this.xou);
        stringBuilder.append(" UsableDistance=");
        stringBuilder.append(this.xov);
        return stringBuilder.toString();
    }
}


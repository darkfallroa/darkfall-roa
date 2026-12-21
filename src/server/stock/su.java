// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class su {
    public int ResourceType = 0;
    public float Ox = 0.0f;
    public int[] Oy = null;

    public boolean bT(int n2) {
        int n3 = this.Oy.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.Oy[i2] != n2) continue;
            return true;
        }
        return false;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFThrowableWeaponInfo: ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' AreaDuration=");
        stringBuilder.append(this.Ox);
        stringBuilder.append(" [");
        int n2 = this.Oy.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(this.bU(this.Oy[i2]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private String bU(int n2) {
        return hsj.bvK().getName(n2);
    }
}


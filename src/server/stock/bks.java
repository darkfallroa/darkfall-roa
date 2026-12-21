// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bks {
    public int cAv = 0;
    public String cAw = null;
    public int[] ResourceTypes = null;
    private static dux ResourceTree = hsj.bvJ();

    public boolean im(int n2) {
        assert (this.ResourceTypes != null);
        int n3 = this.ResourceTypes.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!ResourceTree.isDescendant(n2, this.ResourceTypes[i2])) continue;
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFTargetGroup: GroupName='");
        stringBuilder.append(this.cAw);
        stringBuilder.append("' Resources=[");
        int n2 = this.ResourceTypes.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(ResourceTree.getName(this.ResourceTypes[i2]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}


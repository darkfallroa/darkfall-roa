// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dnw {
    public int xtl = 0;
    public String xtm = null;
    public int[] ResourceTypes = null;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public boolean cbr(int n) {
        assert (this.ResourceTypes != null);
        int n2 = this.ResourceTypes.length;
        for (int i = 0; i < n2; ++i) {
            if (!ResourceTree.adz(n, this.ResourceTypes[i])) continue;
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFTargetGroup: GroupName='");
        stringBuilder.append(this.xtm);
        stringBuilder.append("' Resources=[");
        int n = this.ResourceTypes.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(ResourceTree.dww(this.ResourceTypes[i]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}


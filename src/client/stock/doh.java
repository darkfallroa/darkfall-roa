// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class doh {
    public int ResourceType = 0;
    public float xub = 0.0f;
    public int[] xuc = null;

    public boolean cbs(int n) {
        int n2 = this.xuc.length;
        for (int i = 0; i < n2; ++i) {
            if (this.xuc[i] != n) continue;
            return true;
        }
        return false;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFThrowableWeaponInfo: ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' AreaDuration=");
        stringBuilder.append(this.xub);
        stringBuilder.append(" [");
        int n = this.xuc.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(this.alj(this.xuc[i]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private String alj(int n) {
        return SFGamelogicInfo.sbz().dww(n);
    }
}


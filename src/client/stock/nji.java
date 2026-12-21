// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;

public class nji {
    public int ResourceType = 0;
    public int[] btpx = null;

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String cch(int n) {
        return SFSpecialEffectConstants.cch(n);
    }

    public String toString() {
        assert (this.ResourceType > 0);
        assert (this.btpx != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Resource='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' SpecialEffects=[");
        int n = this.btpx.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(this.cch(this.btpx[i]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}


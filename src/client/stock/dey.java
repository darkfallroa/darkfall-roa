// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dey {
    public final dez vks;
    public final int[] vkt;

    public dey(dez dez2, int[] nArray) {
        this.vks = dez2;
        this.vkt = nArray;
    }

    public String toString() {
        assert (this.vks != null);
        assert (this.vkt != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFWorkStationInfo: Key=[");
        stringBuilder.append(this.vks);
        stringBuilder.append("] Roots=[");
        int n = this.vkt.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(SFGamelogicInfo.sby().dww(this.vkt[i]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}


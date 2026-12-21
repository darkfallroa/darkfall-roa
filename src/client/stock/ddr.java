// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class ddr
implements Comparable {
    public int ResourceType = 0;
    public int hij = 0;
    public int gjm = 0;
    public boolean twr = false;
    public int tws = 0;
    public afm[] caq = null;
    public ddr[] twt = new ddr[0];
    public int gpd = 0;
    public String tvw = "";

    public int compareTo(Object object) {
        if (object instanceof ddr) {
            ddr ddr2 = (ddr)object;
            if (this.tws < ddr2.tws) {
                return -1;
            }
            if (this.tws > ddr2.tws) {
                return 1;
            }
            return this.getResourceName().compareTo(ddr2.getResourceName());
        }
        nhv.aav(5, "SFEquipmentItem", "compareTo() Invalid object: " + object.getClass().getName());
        assert (false);
        return 1;
    }

    public ddr ifo() {
        ddr ddr2 = new ddr();
        ddr2.ResourceType = this.ResourceType;
        ddr2.gjm = this.gjm;
        ddr2.twr = this.twr;
        ddr2.tws = this.tws;
        if (this.caq != null) {
            afm[] afmArray = new afm[this.caq.length];
            int n = this.caq.length;
            for (int i = 0; i < n; ++i) {
                afmArray[i] = this.caq[i].anj();
            }
            ddr2.caq = afmArray;
        }
        return ddr2;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("  ");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("  ");
        stringBuilder.append(this.gjm);
        if (this.twr) {
            stringBuilder.append("   (attached)");
        }
        stringBuilder.append("  ");
        stringBuilder.append(this.tws);
        return stringBuilder.toString();
    }
}


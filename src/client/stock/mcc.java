// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class mcc
extends mbb {
    public String bjcx;
    public int hij = 0;
    public afm[] onv;
    public float hik = 0.0f;
    public String ont;
    public String onu;
    public int gpd;
    public int gjm;
    public int gpe = -1;
    public int bjcy = -1;
    public boolean gph = true;
    public SFGUID ili;
    public mcc bjcz;
    public mcc[] bjda;
    public afm[] caq;

    public int aaa(TreeSet treeSet) {
        int n = 0;
        if (treeSet == null) {
            treeSet = ner.rzu();
        }
        boolean bl = false;
        if (this.bjda != null) {
            int n2;
            for (n2 = 0; n2 < this.bjda.length; ++n2) {
                int n3;
                if (this.bjda[n2] == null) continue;
                njb njb2 = (njb)SFGamelogicInfo.sby().brf(this.bjda[n2].bjcx);
                if (njb2 != null && SFResourceConstants.buf(njb2.getType())) {
                    ++n;
                }
                if ((n3 = this.bjda[n2].gpd & Integer.MAX_VALUE) == 0) {
                    bl = true;
                } else if (treeSet.contains(n3)) {
                    nhv.aav(5, "SFPersistenceStorageObjectInventoryItem", "validatePersistenceIDs(): Zeroing duplicate persistent id: " + String.valueOf(this.bjda[n2]));
                    n3 = 0;
                    bl = true;
                } else {
                    treeSet.add(n3);
                }
                this.bjda[n2].gpd = n3 != 0 ? n3 | Integer.MIN_VALUE : 0;
                n += this.bjda[n2].aaa(treeSet);
            }
            if (bl) {
                n2 = 1;
                if (!treeSet.isEmpty()) {
                    n2 = (Integer)treeSet.last() + 1;
                }
                for (int i = 0; i < this.bjda.length; ++i) {
                    if (this.bjda[i] == null || (this.bjda[i].gpd & Integer.MAX_VALUE) != 0) continue;
                    treeSet.add(n2);
                    this.bjda[i].gpd = Integer.MIN_VALUE | n2++;
                }
            }
        }
        return n;
    }

    public String toString() {
        return "ResourceType = " + this.bjcx + ", Quantity = " + this.gjm + ", ItemGUID = " + String.valueOf(this.ili);
    }
}


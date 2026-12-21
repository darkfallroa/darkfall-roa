// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeSet;
import spenefett.util.SFGUID;

public class lwx
extends dox {
    public String lzY;
    public int ka;
    public int jW;
    public int cRt = -1;
    public boolean cRu = true;
    public SFGUID Mb;
    public lwx lzZ;
    public lwx[] lAa;
    public dsy[] jZ;

    public int a(TreeSet treeSet) {
        int n2 = 0;
        if (treeSet == null) {
            treeSet = kvs.cgK();
        }
        boolean bl2 = false;
        if (this.lAa != null) {
            int n3;
            for (n3 = 0; n3 < this.lAa.length; ++n3) {
                int n4;
                if (this.lAa[n3] == null) continue;
                cex cex2 = (cex)hsj.bvJ().hv(this.lAa[n3].lzY);
                if (cex2 != null && lft.Kg(cex2.getType())) {
                    ++n2;
                }
                if ((n4 = this.lAa[n3].ka & Integer.MAX_VALUE) == 0) {
                    bl2 = true;
                } else if (treeSet.contains(n4)) {
                    dkh.c(5, "SFPersistenceStorageObjectInventoryItem", "validatePersistenceIDs(): Zeroing duplicate persistent id: " + this.lAa[n3]);
                    n4 = 0;
                    bl2 = true;
                } else {
                    treeSet.add(n4);
                }
                this.lAa[n3].ka = n4 != 0 ? n4 | Integer.MIN_VALUE : 0;
                n2 += this.lAa[n3].a(treeSet);
            }
            if (bl2) {
                n3 = 1;
                if (!treeSet.isEmpty()) {
                    n3 = (Integer)treeSet.last() + 1;
                }
                for (int i2 = 0; i2 < this.lAa.length; ++i2) {
                    if (this.lAa[i2] == null || (this.lAa[i2].ka & Integer.MAX_VALUE) != 0) continue;
                    treeSet.add(n3);
                    this.lAa[i2].ka = Integer.MIN_VALUE | n3++;
                }
            }
        }
        return n2;
    }

    public String toString() {
        return "ResourceType = " + this.lzY + ", Quantity = " + this.jW + ", ItemGUID = " + this.Mb;
    }
}


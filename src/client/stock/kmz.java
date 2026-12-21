// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;

final class kmz
implements klw {
    final cdi azbm;
    final cec azbn;
    final List azbo;
    final float zbg;
    final Map azbp;

    kmz(cdi cdi2, cec cec2, List list, float f, Map map2) {
        this.azbm = cdi2;
        this.azbn = cec2;
        this.azbo = list;
        this.zbg = f;
        this.azbp = map2;
    }

    @Override
    public void aad(ekm ekm2) {
        int n = 0;
        for (kma kma2 : this.azbo) {
            n += kma2.aoqg;
        }
        if (!this.azbn.abi(this.azbm)) {
            nhv.aav(5, "SFLootSplitHandler", "CRITICAL ITEM LOSS during combine rollback - itemGUID=" + String.valueOf(this.azbm.getGUID()) + " RT=" + this.azbm.getResourceType() + " qty=" + this.azbm.byd() + " - GM RECOVERY NEEDED");
            return;
        }
        if (ekm2 != null) {
            ekm2.aoi(this.azbm.getGUID());
        }
        klt.aaa(this.azbo, n, this.azbm.getResourceType(), this.zbg, this.azbp, ekm2);
    }
}


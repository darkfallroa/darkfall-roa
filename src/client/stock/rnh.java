// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFMapLootAlwaysShownConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public final class rnh {
    public static final float cone = 0.1f;

    private rnh() {
    }

    public static boolean abw(int n, float f) {
        return rnh.aaa(n, f, SFGamelogicInfo.sby(), SFGamelogicInfo.yrq());
    }

    public static boolean aaa(int n, float f, SFListItemTree sFListItemTree, SFMapLootAlwaysShownConfig sFMapLootAlwaysShownConfig) {
        if (n <= 0 || !(f > 0.0f)) {
            return false;
        }
        if (f > 0.1f) {
            return true;
        }
        return rnh.aaa(n, sFListItemTree, sFMapLootAlwaysShownConfig);
    }

    public static boolean aaa(int n, SFListItemTree sFListItemTree, SFMapLootAlwaysShownConfig sFMapLootAlwaysShownConfig) {
        if (sFListItemTree == null || sFMapLootAlwaysShownConfig == null || n <= 0) {
            return false;
        }
        Set set2 = sFMapLootAlwaysShownConfig.getResolvedTypes(sFListItemTree);
        for (Integer n2 : set2) {
            if (!sFListItemTree.adz(n, n2)) continue;
            return true;
        }
        return false;
    }
}


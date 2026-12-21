// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.regions.SFFactionRegion;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegion;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegionTilesConfig;
import spenefett.gamelogic.framework.market.SFMarketRegionExemptionConfig;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public final class qzu {
    public static final String ckml = SFRegion.SEA.getConfigKey();
    private static final String ckmm = "market_region_";

    private qzu() {
    }

    public static String cfz(String string) {
        return qzu.aaa(string, SFGamelogicInfo.sew());
    }

    public static String aaa(String string, SFRegionTilesConfig sFRegionTilesConfig) {
        if (string == null || sFRegionTilesConfig == null) {
            return null;
        }
        String string2 = string.trim();
        if (string2.isEmpty()) {
            return null;
        }
        SFRegion sFRegion = sFRegionTilesConfig.getClanRegionForTile(string2);
        if (sFRegion != null) {
            return sFRegion.getConfigKey();
        }
        SFFactionRegion sFFactionRegion = sFRegionTilesConfig.getFactionRegionForTile(string2);
        if (sFFactionRegion != null) {
            return sFFactionRegion.getConfigKey();
        }
        return null;
    }

    public static String ame(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return null;
        }
        String string = SFDarkfallConfig.ajj(sFVector3);
        if (string == null || string.isEmpty() || "out_of_bounds".equals(string)) {
            return null;
        }
        return qzu.cfz(string);
    }

    public static boolean aeo(String string, String string2) {
        return string != null && string2 != null && string.equals(string2);
    }

    public static String cga(String string) {
        if (string == null || string.trim().isEmpty()) {
            return "market_region_unknown";
        }
        return ckmm + string.toLowerCase(Locale.ROOT);
    }

    public static boolean abc(int n, String string, String string2) {
        return qzu.aaa(n, string, string2, SFGamelogicInfo.sby(), SFGamelogicInfo.wag(), SFGamelogicInfo.sew());
    }

    public static boolean aaa(int n, String string, String string2, SFListItemTree sFListItemTree, SFMarketRegionExemptionConfig sFMarketRegionExemptionConfig, SFRegionTilesConfig sFRegionTilesConfig) {
        if (string2 == null || string2.trim().isEmpty()) {
            return true;
        }
        if (qzu.aaa(n, sFListItemTree, sFMarketRegionExemptionConfig)) {
            return true;
        }
        return qzu.aeo(qzu.aaa(string, sFRegionTilesConfig), string2);
    }

    public static boolean eqz(int n) {
        return qzu.aaa(n, SFGamelogicInfo.sby(), SFGamelogicInfo.wag());
    }

    public static boolean aaa(int n, SFListItemTree sFListItemTree, SFMarketRegionExemptionConfig sFMarketRegionExemptionConfig) {
        if (sFListItemTree == null || sFMarketRegionExemptionConfig == null || n <= 0) {
            return false;
        }
        Set set2 = sFMarketRegionExemptionConfig.getResolvedTypes(sFListItemTree);
        for (Integer n2 : set2) {
            if (!sFListItemTree.adz(n, n2)) continue;
            return true;
        }
        return false;
    }
}


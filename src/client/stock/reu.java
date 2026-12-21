// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.IdentityHashMap;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegionTilesConfig;
import spenefett.gamelogic.framework.market.SFMarketRegionExemptionConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public final class reu {
    public static final BigDecimal cmfn = new BigDecimal(".08");
    public static final BigDecimal cmfo = new BigDecimal(".10");
    public static final BigDecimal cmfp = new BigDecimal(".01");
    public static final BigDecimal cmfq = new BigDecimal("30");

    private reu() {
    }

    public static BigDecimal wng() {
        return reu.aaa(SFGamelogicInfo.wag());
    }

    public static BigDecimal aaa(SFMarketRegionExemptionConfig sFMarketRegionExemptionConfig) {
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2 = reu.aaa(sFMarketRegionExemptionConfig != null ? sFMarketRegionExemptionConfig.getCrossRegionTaxRate() : null, cmfn);
        if (bigDecimal2.compareTo(bigDecimal = reu.aab(sFMarketRegionExemptionConfig)) > 0) {
            bigDecimal2 = bigDecimal;
        }
        return bigDecimal2;
    }

    public static BigDecimal aaa(SFMarketRegionExemptionConfig sFMarketRegionExemptionConfig, int n) {
        BigDecimal bigDecimal = reu.aaa(sFMarketRegionExemptionConfig);
        if (n < 0) {
            return bigDecimal;
        }
        BigDecimal bigDecimal2 = reu.aaa(sFMarketRegionExemptionConfig != null ? sFMarketRegionExemptionConfig.getCrossRegionMinTaxRate() : null, cmfp);
        if (bigDecimal2.compareTo(bigDecimal) > 0) {
            bigDecimal2 = bigDecimal;
        }
        BigDecimal bigDecimal3 = reu.cir(sFMarketRegionExemptionConfig != null ? sFMarketRegionExemptionConfig.getCrossRegionFullRateKm() : null);
        BigDecimal bigDecimal4 = bigDecimal.multiply(new BigDecimal(n)).divide(bigDecimal3, 3, RoundingMode.HALF_UP);
        if (bigDecimal4.compareTo(bigDecimal2) < 0) {
            bigDecimal4 = bigDecimal2;
        }
        if (bigDecimal4.compareTo(bigDecimal) > 0) {
            bigDecimal4 = bigDecimal;
        }
        return bigDecimal4;
    }

    public static BigDecimal wnh() {
        return reu.aab(SFGamelogicInfo.wag());
    }

    public static BigDecimal aab(SFMarketRegionExemptionConfig sFMarketRegionExemptionConfig) {
        BigDecimal bigDecimal = reu.aaa(sFMarketRegionExemptionConfig != null ? sFMarketRegionExemptionConfig.getMaxTotalTaxRate() : null, cmfo);
        BigDecimal bigDecimal2 = bigDecimal.subtract(SFMarketConstants.exw);
        return bigDecimal2.signum() < 0 ? BigDecimal.ZERO : bigDecimal2;
    }

    public static BigDecimal aaa(int n, String string, SFVector3 sFVector3) {
        return reu.aaa(n, string, qzu.ame(sFVector3), sFVector3);
    }

    public static BigDecimal aaa(int n, String string, String string2, SFVector3 sFVector3) {
        return reu.aaa(n, string, string2, SFMarketConstants.aae(sFVector3, string), SFGamelogicInfo.sby(), SFGamelogicInfo.wag(), SFGamelogicInfo.sew());
    }

    public static BigDecimal aaa(int n, String string, String string2, int n2, SFListItemTree sFListItemTree, SFMarketRegionExemptionConfig sFMarketRegionExemptionConfig, SFRegionTilesConfig sFRegionTilesConfig) {
        if (qzu.aaa(n, sFListItemTree, sFMarketRegionExemptionConfig)) {
            return BigDecimal.ZERO;
        }
        if (qzu.aeo(qzu.aaa(string, sFRegionTilesConfig), string2)) {
            return BigDecimal.ZERO;
        }
        return reu.aaa(sFMarketRegionExemptionConfig, n2);
    }

    public static BigDecimal aaa(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        if (bigDecimal == null || bigDecimal2 == null || bigDecimal2.signum() <= 0) {
            return BigDecimal.ZERO;
        }
        return bigDecimal.multiply(bigDecimal2);
    }

    public static BigDecimal aal(BigDecimal bigDecimal) {
        return SFMarketConstants.exw.add(bigDecimal != null ? bigDecimal : BigDecimal.ZERO);
    }

    public static BigDecimal aaa(azu azu2, boolean bl, SFVector3 sFVector3) {
        return reu.aaa(azu2, bl, sFVector3, qzu.ame(sFVector3));
    }

    public static BigDecimal aaa(azu azu2, boolean bl, SFVector3 sFVector3, String string) {
        BigDecimal bigDecimal;
        if (azu2 == null || azu2.hil == null) {
            return null;
        }
        try {
            bigDecimal = new BigDecimal(azu2.hil.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        BigDecimal bigDecimal2 = reu.aaa(azu2.ResourceType, azu2.hii, string, sFVector3);
        if (bl) {
            BigDecimal bigDecimal3 = sFVector3 != null && azu2.hii != null ? SFMarketConstants.aaa(sFVector3, azu2.hii, bigDecimal) : BigDecimal.ZERO;
            return bigDecimal.add(bigDecimal3).add(reu.aaa(bigDecimal, bigDecimal2));
        }
        return bigDecimal.subtract(bigDecimal.multiply(reu.aal(bigDecimal2)));
    }

    public static Comparator aab(boolean bl, SFVector3 sFVector3) {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        String string = qzu.ame(sFVector3);
        return new rev(bl, identityHashMap, sFVector3, string);
    }

    public static String aam(BigDecimal bigDecimal) {
        BigDecimal bigDecimal2 = (bigDecimal != null ? bigDecimal : BigDecimal.ZERO).movePointRight(2).stripTrailingZeros();
        if (bigDecimal2.scale() < 0) {
            bigDecimal2 = bigDecimal2.setScale(0);
        }
        return bigDecimal2.toPlainString() + "%";
    }

    private static BigDecimal cir(String string) {
        if (string == null || string.trim().isEmpty()) {
            return cmfq;
        }
        try {
            BigDecimal bigDecimal = new BigDecimal(string.trim());
            return bigDecimal.signum() > 0 ? bigDecimal : cmfq;
        }
        catch (NumberFormatException numberFormatException) {
            return cmfq;
        }
    }

    private static BigDecimal aaa(String string, BigDecimal bigDecimal) {
        if (string == null || string.trim().isEmpty()) {
            return bigDecimal;
        }
        try {
            BigDecimal bigDecimal2 = new BigDecimal(string.trim());
            if (bigDecimal2.signum() < 0 || bigDecimal2.compareTo(BigDecimal.ONE) >= 0) {
                return bigDecimal;
            }
            return bigDecimal2;
        }
        catch (NumberFormatException numberFormatException) {
            return bigDecimal;
        }
    }
}


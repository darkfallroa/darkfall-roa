// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.factionwar.SFFactionWarScoreConfig;

public final class rjr {
    private final int[] cnfy;
    private final Map avnd = new HashMap();
    private final Map cnfz = new HashMap();
    private final int cnga;
    private final String cngb;

    public static rjr aac(SFFactionWarScoreConfig sFFactionWarScoreConfig) {
        return new rjr(sFFactionWarScoreConfig.getRankThresholds(), sFFactionWarScoreConfig.getAlfarRankTitles(), sFFactionWarScoreConfig.getWolfRankTitles(), sFFactionWarScoreConfig.getHumanRankTitles(), sFFactionWarScoreConfig.getPointsConversionRate());
    }

    public rjr(int[] nArray, String[] stringArray, String[] stringArray2, String[] stringArray3, int n) {
        this.cnfy = nArray == null ? new int[]{} : (int[])nArray.clone();
        this.cnga = n;
        this.cngb = rjr.aaa(nArray, stringArray, stringArray2, stringArray3);
        if (this.cngb == null) {
            this.aaa(SFRaceAlliance.ALFAR, stringArray);
            this.aaa(SFRaceAlliance.WOLF, stringArray2);
            this.aaa(SFRaceAlliance.HUMAN, stringArray3);
        }
    }

    private void aaa(SFRaceAlliance sFRaceAlliance, String[] stringArray) {
        String[] stringArray2 = new String[stringArray.length];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray2[i] = stringArray[i].trim();
            this.cnfz.put(rjr.ckb(stringArray2[i]), sFRaceAlliance);
        }
        this.avnd.put(sFRaceAlliance, stringArray2);
    }

    private static String aaa(int[] nArray, String[] stringArray, String[] stringArray2, String[] stringArray3) {
        if (nArray == null || nArray.length == 0) {
            return "RankThresholds is missing";
        }
        if (nArray[0] <= 0) {
            return "the first rank threshold must be above zero";
        }
        for (int i = 1; i < nArray.length; ++i) {
            if (nArray[i] > nArray[i - 1]) continue;
            return "RankThresholds must rise strictly (rank " + (i + 1) + ")";
        }
        HashSet<String> hashSet = new HashSet<String>();
        String[][] stringArrayArray = new String[][]{stringArray, stringArray2, stringArray3};
        String[] stringArray4 = new String[]{"AlfarRankTitles", "WolfRankTitles", "HumanRankTitles"};
        for (int i = 0; i < stringArrayArray.length; ++i) {
            if (stringArrayArray[i] == null || stringArrayArray[i].length != nArray.length) {
                return stringArray4[i] + " must have " + nArray.length + " names";
            }
            for (String string : stringArrayArray[i]) {
                if (string == null || string.trim().length() == 0) {
                    return stringArray4[i] + " has a blank name";
                }
                if (hashSet.add(rjr.ckb(string))) continue;
                return "the rank title \"" + string.trim() + "\" is used twice";
            }
        }
        return null;
    }

    private static String ckb(String string) {
        return string.trim().toLowerCase(Locale.ROOT);
    }

    public boolean isValid() {
        return this.cngb == null;
    }

    public String wug() {
        return this.cngb;
    }

    public int wuh() {
        return this.isValid() ? this.cnfy.length : 0;
    }

    public int exu(int n) {
        int n2;
        if (!this.isValid()) {
            return 0;
        }
        for (n2 = 0; n2 < this.cnfy.length && n >= this.cnfy[n2]; ++n2) {
        }
        return n2;
    }

    public int exv(int n) {
        if (!this.isValid() || n < 0 || n >= this.cnfy.length) {
            return -1;
        }
        return this.cnfy[n];
    }

    public String aaa(SFRaceAlliance sFRaceAlliance, int n) {
        String[] stringArray;
        String[] stringArray2 = stringArray = sFRaceAlliance == null ? null : (String[])this.avnd.get((Object)sFRaceAlliance);
        if (stringArray == null || n < 1 || n > stringArray.length) {
            return null;
        }
        return stringArray[n - 1];
    }

    public SFRaceAlliance ckm(String string) {
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        return (SFRaceAlliance)((Object)this.cnfz.get(rjr.ckb(string)));
    }

    public int aeq(long l) {
        if (this.cnga < 1 || l <= 0L) {
            return 0;
        }
        long l2 = l / (long)this.cnga;
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.bestiary;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.bestiary.SFBestiaryConfig$Tier;

public final class SFBestiaryConfig {
    public static final int cmlp = 1;
    public static final int cmlq = 2;
    public static final int cmlr = 3;
    public static final int cmls = 3;
    private final EnumMap cmlt = new EnumMap(SFBestiaryConfig$Tier.class);
    private final EnumMap cmlu = new EnumMap(SFBestiaryConfig$Tier.class);
    private final Map cmlv = new LinkedHashMap();
    private final Set cmlw = new HashSet();
    private final Map cmlx = new HashMap();
    private float cmly = 0.05f;
    private float cmlz = 0.5f;
    private float cmma = 0.2f;

    public SFBestiaryConfig() {
        this.cmlt.put(SFBestiaryConfig$Tier.LOW, new int[]{1, 25, 100});
        this.cmlt.put(SFBestiaryConfig$Tier.MID, new int[]{1, 15, 60});
        this.cmlt.put(SFBestiaryConfig$Tier.HIGH, new int[]{1, 10, 40});
        this.cmlt.put(SFBestiaryConfig$Tier.BOSS, new int[]{1, 5, 20});
        this.cmlu.put(SFBestiaryConfig$Tier.LOW, new int[]{5, 15});
        this.cmlu.put(SFBestiaryConfig$Tier.MID, new int[]{10, 40});
        this.cmlu.put(SFBestiaryConfig$Tier.HIGH, new int[]{15, 60});
        this.cmlu.put(SFBestiaryConfig$Tier.BOSS, new int[]{20, 80});
    }

    private static String civ(String string) {
        return string == null ? "" : string.toLowerCase(Locale.ROOT);
    }

    public int[] aaa(SFBestiaryConfig$Tier sFBestiaryConfig$Tier) {
        return (int[])((int[])this.cmlt.get((Object)sFBestiaryConfig$Tier)).clone();
    }

    public boolean aaa(SFBestiaryConfig$Tier sFBestiaryConfig$Tier, int[] nArray) {
        if (nArray == null || nArray.length != 3) {
            return false;
        }
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] >= 1 && (i <= 0 || nArray[i] >= nArray[i - 1])) continue;
            return false;
        }
        this.cmlt.put(sFBestiaryConfig$Tier, (int[])nArray.clone());
        return true;
    }

    public int[] aab(SFBestiaryConfig$Tier sFBestiaryConfig$Tier) {
        return (int[])((int[])this.cmlu.get((Object)sFBestiaryConfig$Tier)).clone();
    }

    public boolean aaa(SFBestiaryConfig$Tier sFBestiaryConfig$Tier, int n, int n2) {
        if (n < 1 || n2 < n) {
            return false;
        }
        this.cmlu.put(sFBestiaryConfig$Tier, new int[]{n, n2});
        return true;
    }

    public void aaa(String string, String string2, SFBestiaryConfig$Tier sFBestiaryConfig$Tier) {
        if (string == null || string.isEmpty()) {
            return;
        }
        this.cmlv.put(SFBestiaryConfig.civ(string), new rfm(string, string2, sFBestiaryConfig$Tier));
    }

    public rfm ciw(String string) {
        return (rfm)this.cmlv.get(SFBestiaryConfig.civ(string));
    }

    public Iterable wpe() {
        return this.cmlv.values();
    }

    public int wpf() {
        return this.cmlv.size();
    }

    public void afc(String string, String string2) {
        if (string2 == null || string2.isEmpty()) {
            return;
        }
        if ("*".equals(string)) {
            this.cmlw.add(SFBestiaryConfig.civ(string2));
            return;
        }
        HashSet<String> hashSet = (HashSet<String>)this.cmlx.get(SFBestiaryConfig.civ(string));
        if (hashSet == null) {
            hashSet = new HashSet<String>();
            this.cmlx.put(SFBestiaryConfig.civ(string), hashSet);
        }
        hashSet.add(SFBestiaryConfig.civ(string2));
    }

    public boolean afd(String string, String string2) {
        if (this.cmlw.contains(SFBestiaryConfig.civ(string2))) {
            return true;
        }
        Set set2 = (Set)this.cmlx.get(SFBestiaryConfig.civ(string));
        return set2 != null && set2.contains(SFBestiaryConfig.civ(string2));
    }

    public float wpg() {
        return this.cmly;
    }

    public float wph() {
        return this.cmlz;
    }

    public float wpi() {
        return this.cmma;
    }

    public boolean aaq(float f, float f2, float f3) {
        if (!(f > 0.0f) || f3 < f || f2 < f3 || f2 > 1.0f) {
            return false;
        }
        this.cmly = f;
        this.cmlz = f2;
        this.cmma = f3;
        return true;
    }
}


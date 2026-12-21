// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.factionwar.SFFactionWarScoreConfig;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class rkb {
    public static final int cnhm = 0;
    public static final int cnhn = 1;
    public static final int cnho = 2;
    public static final int cnhp = 3;
    public static final String cnhq = "faction_war_reason_siege_capture";
    public static final String cnhr = "faction_war_reason_siege_defend";
    private int ccky = 0;
    private boolean cnhs = false;
    private boolean cnht = false;
    private final Set cnhu = new HashSet();
    private final Map cnhv = new LinkedHashMap();
    private final Map cnhw = new HashMap();

    public int wui() {
        return this.ccky;
    }

    public void wuj() {
        this.ccky = 0;
        this.cnhs = false;
        this.cnht = false;
        this.wun();
        this.cnhu.clear();
    }

    public void eyc(int n) {
        this.cnhu.add(n);
    }

    public static boolean aab(SFVector3 sFVector3, float f, SFVector3 sFVector32) {
        if (sFVector3 == null || sFVector32 == null || f <= 0.0f) {
            return false;
        }
        float f2 = sFVector32.x - sFVector3.x;
        float f3 = sFVector32.z - sFVector3.z;
        return f2 * f2 + f3 * f3 <= f * f;
    }

    public void wuk() {
        this.eyd(1);
    }

    public void wul() {
        this.eyd(2);
    }

    public void wum() {
        this.eyd(3);
    }

    private void eyd(int n) {
        if (this.cnhs) {
            return;
        }
        if (n > this.ccky) {
            this.ccky = n;
        }
    }

    public void aaa(int n, String string, int n2, SFGUID sFGUID, double d) {
        if (this.cnhs) {
            return;
        }
        this.cnhv.put(n, new rkc(n, string, n2, sFGUID));
        Double d2 = (Double)this.cnhw.get(n);
        this.cnhw.put(n, (d2 == null ? 0.0 : d2) + Math.abs(d));
    }

    public List aaa(int n, List list, String string, String string2, SFFactionWarScoreConfig sFFactionWarScoreConfig) {
        ArrayList arrayList = new ArrayList();
        if (this.cnhs) {
            return arrayList;
        }
        this.cnhs = true;
        this.ccky = 0;
        if (n != SFRaceAlliance.UNKNOWN.ordinal()) {
            Object object2;
            LinkedHashMap<Integer, Object> linkedHashMap = new LinkedHashMap<Integer, Object>();
            HashMap<Integer, Double> hashMap = new HashMap<Integer, Double>();
            for (Object object2 : this.cnhv.values()) {
                if (((rkc)object2).cnhz != n) continue;
                linkedHashMap.put(((rkc)object2).cnhx, object2);
                hashMap.put(((rkc)object2).cnhx, (Double)this.cnhw.get(((rkc)object2).cnhx));
            }
            HashSet hashSet = new HashSet();
            if (list != null) {
                for (rkc rkc2 : list) {
                    if (rkc2.cnhz != n || !this.cnhu.contains(rkc2.cnhx)) continue;
                    linkedHashMap.put(rkc2.cnhx, rkc2);
                    hashSet.add(rkc2.cnhx);
                }
            }
            object2 = rjg.aaa(hashMap, hashSet, sFFactionWarScoreConfig.getSiegeCapturePool(), sFFactionWarScoreConfig.getSiegeCaptureDamageShare(), sFFactionWarScoreConfig.getSiegeCapturePerPlayerCap());
            rkb.aaa(arrayList, linkedHashMap, (Map)object2, n, 3, string, string2);
        }
        this.wun();
        return arrayList;
    }

    public List aab(int n, List list, String string, String string2, SFFactionWarScoreConfig sFFactionWarScoreConfig) {
        ArrayList arrayList = new ArrayList();
        if (this.cnhs || this.cnht || this.ccky == 0) {
            return arrayList;
        }
        if (n == SFRaceAlliance.UNKNOWN.ordinal()) {
            return arrayList;
        }
        int n2 = sFFactionWarScoreConfig.getSiegeDefendPoolTowers();
        if (this.ccky == 2) {
            n2 = sFFactionWarScoreConfig.getSiegeDefendPoolCountdown();
        } else if (this.ccky == 3) {
            n2 = sFFactionWarScoreConfig.getSiegeDefendPoolStone();
        }
        this.cnht = true;
        this.ccky = 0;
        this.wun();
        LinkedHashMap<Integer, rkc> linkedHashMap = new LinkedHashMap<Integer, rkc>();
        if (list != null) {
            for (rkc rkc2 : list) {
                if (rkc2.cnhz != n || !this.cnhu.contains(rkc2.cnhx)) continue;
                linkedHashMap.put(rkc2.cnhx, rkc2);
            }
        }
        Map map2 = rjg.aaa(linkedHashMap.keySet(), n2, sFFactionWarScoreConfig.getSiegeDefendPerPlayerCap());
        rkb.aaa(arrayList, linkedHashMap, map2, n, 4, string, string2);
        return arrayList;
    }

    private static void aaa(List list, Map map2, Map map3, int n, int n2, String string, String string2) {
        for (rkc rkc2 : map2.values()) {
            Integer n3 = (Integer)map3.get(rkc2.cnhx);
            if (n3 == null || n3 <= 0) continue;
            list.add(new rjx(rkc2.cnhx, rkc2.cnhy, n, n2, n3, 0, string, string2));
        }
    }

    private void wun() {
        this.cnhv.clear();
        this.cnhw.clear();
    }

    public void aag(dtx dtx2) {
        try {
            if (dtx2 == null || dtx2.jnz() == null || dtx2.boo() == null) {
                return;
            }
            dty dty2 = dtx2.jnz();
            if (dty2.bbc() == null) {
                return;
            }
            this.aaa(dtx2.boo().getObjectSpaceGUID(), dty2.euy(), dty2.bbc().ordinal(), dtx2.boo(), dtx2.jny());
        }
        catch (RuntimeException runtimeException) {
            rkb.aab("onCreditedDamageEvent", runtimeException);
        }
    }

    public void aaa(ekm ekm2, SFGUID sFGUID, String string, SFVector3 sFVector3, SFRaceAlliance sFRaceAlliance, Collection collection) {
        SFFactionWarScoreConfig sFFactionWarScoreConfig = SFGamelogicInfo.yrm();
        if (!sFFactionWarScoreConfig.isEnabled() || nju.cjmg || sFRaceAlliance == null) {
            return;
        }
        try {
            Map map2 = this.wuo();
            List list = rkb.aaa(collection, map2);
            List list2 = this.aaa(sFRaceAlliance.ordinal(), list, string, rkb.ams(sFVector3), sFFactionWarScoreConfig);
            this.aaa(ekm2, sFGUID, list2, map2, cnhq);
        }
        catch (RuntimeException runtimeException) {
            this.cnhs = true;
            this.ccky = 0;
            rkb.aab("payCapture", runtimeException);
        }
    }

    public void aab(ekm ekm2, SFGUID sFGUID, String string, SFVector3 sFVector3, SFRaceAlliance sFRaceAlliance, Collection collection) {
        SFFactionWarScoreConfig sFFactionWarScoreConfig = SFGamelogicInfo.yrm();
        if (!sFFactionWarScoreConfig.isEnabled() || nju.cjmg || sFRaceAlliance == null) {
            return;
        }
        try {
            HashMap hashMap = new HashMap();
            List list = rkb.aaa(collection, hashMap);
            List list2 = this.aab(sFRaceAlliance.ordinal(), list, string, rkb.ams(sFVector3), sFFactionWarScoreConfig);
            this.aaa(ekm2, sFGUID, list2, hashMap, cnhr);
        }
        catch (RuntimeException runtimeException) {
            this.cnht = true;
            rkb.aab("payDefended", runtimeException);
        }
    }

    private static void aab(String string, RuntimeException runtimeException) {
        nhv.aav(5, "SFFactionWarSiegeScoring", string + "() failed, no score given: " + String.valueOf(runtimeException));
        nhv.aad("SFFactionWarSiegeScoring", runtimeException);
    }

    private void aaa(ekm ekm2, SFGUID sFGUID, List list, Map map2, String string) {
        if (list.isEmpty() || ekm2 == null) {
            return;
        }
        rjw.aaa(ekm2, sFGUID, list, System.currentTimeMillis());
        for (rjx rjx2 : list) {
            rju.aaa(ekm2, sFGUID, (SFGUID)map2.get(rjx2.cngt), rjx2.cngw, string);
        }
    }

    private Map wuo() {
        HashMap<Integer, SFGUID> hashMap = new HashMap<Integer, SFGUID>();
        for (rkc rkc2 : this.cnhv.values()) {
            hashMap.put(rkc2.cnhx, rkc2.cnia);
        }
        return hashMap;
    }

    private static List aaa(Collection collection, Map map2) {
        ArrayList<rkc> arrayList = new ArrayList<rkc>();
        if (collection == null) {
            return arrayList;
        }
        for (dty dty2 : collection) {
            if (dty2 == null || dty2.boo() == null || dty2.bbc() == null || !dty2.isLawful() || dty2.ayv() || dty2.bbc() == SFRaceAlliance.UNKNOWN) continue;
            int n = dty2.boo().getObjectSpaceGUID();
            arrayList.add(new rkc(n, dty2.euy(), dty2.bbc().ordinal(), dty2.boo()));
            map2.put(n, dty2.boo());
        }
        return arrayList;
    }

    private static String ams(SFVector3 sFVector3) {
        return sFVector3 == null ? null : SFDarkfallConfig.ajj(sFVector3);
    }
}


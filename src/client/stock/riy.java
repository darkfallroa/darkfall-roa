// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.factionwar.SFFactionWarScoreConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class riy {
    public static final String cnbw = "faction_war_reason_glyph_capture";
    public static final String cnbx = "faction_war_reason_glyph_defend";

    public void aaa(ekm ekm2, SFGUID sFGUID, SFGUID sFGUID2, String string, SFRaceAlliance sFRaceAlliance, boolean bl, String string2) {
        this.aaa(ekm2, sFGUID, sFGUID2 == null ? null : Collections.singletonList(sFGUID2), string, sFRaceAlliance, bl, string2);
    }

    public void aaa(ekm ekm2, SFGUID sFGUID, List list, String string, SFRaceAlliance sFRaceAlliance, boolean bl, String string2) {
        SFFactionWarScoreConfig sFFactionWarScoreConfig = SFGamelogicInfo.yrm();
        if (!sFFactionWarScoreConfig.isEnabled() || nju.cjmg) {
            return;
        }
        if (ekm2 == null || list == null || list.isEmpty() || sFRaceAlliance == null) {
            return;
        }
        try {
            Object object;
            Object object22;
            long l = System.currentTimeMillis();
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            HashMap<Integer, Object> hashMap = new HashMap<Integer, Object>();
            for (Object object22 : list) {
                if (object22 == null) continue;
                object = ((SFGUID)object22).getObjectSpaceGUID();
                arrayList.add((Integer)object);
                if (hashMap.containsKey(object)) continue;
                hashMap.put((Integer)object, object22);
            }
            HashMap hashMap2 = new HashMap();
            if (!arrayList.isEmpty() && string != null) {
                hashMap2.put((Integer)arrayList.get(0), string);
            }
            if ((object22 = this.aaa(arrayList, hashMap2, sFRaceAlliance.ordinal(), bl, string2, l, sFFactionWarScoreConfig)).isEmpty()) {
                return;
            }
            rjw.aaa(ekm2, sFGUID, (List)object22, l);
            object = object22.iterator();
            while (object.hasNext()) {
                rjx rjx2 = (rjx)object.next();
                rju.aaa(ekm2, sFGUID, (SFGUID)hashMap.get(rjx2.cngt), rjx2.cngw, bl ? cnbw : cnbx);
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFFactionWarGlyphScoring", "award() failed, no score given: " + String.valueOf(runtimeException));
            nhv.aad("SFFactionWarGlyphScoring", runtimeException);
        }
    }

    public List aaa(List list, Map map2, int n, boolean bl, String string, long l, SFFactionWarScoreConfig sFFactionWarScoreConfig) {
        int n2;
        ArrayList<rjx> arrayList = new ArrayList<rjx>();
        if (list == null || n == SFRaceAlliance.UNKNOWN.ordinal()) {
            return arrayList;
        }
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
        for (Integer n3 : list) {
            if (n3 == null || n3 <= 0) continue;
            linkedHashSet.add(n3);
        }
        if (linkedHashSet.isEmpty()) {
            return arrayList;
        }
        int n4 = n2 = bl ? sFFactionWarScoreConfig.getGlyphCapturePoints() : sFFactionWarScoreConfig.getGlyphDefendPoints();
        if (n2 <= 0) {
            return arrayList;
        }
        int n5 = bl ? 5 : 6;
        for (Integer n6 : linkedHashSet) {
            arrayList.add(new rjx(n6, map2 == null ? null : (String)map2.get(n6), n, n5, n2, 0, string, string));
        }
        return arrayList;
    }

    public rjx aaa(int n, String string, int n2, boolean bl, String string2, long l, SFFactionWarScoreConfig sFFactionWarScoreConfig) {
        int n3;
        if (n <= 0) {
            return null;
        }
        if (n2 == SFRaceAlliance.UNKNOWN.ordinal()) {
            return null;
        }
        int n4 = n3 = bl ? sFFactionWarScoreConfig.getGlyphCapturePoints() : sFFactionWarScoreConfig.getGlyphDefendPoints();
        if (n3 <= 0) {
            return null;
        }
        return new rjx(n, string, n2, bl ? 5 : 6, n3, 0, string2, string2);
    }
}


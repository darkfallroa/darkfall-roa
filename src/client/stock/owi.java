// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public final class owi {
    private static final Map citq = Collections.synchronizedMap(new WeakHashMap());

    private owi() {
    }

    public static void aaq(aiq aiq2) {
        owi.aat(aiq2);
    }

    public static void aar(aiq aiq2) {
        if (aiq2 != null && !owi.abc(aiq2.axi())) {
            owi.aat(aiq2);
        }
    }

    public static void aas(aiq aiq2) {
        owi.aat(aiq2);
    }

    static void aaa(aiq aiq2, SFGUID sFGUID, SFGUID sFGUID2, int n) {
        if (aiq2 != null && sFGUID != null && aiq2.awu() && owi.aaa(aiq2, sFGUID)) {
            owi.aab(aiq2, sFGUID2, sFGUID, n);
        }
    }

    private static void aat(aiq aiq2) {
        if (aiq2 == null || !aiq2.awu() || aiq2.ayo() == null) {
            return;
        }
        cux cux2 = aiq2.axi();
        if (cux2 == null || cux2.hag() == null) {
            return;
        }
        cdb cdb2 = cux2.hag().fgb();
        if (!(cdb2 instanceof cec)) {
            return;
        }
        try {
            aqw aqw2 = aiq2.ayo();
            int[] nArray = aqw2.btx();
            for (int i = 0; nArray != null && i < nArray.length; ++i) {
                int n = nArray[i];
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
                int n2 = aqw2.euz(n);
                if (sFComplexQuestDefinitionNew == null || n2 < 0 || !owi.aan(sFComplexQuestDefinitionNew.getQuestDefinition(n2))) continue;
                int n3 = owi.aac(sFComplexQuestDefinitionNew, n2);
                SFGUID sFGUID = aqw2.aji(n);
                if (n3 < 0 || sFGUID == null || owi.aab(aiq2, sFGUID) == n2 || !owi.aaa(aiq2, sFGUID) && owi.aaa(aqw2, n, sFComplexQuestDefinitionNew, n2, n3, (cec)cdb2)) continue;
                owi.aaa(aiq2, sFGUID, n2);
                owi.aab(aiq2, aqw2.ajj(n), sFGUID, sFComplexQuestDefinitionNew.getQuestDefinition(n2).getTargetedTypes()[0]);
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFQuestCraftOrderFailsafe", "check() " + String.valueOf(runtimeException));
        }
    }

    private static boolean aaa(aqw aqw2, int n, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n2, int n3, cec cec2) {
        int n4;
        String string = sFComplexQuestDefinitionNew.getQuestDefinition((int)n3).ShortOrderMaterial;
        int n5 = n4 = string != null && string.trim().length() > 0 ? SFGamelogicInfo.sby().arm(string.trim()) : 0;
        if (string != null && string.trim().length() > 0 && n4 <= 0) {
            nhv.aav(5, "SFQuestCraftOrderFailsafe", "canStillBeMade() Quest " + n + " names an unknown ShortOrderMaterial '" + string + "'; not judging it.");
            return true;
        }
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        for (int i = n2; i < n3; ++i) {
            Map.Entry entry = sFComplexQuestDefinitionNew.getQuestDefinition(i);
            if (!owi.aan((SFSimpleQuestDefinitionNew)((Object)entry))) continue;
            int[] nArray = ((SFSimpleQuestDefinitionNew)((Object)entry)).getTargetedTypes();
            for (int j = 0; j < nArray.length; ++j) {
                int n6 = ((SFSimpleQuestDefinitionNew)((Object)entry)).getResourceTypeRequiredQuantity(nArray[j]);
                if (i == n2) {
                    n6 -= owi.aaa(aqw2, n, nArray[j]);
                }
                deh deh2 = owi.euo(nArray[j]);
                if (n6 <= 0 || deh2 == null) continue;
                int n7 = Math.max(1, deh2.byd());
                int n8 = (n6 + n7 - 1) / n7;
                for (int k = 0; k < deh2.Ingredients.length; ++k) {
                    ddz ddz2 = deh2.Ingredients[k];
                    if (ddz2 == null || ddz2.ResourceType <= 0 || n4 > 0 && ddz2.ResourceType != n4) continue;
                    Integer n9 = (Integer)hashMap.get(ddz2.ResourceType);
                    hashMap.put(ddz2.ResourceType, (n9 == null ? 0 : n9) + n8 * ddz2.gjm);
                }
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            int n10 = cec2.eyr((Integer)entry.getKey());
            if (n10 >= (Integer)entry.getValue()) continue;
            return false;
        }
        return true;
    }

    private static int aaa(aqw aqw2, int n, int n2) {
        Map map2 = aqw2.btv();
        List list = map2 != null ? (List)map2.get(n) : null;
        for (int i = 0; list != null && i < list.size(); ++i) {
            nhz nhz2 = (nhz)list.get(i);
            if (nhz2 == null || nhz2.bszv == null || nhz2.bszw == null || (Integer)nhz2.bszv != n2) continue;
            return (Integer)nhz2.bszw;
        }
        return 0;
    }

    private static deh euo(int n) {
        deh deh2 = null;
        int[] nArray = dhc.ioe();
        for (int i = 0; nArray != null && i < nArray.length; ++i) {
            deh deh3;
            if (nArray[i] <= 0) continue;
            Map map2 = dhc.bwe(nArray[i]);
            deh deh4 = deh3 = map2 != null ? (deh)map2.get(n) : null;
            if (deh3 == null || deh3.Ingredients == null || deh2 != null && deh3.Ingredients.length >= deh2.Ingredients.length) continue;
            deh2 = deh3;
        }
        return deh2;
    }

    private static boolean aan(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        return sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST && sFSimpleQuestDefinitionNew.isChainQuest();
    }

    private static int aac(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n) {
        List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
        for (int i = n + 1; list != null && i < list.size(); ++i) {
            if (list.get(i) == null || !((SFSimpleQuestDefinitionNew)list.get((int)i)).AcceptShortOrder) continue;
            return i;
        }
        return -1;
    }

    static boolean abc(cux cux2) {
        diz diz2;
        diz diz3 = diz2 = cux2 != null ? cux2.had() : null;
        if (diz2 == null || diz2.itf() == null || SFSkillConstants.wdc <= 0) {
            return false;
        }
        for (Map.Entry entry : diz2.itf().entrySet()) {
            if (!(entry.getValue() instanceof SFActiveSkill) || !((SFActiveSkill)entry.getValue()).iml() || !SFGamelogicInfo.sbz().adz((Integer)entry.getKey(), SFSkillConstants.wdc)) continue;
            return true;
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static boolean aaa(aiq aiq2, SFGUID sFGUID) {
        Map map2 = citq;
        synchronized (map2) {
            Map map3 = (Map)citq.get(aiq2);
            return map3 != null && map3.containsKey(sFGUID);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static int aab(aiq aiq2, SFGUID sFGUID) {
        Map map2 = citq;
        synchronized (map2) {
            Map map3 = (Map)citq.get(aiq2);
            Integer n = map3 != null ? (Integer)map3.get(sFGUID) : null;
            return n != null ? n : -1;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void aaa(aiq aiq2, SFGUID sFGUID, int n) {
        Map map2 = citq;
        synchronized (map2) {
            HashMap<SFGUID, Integer> hashMap = (HashMap<SFGUID, Integer>)citq.get(aiq2);
            if (hashMap == null) {
                hashMap = new HashMap<SFGUID, Integer>();
                citq.put(aiq2, hashMap);
            }
            hashMap.put(sFGUID, n);
        }
    }

    private static void aab(aiq aiq2, SFGUID sFGUID, SFGUID sFGUID2, int n) {
        if (sFGUID2 == null || sFGUID == null || aiq2.aek() == null || n <= 0) {
            return;
        }
        glv glv2 = (glv)aiq2.getMessageDelegator().aap(10257, aiq2.getGUID(), sFGUID);
        glv2.arp(sFGUID2);
        glv2.cse(n);
        glv2.csf(-1);
        glv2.aam(aiq2.aek());
        aiq2.getMessageDelegator().abd(glv2);
    }
}


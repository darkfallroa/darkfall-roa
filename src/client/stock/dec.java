// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGamelogicInfo;

public class dec {
    private static final float uay = 50.0f;
    private static final float uaz = 5000.0f;
    private static final float uba = 1.0f;
    private static final float[] ubb = new float[]{0.0f, 0.99f, 0.994f, 0.995f, 0.996f, 0.997f, 0.998f, 0.9999f, 1.0f};
    private static volatile int[] conf = null;

    public static final int bqi(int n) {
        int n2 = n;
        if ((float)n >= 50.0f && (float)n <= 5000.0f && (n2 = Math.round((float)n * 1.0f)) < 1) {
            n2 = 1;
        }
        return n2;
    }

    public static final float aaa(float f, deo deo2) {
        if (f <= 1.0f) {
            return f;
        }
        float f2 = deo2.fns();
        float f3 = f * f2;
        return f3;
    }

    private static final float aab(float f, deo deo2) {
        float f2 = deo2.cbu();
        float f3 = f * f2;
        return f3;
    }

    private static final float aac(float f, deo deo2) {
        if (f <= 0.01f) {
            return f;
        }
        float f2 = deo2.eyh();
        float f3 = f * f2;
        return f3;
    }

    private static final float aad(float f, deo deo2) {
        if (f <= 0.01f) {
            return f;
        }
        float f2 = deo2.getSpeed();
        float f3 = f * f2;
        return f3;
    }

    private static final float aae(float f, deo deo2) {
        if (f <= 0.01f) {
            return f;
        }
        float f2 = deo2.igl();
        float f3 = f * f2;
        return f3;
    }

    private static final float aaf(float f, deo deo2) {
        if (f <= 0.01f) {
            return f;
        }
        float f2 = deo2.igm();
        float f3 = f * f2;
        return f3;
    }

    private static final float aag(float f, deo deo2) {
        if (f <= 0.01f) {
            return f;
        }
        float f2 = deo2.ign();
        float f3 = f * f2;
        return f3;
    }

    private static final float aah(float f, deo deo2) {
        if (f <= 0.01f) {
            return f;
        }
        float f2 = deo2.igo();
        float f3 = f * f2;
        return f3;
    }

    public static final afm[] aab(afm[] afmArray, int n) {
        return dec.aaa(afmArray, n, true);
    }

    public static final afm[] aaa(afm[] afmArray, int n, boolean bl) {
        ArrayList<afm> arrayList = new ArrayList<afm>(Arrays.asList(afmArray));
        deo deo2 = SFResourceConstants.bqm(n);
        afu afu2 = null;
        afu afu3 = null;
        for (afm afm2 : arrayList) {
            float f;
            afm afm3;
            if (afm2 == null) {
                nhv.acy("SFMonsterLoot", "getMonsterLootItem() Attribute is null?!");
                continue;
            }
            if (afm2.getType() == 1552 && afm2 instanceof afu) {
                afm3 = (afu)afm2;
                f = dec.aab(((afu)afm3).aom(), deo2);
                ((afu)afm3).aak(f);
                continue;
            }
            if (!bl && (afm2.getType() == 1232 || afm2.getType() == 1234)) continue;
            if (afm2.getType() == 1232 && afm2 instanceof afu) {
                afu2 = (afu)afm2;
                float f2 = dec.aaa(afu2.aom(), deo2);
                afu2.aak(f2);
                continue;
            }
            if (afm2.getType() == 1234 && afu2 == null) {
                afu3 = (afu)afm2;
            }
            if (afm2.getType() == 640 && afm2 instanceof afu) {
                afm3 = (afu)afm2;
                f = dec.aac(((afu)afm3).aom(), deo2);
                ((afu)afm3).aak(f);
                continue;
            }
            if (afm2.getType() == 624 && afm2 instanceof afu) {
                afm3 = (afu)afm2;
                f = dec.aad(((afu)afm3).aom(), deo2);
                ((afu)afm3).aak(f);
                continue;
            }
            if (afm2.getType() == 656 && afm2 instanceof afu) {
                afm3 = (afu)afm2;
                f = dec.aae(((afu)afm3).aom(), deo2);
                ((afu)afm3).aak(f);
                continue;
            }
            if (afm2.getType() == 1328 && afm2 instanceof agi) {
                afm3 = (agi)afm2;
                if (((agi)afm3).aqc().contains(deo2.getName())) continue;
                ((agi)afm3).ach(deo2.getName() + " " + String.valueOf(((agi)afm3).anl()));
                continue;
            }
            if (afm2.getType() == 768 && afm2 instanceof afu) {
                afm3 = (afu)afm2;
                f = dec.aaf(((afu)afm3).aom(), deo2);
                ((afu)afm3).aak(f);
                continue;
            }
            if ((afm2.getType() == 1936 || afm2.getType() == 4496 || afm2.getType() == 4912) && afm2 instanceof afu) {
                afm3 = (afu)afm2;
                f = dec.aag(((afu)afm3).aom(), deo2);
                ((afu)afm3).aak(f);
                continue;
            }
            if ((afm2.getType() == 1680 || afm2.getType() == 2096 || afm2.getType() == 2704 || afm2.getType() == 3536) && afm2 instanceof afu) {
                afm3 = (afu)afm2;
                f = dec.aah(((afu)afm3).aom(), deo2);
                ((afu)afm3).aak(f);
                continue;
            }
            if (afm2.getType() != 3248 && afm2.getType() != 3264 && afm2.getType() != 5536 || !(afm2 instanceof afu)) continue;
            afm3 = (afu)afm2;
            f = dec.aah(((afu)afm3).aom(), deo2);
            ((afu)afm3).aak(f);
        }
        if (afu2 == null && afu3 != null) {
            afu2 = new afu();
            afu2.setType(1232);
            afu2.aak(dec.aaa(afu3.aom(), deo2));
            arrayList.add(afu2);
        }
        afx afx2 = new afx();
        afx2.setType(12608);
        afx2.aet(n);
        arrayList.add(afx2);
        return arrayList.toArray(new afm[0]);
    }

    public static final float xfj() {
        return 1.0f - ubb[SFResourceConstants.vij];
    }

    public static final int ifx() {
        float f = (float)Math.random();
        int n = SFResourceConstants.vij;
        int n2 = SFResourceConstants.viq + 1;
        boolean bl = false;
        while (!bl && n < n2) {
            if (f <= ubb[n]) {
                bl = true;
                continue;
            }
            ++n;
        }
        return n;
    }

    public static final boolean aon(int n, int n2) {
        if (n2 != SFResourceConstants.vij) {
            return false;
        }
        return dec.acs(n2, dec.fde(n));
    }

    public static final boolean acs(int n, boolean bl) {
        return n == SFResourceConstants.vij && !bl;
    }

    public static final Set abm(Collection collection) {
        HashSet<String> hashSet = new HashSet<String>();
        for (SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew : collection) {
            if (sFSimpleQuestDefinitionNew == null || sFSimpleQuestDefinitionNew.TargetedResources == null || sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.GATHER_QUEST && sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.DELIVERY_QUEST) continue;
            for (SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity : sFSimpleQuestDefinitionNew.TargetedResources) {
                if (sFQuestDefinition$SFResourceAndQuantity == null || sFQuestDefinition$SFResourceAndQuantity.ResourceName == null || sFQuestDefinition$SFResourceAndQuantity.ResourceName.length() <= 0) continue;
                hashSet.add(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
            }
        }
        return hashSet;
    }

    private static boolean fde(int n) {
        int[] nArray = dec.xfk();
        if (nArray == null) {
            return true;
        }
        for (int n2 : nArray) {
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    private static int[] xfk() {
        int[] nArray = conf;
        if (nArray != null) {
            return nArray;
        }
        try {
            dyi dyi2 = SFGamelogicInfo.sec();
            if (dyi2 == null || dyi2.keh().isEmpty()) {
                return null;
            }
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            for (String string : dec.abm(new ArrayList(dyi2.keh().values()))) {
                int n = SFGamelogicInfo.sby().arm(string);
                if (n > 0) {
                    arrayList.add(n);
                    continue;
                }
                nhv.aav(5, "SFMonsterLoot", "getQuestItemResourceTypes() Quest item " + string + " is not in the resource tree");
            }
            nArray = new int[arrayList.size()];
            for (int i = 0; i < nArray.length; ++i) {
                nArray[i] = (Integer)arrayList.get(i);
            }
            conf = nArray;
            nhv.aav(3, "SFMonsterLoot", "getQuestItemResourceTypes() " + nArray.length + " quest items keep their Ruined mob drops");
            return nArray;
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFMonsterLoot", "getQuestItemResourceTypes() Could not build the quest item list: " + String.valueOf(runtimeException));
            return null;
        }
    }
}


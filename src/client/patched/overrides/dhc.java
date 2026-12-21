// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.framework.colors.SFColorFactory;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dhc {
    public static final ddj vuz = new ddj();
    public static final ddj vva = new ddj();
    public static final ddj vvb = new ddj();
    private static Map vvc = ner.rzk();
    private static Map cklp = ner.rzk();
    private static Map cklq = ner.rzk();
    private static Map cklr = ner.rzk();
    private static Set ckls = ner.rzl();
    private static Map copl = ner.rzk();
    public static final float vvd = 0.05f;
    public static final float vve = 0.1f;
    public static final float vvf = 0.125f;
    private static final int cklt = 4;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private static dhc vvg = new dhc();

    public static int aaa(dhf dhf2, int n) {
        if (dhf2 == null) {
            return 0;
        }
        if (n < 0) {
            return 0;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            return 0;
        }
        SFActiveSkill sFActiveSkill = (SFActiveSkill)dhf2;
        cdb cdb2 = sFActiveSkill.ioi().isy().hag().fgb();
        if (cdb2 == null) {
            nhv.aav((int)5, (String)"SFCraftingIngredientConstraint", (String)"getAvailableResourceQuantity() Inventory is null");
            return 0;
        }
        return cdb2.fmk().aai(n, true);
    }

    public static int[] aaa(dhf dhf2, deh deh2) {
        if (dhf2 == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getAvailableIngredientQuantities() Skill is null.");
            return null;
        }
        if (deh2 == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getAvailableIngredientQuantities() Recipe is null.");
            return null;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)("getAvailableIngredientQuantities() Skill '" + dhf2.ioq() + "' is not an activeskill."));
            return null;
        }
        SFActiveSkill sFActiveSkill = (SFActiveSkill)dhf2;
        axn[] axnArray = sFActiveSkill.ilz();
        if (axnArray == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)("getAvailableIngredientQuantities() CraftingSkill '" + dhf2.ioq() + "' contains no constraints."));
            return null;
        }
        boolean bl = true;
        int n = axnArray.length;
        for (int i = 0; i < n; ++i) {
            if (!(axnArray[i] instanceof axq)) continue;
            return ((axq)axnArray[i]).aaa(deh2);
        }
        nhv.aav((int)5, (String)"SFCraftingConstants", (String)("getAvailableIngredientQuantities() Skill '" + dhf2.ioq() + "' contains no CraftingIngredientConstraint."));
        return null;
    }

    public static float aab(dhf dhf2, deh deh2) {
        if (dhf2 == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingChanceOfSuccess() Skill is null.");
            return 0.0f;
        }
        if (deh2 == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingChanceOfSuccess() Recipe is null.");
            return 0.0f;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)("getCraftingChanceOfSuccess() Skill '" + dhf2.ioq() + "' is not an activeskill."));
            return 0.0f;
        }
        float f = dhk.aaa(dhf2, 1537, deh2);
        if (f < 0.0f) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingChanceOfSuccess() ChanceOfSuccess < 0.0f");
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        return f;
    }

    public static ddz[] aac(dhf dhf2, deh deh2) {
        if (dhf2 == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingIngredients() Skill is null.");
            return null;
        }
        if (deh2 == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingIngredients() Recipe is null.");
            return null;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)("getCraftingIngredients() Skill '" + dhf2.ioq() + "' is not an activeskill."));
            return null;
        }
        assert (deh2.Ingredients != null);
        assert (deh2.Ingredients.length > 0);
        return deh2.Ingredients;
    }

    public static int bwc(int n) {
        if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.ulo)) {
            return -1;
        }
        deh deh2 = dhc.aeb(SFSkillConstants.wgv, n);
        if (deh2 == null) {
            return 0;
        }
        dek[] dekArray = deh2.igb();
        if (dekArray == null) {
            return 0;
        }
        dek dek2 = dekArray[0];
        if (dek2.SkillType == SFSkillConstants.wgv) {
            if (dek2.SkillLevel >= 75.0f) {
                return 30;
            }
            if (dek2.SkillLevel >= 50.0f) {
                return 20;
            }
            if (dek2.SkillLevel >= 25.0f) {
                return 10;
            }
        } else {
            if (dek2.SkillLevel >= 50.0f) {
                return 80;
            }
            if (dek2.SkillLevel >= 25.0f) {
                return 60;
            }
            if (dek2.SkillLevel >= 1.0f) {
                return 40;
            }
        }
        return 0;
    }

    public static deh aeb(int n, int n2) {
        String string;
        int n3;
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingRecipe() CraftingSkillType is invalid.");
            return null;
        }
        if (n2 <= 0) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingRecipe() ResourceType is invalid.");
            return null;
        }
        deh deh2 = (deh)((Object)dhc.bwe(n).get(n2));
        if (deh2 == null && !SFSkillConstants.bwq(n).getName().contains("Mastery") && (n3 = SFSkillConstants.aqr(string = String.format("%s Mastery", SFSkillConstants.bwq(n).getName()))) > 0) {
            deh2 = (deh)((Object)dhc.bwe(n3).get(n2));
        }
        return deh2;
    }

    public static boolean aqp(String string) {
        return string.toLowerCase().contains("mastery");
    }

    public static int[] ioe() {
        int[] nArray = new int[vvc.keySet().size()];
        int n = 0;
        for (Integer n2 : vvc.keySet()) {
            nArray[n++] = n2;
        }
        return nArray;
    }

    public static void vzw() {
        Object object;
        cklp.clear();
        cklq.clear();
        cklr.clear();
        ckls.clear();
        int n = 0;
        int n2 = 0;
        Map map = ner.rzk();
        for (Integer object2 : vvc.keySet()) {
            Map map2 = (Map)vvc.get(object2);
            if (map2 == null) continue;
            for (deh n8 : map2.values()) {
                if (n8 == null) continue;
                object = n8.getResourceType();
                Integer n3 = (Integer)cklq.get(object);
                if (n3 == null) {
                    cklq.put(object, object2);
                    cklr.put(object, dhc.aec(object2, n8.getResourceType()));
                } else if (!n3.equals(object2)) {
                    boolean bl;
                    deh deh2 = dhc.aeb(n3, n8.getResourceType());
                    boolean bl2 = bl = deh2 != null && deh2.igc();
                    if (n8.igc() && !bl) {
                        cklq.put(object, object2);
                        cklr.put(object, dhc.aec(object2, n8.getResourceType()));
                    } else if (n8.igc() && bl) {
                        nhv.aav((int)5, (String)"SFCraftingConstants", (String)("buildUnlockIndexes() Shared product '" + n8.igd() + "' has an unlockable recipe in both skill '" + SFGamelogicInfo.sbz().dww(n3.intValue()) + "' and skill '" + SFGamelogicInfo.sbz().dww(object2.intValue()) + "' - keeping the first; the second can never be learned as that skill's recipe."));
                    }
                }
                if (!n8.igc()) continue;
                ++n;
                ckls.add(object2);
                int n4 = dhc.eqs(object2) ? dhc.eqt(object2) : object2;
                Set set = (Set)map.get(n4);
                if (set == null) {
                    set = ner.rzl();
                    map.put(n4, set);
                }
                set.add(Math.min(dhc.aec(object2, n8.getResourceType()), 8));
                String string = n8.vzu();
                if (string == null) {
                    ++n2;
                    nhv.aav((int)5, (String)"SFCraftingConstants", (String)("buildUnlockIndexes() Recipe '" + n8.igd() + "' is Unlockable but has no UnlockItemName - no player can ever learn it."));
                    continue;
                }
                int n5 = SFResourceConstants.aql((String)string);
                if (n5 <= 0) {
                    ++n2;
                    nhv.aav((int)5, (String)"SFCraftingConstants", (String)("buildUnlockIndexes() Recipe '" + n8.igd() + "' names unlock item '" + string + "' which the resource tree does not know - no player can ever learn it."));
                    continue;
                }
                deh deh3 = (deh)((Object)cklp.get(n5));
                if (deh3 != null && deh3 != n8) {
                    ++n2;
                    nhv.aav((int)5, (String)"SFCraftingConstants", (String)("buildUnlockIndexes() Unlock item '" + string + "' teaches more than one recipe ('" + deh3.igd() + "' and '" + n8.igd() + "') - keeping the first."));
                    continue;
                }
                cklp.put(n5, n8);
            }
        }
        dhc.xfy();
        for (Map.Entry entry : map.entrySet()) {
            int n6 = 0;
            for (Integer n7 : (Set)entry.getValue()) {
                n6 = Math.max(n6, n7);
            }
            boolean bl = dhc.bwg((Integer)entry.getKey()) > 0;
            int n8 = Math.max(n6, bl ? 8 : 4);
            object = qzq.aab((Set)((Set)entry.getValue()), (int)n8);
            if (object.isEmpty()) continue;
            nhv.aav((int)4, (String)"SFCraftingConstants", (String)("buildUnlockIndexes() Skill '" + SFGamelogicInfo.sbz().dww(((Integer)entry.getKey()).intValue()) + "' has unlockable recipes up to tier " + n6 + " but none at tier(s) " + String.valueOf(object) + " (validated through tier " + n8 + ", " + (bl ? "mastery exists" : "no mastery") + ") - the contiguous rule caps every player below the first gap."));
        }
        nhv.aav((int)2, (String)"SFCraftingConstants", (String)("buildUnlockIndexes() indexed " + cklq.size() + " recipes, " + n + " unlockable across " + ckls.size() + " skill(s), " + n2 + " unlearnable."));
    }

    public static deh eqn(int n) {
        return (deh)((Object)cklp.get(n));
    }

    public static int eqo(int n) {
        Integer n2 = (Integer)cklq.get(n);
        return n2 == null ? 0 : n2;
    }

    public static int eqp(int n) {
        Integer n2 = (Integer)cklr.get(n);
        return n2 == null ? 0 : n2;
    }

    public static float fdt(int n) {
        Float f = (Float)copl.get(n);
        return f == null ? 1.0f : f.floatValue();
    }

    private static int aam(deh deh2) {
        if (deh2 == null || deh2.Ingredients == null) {
            return 0;
        }
        int n = 0;
        for (ddz ddz2 : deh2.Ingredients) {
            if (ddz2 == null || ddz2.gjm <= 0) continue;
            n += ddz2.gjm;
        }
        return n;
    }

    private static Integer aop(int n, int n2) {
        int n3 = dhc.eqs(n) ? dhc.eqt(n) : n;
        int n4 = Math.min(Math.max(dhc.aec(n, n2), 1), 8);
        return n3 * 9 + n4;
    }

    private static void xfy() {
        Integer n;
        int n2;
        copl.clear();
        Map map = ner.rzk();
        for (Map.Entry entry : cklq.entrySet()) {
            Integer n3;
            n2 = dhc.aam(dhc.aeb((Integer)entry.getValue(), (Integer)entry.getKey()));
            if (n2 <= 0 || (n3 = (Integer)map.get(n = dhc.aop((Integer)entry.getValue(), (Integer)entry.getKey()))) != null && n2 <= n3) continue;
            map.put(n, n2);
        }
        for (Map.Entry entry : cklq.entrySet()) {
            n2 = dhc.aam(dhc.aeb((Integer)entry.getValue(), (Integer)entry.getKey()));
            n = (Integer)map.get(dhc.aop((Integer)entry.getValue(), (Integer)entry.getKey()));
            copl.put((Integer)entry.getKey(), Float.valueOf(qzs.aoq((int)n2, (int)(n == null ? 0 : n))));
        }
    }

    public static boolean eqq(int n) {
        return ckls.contains(n);
    }

    public static boolean eqr(int n) {
        return vvc.containsKey(n);
    }

    public static boolean eqs(int n) {
        cfn cfn2 = SFSkillConstants.bwq(n);
        return cfn2 != null && cfn2.getName().toLowerCase().contains("mastery");
    }

    public static int eqt(int n) {
        cfn cfn2 = SFSkillConstants.bwq(n);
        if (cfn2 == null) {
            return n;
        }
        String string = cfn2.getName();
        int n2 = string.toLowerCase().lastIndexOf(" mastery");
        if (n2 <= 0) {
            return n;
        }
        int n3 = SFSkillConstants.aqr(string.substring(0, n2));
        return n3 > 0 ? n3 : n;
    }

    public static Map bwd(int n) {
        Map map = (Map)vvc.get(n);
        if (map == null) {
            map = ner.rzk();
            vvc.put(n, map);
        }
        return map;
    }

    public static Map bwe(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingRecipeMap() CraftingSkillType is invalid.");
            return null;
        }
        return dhc.bwd(n);
    }

    public static int[] aad(int n, int n2, boolean bl) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingResourceRoots() CraftingSkillType is invalid.");
            return null;
        }
        if (n2 <= 0) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingResourceRoots() WorkStationResourceType is invalid.");
            return null;
        }
        for (Map.Entry entry : SFGamelogicInfo.scw().entrySet()) {
            dez dez2 = (dez)entry.getKey();
            if (dez2.vkv != n || dez2.vkw != n2) continue;
            dey dey2 = (dey)entry.getValue();
            return dey2.vkt;
        }
        if (!bl) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)("getCraftingResourceRoots() No workstationinfo found for craftingskill '" + SFGamelogicInfo.sbz().dww(n) + "'"));
        }
        return null;
    }

    public static float aaa(SFActiveSkill sFActiveSkill, deh deh2) {
        if (sFActiveSkill == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingSkillLevel() Skill is null.");
            return 0.0f;
        }
        if (deh2 == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingSkillLevel() Recipe is null.");
            return 0.0f;
        }
        dek[] dekArray = deh2.igb();
        if (dekArray == null) {
            return sFActiveSkill.ioo();
        }
        int n = dekArray.length;
        for (int i = 0; i < n; ++i) {
            if (!dekArray[i].ubs) continue;
            return sFActiveSkill.ioi().bzw(dekArray[i].SkillType);
        }
        return sFActiveSkill.ioo();
    }

    public static int[] bwf(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"getCraftingSkillTypes() WorkStationResourceType is invalid.");
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : SFGamelogicInfo.scw().entrySet()) {
            dez dez2 = (dez)entry.getKey();
            if (dez2.vkw != n) continue;
            arrayList.add(dez2.vkv);
        }
        Object object = new int[arrayList.size()];
        int n2 = ((Object)object).length;
        for (int i = 0; i < n2; ++i) {
            object[i] = (Integer)arrayList.get(i);
        }
        return object;
    }

    public static double aad(dhf dhf2, deh deh2) {
        return 0.0;
    }

    public static boolean aab(dhf dhf2, int n) {
        if (dhf2 == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"isAvailableForCrafting() Skill is null.");
            return false;
        }
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"isAvailableForCrafting() ResourceType is invalid.");
            return false;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)("isAvailableForCrafting() Skill '" + dhf2.ioq() + "' is not an activeskill."));
            return false;
        }
        deh deh2 = dhc.aeb(dhf2.aod(), n);
        if (deh2 == null) {
            return false;
        }
        return dhc.aaf(dhf2, deh2);
    }

    public static boolean aae(dhf dhf2, deh deh2) {
        if (dhf2 == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"isAvailableForCrafting() Skill is null.");
            return false;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)("isAvailableForCrafting() Skill '" + dhf2.ioq() + "' is not an activeskill."));
            return false;
        }
        if (deh2 == null) {
            return false;
        }
        return dhc.aaf(dhf2, deh2);
    }

    public static boolean aaf(dhf dhf2, deh deh2) {
        if (dhf2 == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"checkRecipeRequirements() Skill is null.");
            return false;
        }
        if (deh2 == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)"checkRecipeRequirements() Recipe is null.");
            return false;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)("checkRecipeRequirements() Skill '" + dhf2.ioq() + "' is not an activeskill."));
            return false;
        }
        SFActiveSkill sFActiveSkill = (SFActiveSkill)dhf2;
        axn[] axnArray = sFActiveSkill.ilz();
        if (axnArray == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)("checkRecipeRequirements() CraftingSkill '" + dhf2.ioq() + "' contains no constraints."));
            return false;
        }
        int n = axnArray.length;
        for (int i = 0; i < n; ++i) {
            if (!(axnArray[i] instanceof axr)) continue;
            return ((axr)axnArray[i]).aab(deh2);
        }
        nhv.aav((int)5, (String)"SFCraftingConstants", (String)("checkRecipeRequirements() CraftingSkill '" + dhf2.ioq() + "' contains no CraftingRequirementConstraint."));
        return false;
    }

    public static int aec(int n, int n2) {
        deh deh2 = dhc.aeb(n, n2);
        if (deh2 != null) {
            dek[] dekArray = deh2.igb();
            dek dek2 = dekArray[0];
            float f = dek2.SkillLevel;
            if (dek2.igg().toLowerCase().contains("mastery")) {
                f += 100.0f;
            }
            if (f < 25.0f) {
                return 1;
            }
            if (f < 50.0f) {
                return 2;
            }
            if (f < 75.0f) {
                return 3;
            }
            if (f < 100.0f) {
                return 4;
            }
            if (f < 125.0f) {
                return 5;
            }
            if (f < 150.0f) {
                return 6;
            }
            if (f < 175.0f) {
                return 7;
            }
            if (f < 200.0f) {
                return 8;
            }
            return 9;
        }
        return 0;
    }

    public static int bwg(int n) {
        cfn cfn2 = SFSkillConstants.bwq(n);
        if (cfn2 == null) {
            return -1;
        }
        String string = String.format("%s Mastery", cfn2.getName());
        return SFSkillConstants.aqr(string);
    }

    public static int aae(agi agi2) {
        Integer n;
        String string = agi2.aqc();
        if (string.trim().equals("")) {
            return -1;
        }
        if (!string.contains(";")) {
            return -1;
        }
        String[] stringArray = string.split(";");
        SFColorRGBA sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException((String)stringArray[0]);
        float f = 0.0f;
        try {
            f = Float.parseFloat(stringArray[1]);
        }
        catch (Exception exception) {
            // empty catch block
        }
        SFColorRGBA sFColorRGBA2 = SFColorRGBA.parseColorRGBA_NoException((String)stringArray[2]);
        float f2 = 0.0f;
        try {
            f2 = Float.parseFloat(stringArray[3]);
        }
        catch (Exception exception) {
            // empty catch block
        }
        String string2 = "";
        if (sFColorRGBA != null) {
            string2 = SFColorFactory.abp((SFColorRGBA)sFColorRGBA);
        }
        String string3 = "";
        if (sFColorRGBA2 != null) {
            string3 = SFColorFactory.abp((SFColorRGBA)sFColorRGBA2);
        }
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        if (f > 0.0f && (n = (Integer)SFGamelogicInfo.sdg().get(string2)) != null) {
            n2 = dhc.aec(SFSkillConstants.wdu, n);
        }
        if (f2 > 0.0f && (n = (Integer)SFGamelogicInfo.sdg().get(string3)) != null) {
            n3 = dhc.aec(SFSkillConstants.wdu, n);
        }
        if (n3 > (n4 = n2)) {
            n4 = n3;
        }
        if (n4 <= 0) {
            return 0;
        }
        return Math.max(n2, n3);
    }

    public static String[] aqq(String string) {
        SFColorRGBA sFColorRGBA;
        String[] stringArray = new String[]{"", ""};
        String[] stringArray2 = string.split(";");
        float f = 0.0f;
        try {
            f = Float.parseFloat(stringArray2[1]);
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (f > 0.0f && (sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException((String)stringArray2[0])) != null) {
            stringArray[0] = sFColorRGBA.r + "," + sFColorRGBA.g + "," + sFColorRGBA.b;
        }
        try {
            f = Float.parseFloat(stringArray2[3]);
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (f > 0.0f && (sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException((String)stringArray2[2])) != null) {
            stringArray[1] = sFColorRGBA.r + "," + sFColorRGBA.g + "," + sFColorRGBA.b;
        }
        return stringArray;
    }

    private static ddz aaj(SFActiveSkill sFActiveSkill) {
        assert (sFActiveSkill != null);
        axn[] axnArray = sFActiveSkill.ilz();
        if (axnArray == null) {
            nhv.aav((int)5, (String)"SFCraftingConstants", (String)("getCraftingToolIngredient() CraftingSkill '" + sFActiveSkill.ioq() + "' contains no constraints."));
            return null;
        }
        int n = axnArray.length;
        for (int i = 0; i < n; ++i) {
            ayp ayp2;
            if (!(axnArray[i] instanceof ayp) || !ResourceTree.aak((ayp2 = (ayp)axnArray[i]).cgd(), SFResourceConstants.urk, false)) continue;
            ddz ddz2 = new ddz();
            ddz2.ResourceType = ayp2.cgd();
            ddz2.gjm = ayp2.byd();
            return ddz2;
        }
        nhv.aav((int)5, (String)"SFCraftingConstants", (String)("getCraftingToolIngredient() CraftingSkill '" + sFActiveSkill.ioq() + "' contains no ResourceQuantityConstraint for the tool."));
        return null;
    }

    private dhc() {
        this.iof();
        this.iog();
    }

    private void iof() {
    }

    private void iog() {
        ddj ddj2 = vuz;
        ddj2.AttributeType = 1234;
        ddj2.tvn = false;
        ddj2.tvq = 0.0f;
        ddj2.tvo = 0.0f;
        ddj2.tvr = 0.0f;
        ddj2.tvp = 0.0f;
        ddj2 = vva;
        ddj2.AttributeType = 0;
        ddj2.tvn = false;
        ddj2.tvq = 0.0f;
        ddj2.tvo = 0.0f;
        ddj2.tvr = 0.0f;
        ddj2.tvp = 0.0f;
        ddj2 = vvb;
        ddj2.AttributeType = 640;
        ddj2.tvn = true;
        ddj2.tvq = 0.0f;
        ddj2.tvo = 0.0f;
        ddj2.tvr = 0.0f;
        ddj2.tvp = 0.0f;
    }
}


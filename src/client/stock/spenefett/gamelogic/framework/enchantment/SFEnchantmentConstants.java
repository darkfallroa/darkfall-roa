// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.enchantment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class SFEnchantmentConstants {
    public static final int hfy = 5;
    public static final float hfz = 5.0f;
    public static final int hga = 1;
    public static final float hgb = 100.0f;
    public static final float hgc = 0.0f;
    public static final float hgd = -100.0f;
    public static final float hge = 100.0f;
    public static final float hgf = 10.0f;
    public static final float hgg = 2.0f;
    public static final float hgh = 50.0f;
    public static final int hgi = 50;
    public static final int hgj = 0;
    public static final int hgk = 1;
    public static final int hgl = 2;
    public static final int hgm = 3;
    public static final ddj hgn = new ddj();
    public static final ddj hgo = new ddj();
    private static final azp[] hgp = new azp[((SFEnchantmentConstants$EnchantmentSlotTypes[])SFEnchantmentConstants$EnchantmentSlotTypes.class.getEnumConstants()).length];
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private static final Map hgq = ner.rzk();
    private static final float cmfm = 0.005f;

    public static float acg(float f) {
        return (18.0f * f + 5.0f) / 8.5f;
    }

    public static float ach(float f) {
        return (f * 8.5f - 5.0f) / 18.0f;
    }

    public static boolean aaa(cfj cfj2, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes, float f) {
        assert (sFEnchantmentConstants$EnchantmentSlotTypes != null);
        assert (cfj2 != null);
        assert (f >= 1.0f && f <= 100.0f);
        if (SFEnchantmentConstants.aab(sFEnchantmentConstants$EnchantmentSlotTypes) && !SFEnchantmentConstants.aaf(cfj2.getResourceType(), f)) {
            return false;
        }
        switch (sFEnchantmentConstants$EnchantmentSlotTypes.ordinal()) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                return !cfj2.acw(1616);
            }
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                return !cfj2.acw(1600);
            }
            case 9: 
            case 10: 
            case 11: 
            case 12: {
                return !cfj2.acw(1584);
            }
        }
        return true;
    }

    public static azl aoh(int n) {
        if (!SFResourceConstants.bri(n)) {
            return null;
        }
        return (azl)hgq.get(n);
    }

    public static float aaj(int n, int n2, float f) {
        afu afu2;
        if (ResourceTree.adz(n, SFResourceConstants.ugn)) {
            return f;
        }
        float f2 = SFResourceConstants.bqm(n2).eyh();
        if (f2 == 1.0f) {
            return f;
        }
        dem dem2 = SFResourceConstants.bsp(n);
        afu afu3 = afu2 = dem2 != null ? dem2.adb(640) : null;
        if (afu2 == null) {
            nhv.aav(4, "SFEnchantmentConstants", "getTransmuteSourceRank() No listed 'Weapon Basic Damage' for '" + ResourceTree.dww(n) + "', using its listed rank.");
            return f;
        }
        float f3 = f - afu2.aom() * (1.0f - f2) / 0.005f;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        } else if (f3 > 80.0f) {
            f3 = 80.0f;
        }
        return f3;
    }

    public static boolean abp(int n, int n2) {
        float f;
        azl azl2 = (azl)hgq.get(n);
        if (azl2 == null) {
            nhv.aav(5, "SFEnchantmentConstants", "canGemGemAcceptsMaterial() Provided Gem type does not correspond to a gem resource!");
            return false;
        }
        float f2 = azl2.chh();
        if (ResourceTree.adz(n2, SFResourceConstants.ulp)) {
            f = 5.0f;
        } else {
            afu afu2 = (afu)SFResourceConstants.adv(n2, 1088);
            if (afu2 == null) {
                nhv.aav(5, "SFEnchantmentConstants", "canGemGemAcceptsMaterial() Could not find 'Quality' for '" + ResourceTree.dww(n2) + "'");
                return false;
            }
            f = afu2.aom();
        }
        return f <= f2;
    }

    public static boolean aaf(int n, float f) {
        float f2 = 0.0f;
        if (ResourceTree.adz(n, SFResourceConstants.ulp)) {
            f2 = 5.0f;
        } else {
            afu afu2 = (afu)SFResourceConstants.adv(n, 1088);
            if (afu2 == null) {
                nhv.aav(5, "SFEnchantmentConstants", "containsValidQuality() Could not find 'Quality' for '" + ResourceTree.dww(n) + "'");
                return false;
            }
            f2 = afu2.aom();
        }
        float f3 = SFEnchantmentConstants.aci(f);
        return f2 <= f3;
    }

    public static final int aok(int n) {
        switch (n) {
            case 1: {
                return 1600;
            }
            case 2: {
                return 1584;
            }
            case 0: {
                return 1616;
            }
        }
        return -1;
    }

    public static SFEnchantmentConstants$EnchantmentType[] aol(int n) {
        if (!SFResourceConstants.brh(n) && !SFResourceConstants.bri(n)) {
            return new SFEnchantmentConstants$EnchantmentType[0];
        }
        if (ResourceTree.adz(n, SFResourceConstants.ujb)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.POSTFIX};
        }
        if (ResourceTree.adz(n, SFResourceConstants.uge)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$EnchantmentType.TRANSMUTATION};
        }
        if (ResourceTree.adz(n, SFResourceConstants.ugn)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$EnchantmentType.TRANSMUTATION};
        }
        if (ResourceTree.adz(n, SFResourceConstants.ugo)) {
            if (ResourceTree.adz(n, SFResourceConstants.ugu)) {
                return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$EnchantmentType.POSTFIX};
            }
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$EnchantmentType.TRANSMUTATION};
        }
        if (ResourceTree.adz(n, SFResourceConstants.urq)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.POSTFIX};
        }
        if (ResourceTree.adz(n, SFResourceConstants.urr)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.POSTFIX};
        }
        if (ResourceTree.adz(n, SFResourceConstants.ulo)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.POSTFIX};
        }
        if (SFResourceConstants.bri(n)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$EnchantmentType.TRANSMUTATION};
        }
        if (ResourceTree.adz(n, SFResourceConstants.ujc)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$EnchantmentType.EFFMULT, SFEnchantmentConstants$EnchantmentType.DURMULT};
        }
        nhv.aav(5, "SFEnchantmentConstants", "getAvailableEnchantmentTypes() Invalid resource provided: '" + ResourceTree.dww(n) + "'");
        return new SFEnchantmentConstants$EnchantmentType[0];
    }

    public static final azp aaa(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            nhv.aav(5, "SFEnchantmentConstants", "getEnchantmentSlotInfo() EnchantmentSlotType is null.");
            return null;
        }
        return hgp[sFEnchantmentConstants$EnchantmentSlotTypes.ordinal()];
    }

    public static SFRecipeEnchantment afc(String string) {
        if (string == null) {
            nhv.aav(5, "SFEnchantmentConstants", "getRecipeEnchantment() RecipeName is null.");
            return null;
        }
        for (SFRecipeEnchantment sFRecipeEnchantment : SFGamelogicInfo.scd().values()) {
            if (!sFRecipeEnchantment.Name.equalsIgnoreCase(string)) continue;
            return sFRecipeEnchantment;
        }
        return null;
    }

    public static Map chi() {
        return hgq;
    }

    public static SFRecipeTransmutation afd(String string) {
        if (string == null) {
            nhv.aav(5, "SFEnchantmentConstants", "getRecipeTransmutation() RecipeName is null.");
            return null;
        }
        for (SFRecipeTransmutation sFRecipeTransmutation : SFGamelogicInfo.sce().values()) {
            if (!sFRecipeTransmutation.Name.equalsIgnoreCase(string)) continue;
            return sFRecipeTransmutation;
        }
        return null;
    }

    public static boolean aab(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        switch (sFEnchantmentConstants$EnchantmentSlotTypes.ordinal()) {
            case 0: 
            case 1: 
            case 5: 
            case 9: {
                return false;
            }
        }
        return true;
    }

    public static boolean aaa(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes, int n) {
        assert (sFEnchantmentConstants$EnchantmentSlotTypes != null);
        azp azp2 = SFEnchantmentConstants.aaa(sFEnchantmentConstants$EnchantmentSlotTypes);
        return n >= azp2.hhb;
    }

    public static float bcn(float f) {
        for (float f2 = 1.0f; f2 <= 100.0f; f2 += 1.0f) {
            if (!(f <= SFEnchantmentConstants.aci(f2))) continue;
            return f2;
        }
        return -1.0f;
    }

    public static List bfb(float f) {
        float f2 = Float.MAX_VALUE;
        for (Object object : hgq.values()) {
            if (!(((azl)object).chh() >= f) || !(((azl)object).chh() < f2)) continue;
            f2 = ((azl)object).chh();
        }
        ArrayList arrayList = new ArrayList();
        for (azl azl2 : hgq.values()) {
            if (azl2.chh() != f2) continue;
            arrayList.add(azl2.chf());
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static float aci(float f) {
        if (f < 1.0f) {
            nhv.aav(5, "SFEnchantmentConstants", "getMaximumQuality() SkillLevel is invalid.");
            return 0.0f;
        }
        if (f > 100.0f) {
            float f2 = f;
            f = 100.0f;
            nhv.aav(5, "SFEnchantmentConstants", "Defaulting to max level.  Old level: " + f2);
        }
        if (f < 25.0f) {
            return 1.0f;
        }
        if (f < 50.0f) {
            return 2.0f;
        }
        if (f < 75.0f) {
            return 3.0f;
        }
        if (f < 100.0f) {
            return 4.0f;
        }
        return 5.0f;
    }

    private static int afe(String string) {
        assert (string != null);
        azm azm2 = SFGamelogicInfo.brc(string);
        if (azm2 == null) {
            nhv.aav(5, "SFEnchantmentConstants", "getEnchantmentInfoType() EnchantmentInfoName '" + string + "' is invalid.");
            assert (false);
            return -1;
        }
        return azm2.Type;
    }

    public static void aaa(String string, float f, String string2, int n) {
        int n2 = ResourceTree.arm(string);
        if (n2 < 0) {
            return;
        }
        if (!SFResourceConstants.bri(n2)) {
            return;
        }
        int n3 = ResourceTree.arm(string2);
        if (n3 < 0) {
            return;
        }
        if (!ResourceTree.adz(n3, SFResourceConstants.umi)) {
            return;
        }
        if (f < 0.0f) {
            return;
        }
        azl azl2 = new azl();
        azl2.aof(n2);
        azl2.aog(n3);
        azl2.acf(f);
        azl2.abz(n);
        hgq.put(azl2.chf(), azl2);
    }

    static {
        SFEnchantmentConstants.hgn.AttributeType = 0;
        SFEnchantmentConstants.hgn.tvn = false;
        SFEnchantmentConstants.hgn.tvo = 0.02f;
        SFEnchantmentConstants.hgn.tvq = -0.1f;
        SFEnchantmentConstants.hgn.tvp = 0.05f;
        SFEnchantmentConstants.hgn.tvr = -0.02f;
        SFEnchantmentConstants.hgo.AttributeType = 640;
        SFEnchantmentConstants.hgo.tvn = true;
        SFEnchantmentConstants.hgo.tvo = 0.05f;
        SFEnchantmentConstants.hgo.tvq = 0.0f;
        SFEnchantmentConstants.hgo.tvp = 0.25f;
        SFEnchantmentConstants.hgo.tvr = 0.2f;
        SFEnchantmentConstants.hgo.tvs = true;
        SFEnchantmentConstants.hgp[0] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.ITEM, 1, SFResourceConstants.uky);
        SFEnchantmentConstants.hgp[1] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_RARE_INGREDIENT, 1, SFResourceConstants.ulp);
        SFEnchantmentConstants.hgp[2] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_1, 5, SFResourceConstants.ulq);
        SFEnchantmentConstants.hgp[3] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_2, 5, SFResourceConstants.ulq);
        SFEnchantmentConstants.hgp[4] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_3, 5, SFResourceConstants.ulq);
        SFEnchantmentConstants.hgp[5] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_RARE_INGREDIENT, 1, SFResourceConstants.ulp);
        SFEnchantmentConstants.hgp[6] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_1, 5, SFResourceConstants.ulq);
        SFEnchantmentConstants.hgp[7] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_2, 5, SFResourceConstants.ulq);
        SFEnchantmentConstants.hgp[8] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_3, 5, SFResourceConstants.ulq);
        SFEnchantmentConstants.hgp[9] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_RARE_INGREDIENT, 1, SFResourceConstants.ulp);
        SFEnchantmentConstants.hgp[10] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_INGREDIENT_1, 5, SFResourceConstants.ulq);
        SFEnchantmentConstants.hgp[11] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_INGREDIENT_2, 5, SFResourceConstants.ulq);
        SFEnchantmentConstants.hgp[12] = new azp(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_INGREDIENT_3, 5, SFResourceConstants.ulq);
    }
}


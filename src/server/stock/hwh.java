// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;

public class hwh {
    public static final int iCX = 5;
    public static final float iCY = 5.0f;
    public static final int iCZ = 1;
    public static final float iDa = 100.0f;
    public static final float iDb = 0.0f;
    public static final float iDc = -100.0f;
    public static final float iDd = 100.0f;
    public static final float iDe = 10.0f;
    public static final float iDf = 2.0f;
    public static final float iDg = 50.0f;
    public static final int iDh = 50;
    public static final int iDi = 0;
    public static final int iDj = 1;
    public static final int iDk = 2;
    public static final int iDl = 3;
    public static final fyb fBo = new fyb();
    public static final fyb fBp = new fyb();
    private static final ln[] iDm = new ln[((SFEnchantmentConstants$EnchantmentSlotTypes[])SFEnchantmentConstants$EnchantmentSlotTypes.class.getEnumConstants()).length];
    private static dux ResourceTree = hsj.bvJ();
    private static hwh iDn = new hwh();

    public static boolean a(hkl hkl2, SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes, float f2) {
        assert (sFEnchantmentConstants$EnchantmentSlotTypes != null);
        assert (hkl2 != null);
        assert (f2 >= 1.0f && f2 <= 100.0f);
        if (hwh.e(sFEnchantmentConstants$EnchantmentSlotTypes) && !hwh.t(hkl2.br(), f2)) {
            return false;
        }
        switch (sFEnchantmentConstants$EnchantmentSlotTypes) {
            case TRANSMUTATION_RARE_INGREDIENT: 
            case TRANSMUTATION_INGREDIENT_1: 
            case TRANSMUTATION_INGREDIENT_2: 
            case TRANSMUTATION_INGREDIENT_3: {
                return !hkl2.jr(1616);
            }
            case PREFIX_RARE_INGREDIENT: 
            case PREFIX_INGREDIENT_1: 
            case PREFIX_INGREDIENT_2: 
            case PREFIX_INGREDIENT_3: {
                return !hkl2.jr(1600);
            }
            case POSTFIX_RARE_INGREDIENT: 
            case POSTFIX_INGREDIENT_1: 
            case POSTFIX_INGREDIENT_2: 
            case POSTFIX_INGREDIENT_3: {
                return !hkl2.jr(1584);
            }
        }
        return true;
    }

    public static boolean t(int n2, float f2) {
        float f3 = 0.0f;
        if (ResourceTree.isDescendant(n2, lft.laH)) {
            f3 = 5.0f;
        } else {
            efr efr2 = (efr)lft.cf(n2, 1088);
            if (efr2 == null) {
                dkh.c(5, "SFEnchantmentConstants", "containsValidQuality() Could not find 'Quality' for '" + ResourceTree.getName(n2) + "'");
                return false;
            }
            f3 = efr2.OX();
        }
        float f4 = hwh.hF(f2);
        return f3 <= f4;
    }

    public static SFEnchantmentConstants$EnchantmentType[] Bg(int n2) {
        if (!lft.Jf(n2)) {
            return new SFEnchantmentConstants$EnchantmentType[0];
        }
        if (ResourceTree.isDescendant(n2, lft.kZU)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.POSTFIX};
        }
        if (ResourceTree.isDescendant(n2, lft.kZf)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$EnchantmentType.TRANSMUTATION};
        }
        if (ResourceTree.isDescendant(n2, lft.kZm)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$EnchantmentType.TRANSMUTATION};
        }
        if (ResourceTree.isDescendant(n2, lft.kZn)) {
            if (ResourceTree.isDescendant(n2, lft.kZt)) {
                return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$EnchantmentType.POSTFIX};
            }
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.PREFIX, SFEnchantmentConstants$EnchantmentType.POSTFIX, SFEnchantmentConstants$EnchantmentType.TRANSMUTATION};
        }
        if (ResourceTree.isDescendant(n2, lft.lcw)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.POSTFIX};
        }
        if (ResourceTree.isDescendant(n2, lft.lcx)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.POSTFIX};
        }
        if (ResourceTree.isDescendant(n2, lft.laG)) {
            return new SFEnchantmentConstants$EnchantmentType[]{SFEnchantmentConstants$EnchantmentType.POSTFIX};
        }
        dkh.c(5, "SFEnchantmentConstants", "getAvailableEnchantmentTypes() Invalid resource provided: '" + ResourceTree.getName(n2) + "'");
        return new SFEnchantmentConstants$EnchantmentType[0];
    }

    public static final ln d(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            dkh.c(5, "SFEnchantmentConstants", "getEnchantmentSlotInfo() EnchantmentSlotType is null.");
            return null;
        }
        return iDm[sFEnchantmentConstants$EnchantmentSlotTypes.ordinal()];
    }

    public static SFRecipeEnchantment mR(String string) {
        if (string == null) {
            dkh.c(5, "SFEnchantmentConstants", "getRecipeEnchantment() RecipeName is null.");
            return null;
        }
        for (SFRecipeEnchantment sFRecipeEnchantment : hsj.bvP().values()) {
            if (!sFRecipeEnchantment.Name.equalsIgnoreCase(string)) continue;
            return sFRecipeEnchantment;
        }
        return null;
    }

    public static SFRecipeTransmutation mS(String string) {
        if (string == null) {
            dkh.c(5, "SFEnchantmentConstants", "getRecipeTransmutation() RecipeName is null.");
            return null;
        }
        for (SFRecipeTransmutation sFRecipeTransmutation : hsj.bvQ().values()) {
            if (!sFRecipeTransmutation.Name.equalsIgnoreCase(string)) continue;
            return sFRecipeTransmutation;
        }
        return null;
    }

    public static boolean e(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        switch (sFEnchantmentConstants$EnchantmentSlotTypes) {
            case TRANSMUTATION_RARE_INGREDIENT: 
            case PREFIX_RARE_INGREDIENT: 
            case POSTFIX_RARE_INGREDIENT: 
            case ITEM: {
                return false;
            }
        }
        return true;
    }

    public static boolean a(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes, int n2) {
        assert (sFEnchantmentConstants$EnchantmentSlotTypes != null);
        ln ln2 = hwh.d(sFEnchantmentConstants$EnchantmentSlotTypes);
        return n2 >= ln2.sb;
    }

    private static float hF(float f2) {
        if (f2 < 1.0f || f2 > 100.0f) {
            dkh.c(5, "SFEnchantmentConstants", "getMaximumQuality() SkillLevel is invalid.");
            return 0.0f;
        }
        if (f2 < 25.0f) {
            return 1.0f;
        }
        if (f2 < 50.0f) {
            return 2.0f;
        }
        if (f2 < 75.0f) {
            return 3.0f;
        }
        if (f2 < 100.0f) {
            return 4.0f;
        }
        return 5.0f;
    }

    private static int mT(String string) {
        assert (string != null);
        hek hek2 = hsj.mD(string);
        if (hek2 == null) {
            dkh.c(5, "SFEnchantmentConstants", "getEnchantmentInfoType() EnchantmentInfoName '" + string + "' is invalid.");
            assert (false);
            return -1;
        }
        return hek2.Type;
    }

    private hwh() {
        this.init();
    }

    private void init() {
        hwh.fBo.AttributeType = 0;
        hwh.fBo.gZl = false;
        hwh.fBo.gZm = 0.02f;
        hwh.fBo.gZo = -0.1f;
        hwh.fBo.gZn = 0.05f;
        hwh.fBo.gZp = -0.02f;
        hwh.fBp.AttributeType = 640;
        hwh.fBp.gZl = true;
        hwh.fBp.gZm = 0.05f;
        hwh.fBp.gZo = 0.0f;
        hwh.fBp.gZn = 0.25f;
        hwh.fBp.gZp = 0.2f;
        hwh.iDm[0] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.ITEM, 1, lft.lau);
        hwh.iDm[1] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_RARE_INGREDIENT, 1, lft.laH);
        hwh.iDm[2] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_1, 5, lft.laI);
        hwh.iDm[3] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_2, 5, lft.laI);
        hwh.iDm[4] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_3, 5, lft.laI);
        hwh.iDm[5] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_RARE_INGREDIENT, 1, lft.laH);
        hwh.iDm[6] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_1, 5, lft.laI);
        hwh.iDm[7] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_2, 5, lft.laI);
        hwh.iDm[8] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_3, 5, lft.laI);
        hwh.iDm[9] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_RARE_INGREDIENT, 1, lft.laH);
        hwh.iDm[10] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_INGREDIENT_1, 5, lft.laI);
        hwh.iDm[11] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_INGREDIENT_2, 5, lft.laI);
        hwh.iDm[12] = new ln(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_INGREDIENT_3, 5, lft.laI);
    }
}


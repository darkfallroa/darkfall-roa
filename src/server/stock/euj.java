// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;

public class euj {
    private static final int fBk = 0;
    private static final int fBl = 1;
    private static final int fBm = 2;
    public static final fyb fBn = new fyb();
    public static final fyb fBo = new fyb();
    public static final fyb fBp = new fyb();
    private static Map[] aMf = null;
    private static dux ResourceTree = hsj.bvJ();
    private static euj fBq = new euj();

    public static int[] l(kor kor2, aax aax2) {
        if (kor2 == null) {
            dkh.c(5, "SFCraftingConstants", "getAvailableIngredientQuantities() Skill is null.");
            return null;
        }
        if (aax2 == null) {
            dkh.c(5, "SFCraftingConstants", "getAvailableIngredientQuantities() Recipe is null.");
            return null;
        }
        if (!(kor2 instanceof loa)) {
            dkh.c(5, "SFCraftingConstants", "getAvailableIngredientQuantities() Skill '" + kor2.getName() + "' is not an activeskill.");
            return null;
        }
        loa loa2 = (loa)kor2;
        lfn[] lfnArray = loa2.cnT();
        if (lfnArray == null) {
            dkh.c(5, "SFCraftingConstants", "getAvailableIngredientQuantities() CraftingSkill '" + kor2.getName() + "' contains no constraints.");
            return null;
        }
        boolean bl2 = true;
        int n2 = lfnArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(lfnArray[i2] instanceof czr)) continue;
            return ((czr)lfnArray[i2]).c(aax2);
        }
        dkh.c(5, "SFCraftingConstants", "getAvailableIngredientQuantities() Skill '" + kor2.getName() + "' contains no CraftingIngredientConstraint.");
        return null;
    }

    public static float m(kor kor2, aax aax2) {
        if (kor2 == null) {
            dkh.c(5, "SFCraftingConstants", "getCraftingChanceOfSuccess() Skill is null.");
            return 0.0f;
        }
        if (aax2 == null) {
            dkh.c(5, "SFCraftingConstants", "getCraftingChanceOfSuccess() Recipe is null.");
            return 0.0f;
        }
        if (!(kor2 instanceof loa)) {
            dkh.c(5, "SFCraftingConstants", "getCraftingChanceOfSuccess() Skill '" + kor2.getName() + "' is not an activeskill.");
            return 0.0f;
        }
        float f2 = djw.a(kor2, 1537, aax2);
        if (f2 < 0.0f) {
            dkh.c(5, "SFCraftingConstants", "getCraftingChanceOfSuccess() ChanceOfSuccess < 0.0f");
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        return f2;
    }

    public static hou[] n(kor kor2, aax aax2) {
        if (kor2 == null) {
            dkh.c(5, "SFCraftingConstants", "getCraftingIngredients() Skill is null.");
            return null;
        }
        if (aax2 == null) {
            dkh.c(5, "SFCraftingConstants", "getCraftingIngredients() Recipe is null.");
            return null;
        }
        if (!(kor2 instanceof loa)) {
            dkh.c(5, "SFCraftingConstants", "getCraftingIngredients() Skill '" + kor2.getName() + "' is not an activeskill.");
            return null;
        }
        assert (aax2.Ingredients != null);
        assert (aax2.Ingredients.length > 0);
        hou[] houArray = new hou[aax2.Ingredients.length + 1];
        houArray[0] = euj.g((loa)kor2);
        if (houArray[0] == null) {
            dkh.c(5, "SFCraftingConstants", "getCraftingIngredients() Ingredient for the craftingtool is null.");
            return null;
        }
        System.arraycopy(aax2.Ingredients, 0, houArray, 1, aax2.Ingredients.length);
        return houArray;
    }

    public static aax aN(int n2, int n3) {
        if (n2 <= 0) {
            dkh.c(5, "SFCraftingConstants", "getCraftingRecipe() CraftingSkillType is invalid.");
            return null;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFCraftingConstants", "getCraftingRecipe() ResourceType is invalid.");
            return null;
        }
        return (aax)euj.rA(n2).get(n3);
    }

    public static int[] aIm() {
        return new int[]{0, 1, 2};
    }

    public static Map ry(int n2) {
        if (n2 != 0 && n2 != 1 && n2 != 2) {
            return null;
        }
        return aMf[n2];
    }

    public static int rz(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFCraftingConstants", "getCraftingRecipeMap() CraftingSkillType is invalid.");
            assert (false);
            return -1;
        }
        if (n2 == arc.aTG) {
            return 1;
        }
        if (n2 == arc.aTT) {
            return 2;
        }
        return 0;
    }

    public static Map rA(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFCraftingConstants", "getCraftingRecipeMap() CraftingSkillType is invalid.");
            return null;
        }
        if (n2 == arc.aTG) {
            return aMf[1];
        }
        if (n2 == arc.aTT) {
            return aMf[2];
        }
        return aMf[0];
    }

    public static int[] c(int n2, int n3, boolean bl2) {
        if (n2 <= 0) {
            dkh.c(5, "SFCraftingConstants", "getCraftingResourceRoots() CraftingSkillType is invalid.");
            return null;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFCraftingConstants", "getCraftingResourceRoots() WorkStationResourceType is invalid.");
            return null;
        }
        for (Map.Entry entry : hsj.bwi().entrySet()) {
            asb asb2 = (asb)entry.getKey();
            if (asb2.aZq != n2 || asb2.akl != n3) continue;
            fkp fkp2 = (fkp)entry.getValue();
            return fkp2.gfY;
        }
        if (!bl2) {
            dkh.c(5, "SFCraftingConstants", "getCraftingResourceRoots() No workstationinfo found for craftingskill '" + hsj.bvK().getName(n2) + "'");
        }
        return null;
    }

    public static float a(loa loa2, aax aax2) {
        if (loa2 == null) {
            dkh.c(5, "SFCraftingConstants", "getCraftingSkillLevel() Skill is null.");
            return 0.0f;
        }
        if (aax2 == null) {
            dkh.c(5, "SFCraftingConstants", "getCraftingSkillLevel() Recipe is null.");
            return 0.0f;
        }
        jhw[] jhwArray = aax2.rp();
        if (jhwArray == null) {
            return loa2.cdw();
        }
        int n2 = jhwArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!jhwArray[i2].jAE) continue;
            return loa2.aty().Gx(jhwArray[i2].SkillType);
        }
        return loa2.cdw();
    }

    public static int[] rB(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFCraftingConstants", "getCraftingSkillTypes() WorkStationResourceType is invalid.");
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        for (Map.Entry entry : hsj.bwi().entrySet()) {
            asb asb2 = (asb)entry.getKey();
            if (asb2.akl != n2) continue;
            arrayList.add(asb2.aZq);
        }
        Object object = new int[arrayList.size()];
        int n3 = ((Object)object).length;
        for (int i2 = 0; i2 < n3; ++i2) {
            object[i2] = (Integer)arrayList.get(i2);
        }
        return object;
    }

    public static double o(kor kor2, aax aax2) {
        if (kor2 == null) {
            dkh.c(5, "SFCraftingConstants", "getEstimatedCraftingTime() Skill is null.");
            return 0.0;
        }
        if (aax2 == null) {
            dkh.c(5, "SFCraftingConstants", "getEstimatedCraftingTime() Recipe is null.");
            return 0.0;
        }
        if (!(kor2 instanceof loa)) {
            dkh.c(5, "SFCraftingConstants", "getEstimatedCraftingTime() Skill '" + kor2.getName() + "' is not an activeskill.");
            return 0.0;
        }
        double d2 = djw.a(kor2, 1538, aax2);
        if (d2 < 0.0) {
            dkh.c(5, "SFCraftingConstants", "getEstimatedCraftingTime() CraftingTime < 0.0");
            d2 = 0.0;
        }
        return d2;
    }

    public static boolean g(kor kor2, int n2) {
        if (kor2 == null) {
            dkh.c(5, "SFCraftingConstants", "isAvailableForCrafting() Skill is null.");
            return false;
        }
        if (n2 <= 0) {
            dkh.c(5, "SFCraftingConstants", "isAvailableForCrafting() ResourceType is invalid.");
            return false;
        }
        if (!(kor2 instanceof loa)) {
            dkh.c(5, "SFCraftingConstants", "isAvailableForCrafting() Skill '" + kor2.getName() + "' is not an activeskill.");
            return false;
        }
        aax aax2 = euj.aN(kor2.gQ(), n2);
        if (aax2 == null) {
            return false;
        }
        return euj.p(kor2, aax2);
    }

    private static boolean p(kor kor2, aax aax2) {
        if (kor2 == null) {
            dkh.c(5, "SFCraftingConstants", "checkRecipeRequirements() Skill is null.");
            return false;
        }
        if (aax2 == null) {
            dkh.c(5, "SFCraftingConstants", "checkRecipeRequirements() Recipe is null.");
            return false;
        }
        if (!(kor2 instanceof loa)) {
            dkh.c(5, "SFCraftingConstants", "checkRecipeRequirements() Skill '" + kor2.getName() + "' is not an activeskill.");
            return false;
        }
        loa loa2 = (loa)kor2;
        lfn[] lfnArray = loa2.cnT();
        if (lfnArray == null) {
            dkh.c(5, "SFCraftingConstants", "checkRecipeRequirements() CraftingSkill '" + kor2.getName() + "' contains no constraints.");
            return false;
        }
        int n2 = lfnArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(lfnArray[i2] instanceof gvt)) continue;
            return ((gvt)lfnArray[i2]).h(aax2);
        }
        dkh.c(5, "SFCraftingConstants", "checkRecipeRequirements() CraftingSkill '" + kor2.getName() + "' contains no CraftingRequirementConstraint.");
        return false;
    }

    private static hou g(loa loa2) {
        assert (loa2 != null);
        lfn[] lfnArray = loa2.cnT();
        if (lfnArray == null) {
            dkh.c(5, "SFCraftingConstants", "getCraftingToolIngredient() CraftingSkill '" + loa2.getName() + "' contains no constraints.");
            return null;
        }
        int n2 = lfnArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            fx fx2;
            if (!(lfnArray[i2] instanceof fx) || !ResourceTree.b((fx2 = (fx)lfnArray[i2]).br(), lft.lcr, false)) continue;
            hou hou2 = new hou();
            hou2.ResourceType = fx2.br();
            hou2.jW = fx2.eo();
            return hou2;
        }
        dkh.c(5, "SFCraftingConstants", "getCraftingToolIngredient() CraftingSkill '" + loa2.getName() + "' contains no ResourceQuantityConstraint for the tool.");
        return null;
    }

    private euj() {
        this.aIn();
        this.aIo();
    }

    private void aIn() {
        aMf = new Map[3];
        euj.aMf[0] = kvs.cgz();
        euj.aMf[1] = kvs.cgz();
        euj.aMf[2] = kvs.cgz();
    }

    private void aIo() {
        fyb fyb2 = fBn;
        fyb2.AttributeType = 1234;
        fyb2.gZl = false;
        fyb2.gZo = -0.02f;
        fyb2.gZm = 0.05f;
        fyb2.gZp = 0.0f;
        fyb2.gZn = 0.1f;
        fyb2 = fBo;
        fyb2.AttributeType = 0;
        fyb2.gZl = false;
        fyb2.gZo = -0.02f;
        fyb2.gZm = 0.05f;
        fyb2.gZp = 0.0f;
        fyb2.gZn = 0.1f;
        fyb2 = fBp;
        fyb2.AttributeType = 640;
        fyb2.gZl = true;
        fyb2.gZo = -0.01f;
        fyb2.gZm = 0.02f;
        fyb2.gZp = 0.0f;
        fyb2.gZn = 0.05f;
    }
}


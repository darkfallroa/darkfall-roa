// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class cqq {
    private static Map qtt = ner.rzk();
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    private cqq() {
    }

    public static float bhi(int n) {
        switch (n) {
            case 1: {
                return cqq.gvg();
            }
            case 3: {
                return cqq.gvh();
            }
            case 4: {
                return cqq.gvi();
            }
        }
        nhv.aav((int)5, (String)"SFGamelogicFunction", (String)("computeFunction() Could not find function '" + cqs.bhm((int)n) + "'"));
        return 0.0f;
    }

    public static float aaa(int n, css css2) {
        return cqq.aaa(n, css2, 0);
    }

    public static float aaa(int n, css css2, int n2) {
        if (css2 == null) {
            nhv.aav((int)5, (String)"SFGamelogicFunction", (String)"computeFunction() CreaturObject is null.");
            return 0.0f;
        }
        if (!cqq.aab(css2)) {
            nhv.aav((int)5, (String)"SFGamelogicFunction", (String)"computeFunction() CreaturObject is not properly initialized.");
            return 0.0f;
        }
        if (n2 < 0) {
            nhv.aav((int)5, (String)"SFGamelogicFunction", (String)"computeFunction() SkillType is invalid.");
            return 0.0f;
        }
        switch (n) {
            case 2: {
                return cqq.aaa(css2, n2);
            }
            case 5: {
                return cqq.aab(css2, n2);
            }
            case 6: {
                return cqq.aac(css2, n2);
            }
            case 7: {
                return cqq.aad(css2, n2);
            }
            case 8: {
                return cqq.aae(css2, n2);
            }
        }
        nhv.aav((int)5, (String)"SFGamelogicFunction", (String)("computeFunction() Could not find function '" + cqs.bhm((int)n) + "'"));
        return 0.0f;
    }

    private static float gvg() {
        float f = 5.0f;
        return f;
    }

    private static float aaa(css css2, int n) {
        float f = css2.gvx().adf(352);
        float f2 = 0.2f - 0.008f * f;
        return f2;
    }

    private static float gvh() {
        float f = 120.0f;
        return f;
    }

    private static float gvi() {
        float f = 7.0f;
        return f;
    }

    private static float aab(css css2, int n) {
        float f;
        float f2 = css2.gvx().adf(848);
        float f3 = cqq.bhj(n);
        float f4 = cqq.aaa(0.0f, f2 + f3, cqq.bhl(5));
        float f5 = f = cqq.aab(0.5f, f4, cqq.bhl(5));
        return 1.0f;
    }

    private static float aac(css css2, int n) {
        float f = cqq.aaa(css2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        float f2 = css2.had().bzw(71899289);
        float f3 = (60.0f - f) * (1.0f - 0.375f * (f2 / 100.0f));
        float f4 = cqq.aab(0.0f, f3, cqq.bhl(6));
        float f5 = -1.6f * f4;
        return f5;
    }

    private static float aad(css css2, int n) {
        float f;
        float f2 = cqq.aaa(css2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        css2.had();
        float f3 = 100.0f;
        float f4 = f2 - f3 / 5.0f;
        float f5 = f = cqq.aaa(0.0f, f4, cqq.bhl(7));
        return f5;
    }

    private static float aae(css css2, int n) {
        css2.had();
        float f = 100.0f;
        float f2 = cqq.aaa(css2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        float f3 = f - f2 + 50.0f;
        float f4 = cqq.aab(0.0f, f3, cqq.bhl(8));
        float f5 = -0.75f * f4;
        return f5;
    }

    private static boolean aab(css css2) {
        if (css2 == null) {
            nhv.aav((int)5, (String)"SFGamelogicFunction", (String)"checkCreatureObject() CreatureObject is null.");
            return false;
        }
        if (css2.hag() == null) {
            nhv.aav((int)5, (String)"SFGamelogicFunction", (String)"checkCreatureObject() InventoryManager is null.");
            return false;
        }
        if (css2.hag().fgb() == null) {
            nhv.aav((int)5, (String)"SFGamelogicFunction", (String)"checkCreatureObject() Inventory is null.");
            return false;
        }
        return true;
    }

    private static float aaa(float f, float f2, boolean bl) {
        if (f >= f2) {
            return f;
        }
        return f2;
    }

    private static float aab(float f, float f2, boolean bl) {
        if (f <= f2) {
            return f;
        }
        return f2;
    }

    private static float bhj(int n) {
        njq njq2 = (njq)kps.dxj(n);
        if (njq2 == null) {
            nhv.aav((int)5, (String)"SFGamelogicFunction", (String)"getSkillTreeProperty() SkillType is invalid.");
            return 0.0f;
        }
        return njq2.sjy();
    }

    private static float aaa(css css2, SFSkillFunctionConstants.SpecialCheckTypes specialCheckTypes) {
        switch (cqr.qtu[specialCheckTypes.ordinal()]) {
            case 1: {
                return cqq.aac(css2);
            }
        }
        nhv.aav((int)5, (String)"SFGamelogicFunction", (String)("getSpecialCheckValue() Invalid specialchecktype provided: " + String.valueOf(specialCheckTypes)));
        return 0.0f;
    }

    private static float aac(css css2) {
        return css2.haw();
    }

    public static void aaa(cqt cqt2) {
        if (cqt2 == null) {
            nhv.aav((int)5, (String)"SFGamelogicFunction", (String)"addGamelogicFunctionRule() Rule is null.");
            return;
        }
        if (cqq.bhk(cqt2.que)) {
            nhv.aav((int)5, (String)"SFGamelogicFunction", (String)"addGamelogicFunctionRule() The rule has already been added.");
            nhv.aav((int)5, (String)"SFGamelogicFunction", (String)("addGamelogicFunctionRule() " + String.valueOf(cqt2)));
            return;
        }
        qtt.put(cqt2.que, cqt2);
    }

    public static boolean bhk(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFGamelogicFunction", (String)"containsGamelogicFunctionRule() GamelogicFunctionType is invalid.");
            return false;
        }
        return qtt.containsKey(n);
    }

    private static boolean bhl(int n) {
        cqt cqt2 = (cqt)qtt.get(n);
        if (cqt2 != null) {
            return cqt2.quf;
        }
        return false;
    }
}


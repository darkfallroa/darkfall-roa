// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;

public class aok {
    private static final Map aMe = kvs.cgz();
    private static final Map[] aMf = new Map[3];
    private static final Map aMg = kvs.cgz();

    public static void a(jio jio2) {
        int n2;
        float f2;
        Object object;
        for (int n3 : euj.aIm()) {
            aok.aMf[n3] = kvs.cgz();
        }
        Object object2 = hsj.bvJ();
        fcv fcv2 = ((dux)object2).pi(lft.kYd);
        List list = ((dux)object2).a(fcv2, true, false);
        for (fcv fcv3 : list) {
            int n4 = ((cex)fcv3).getType();
            float f3 = lft.Js(n4);
            if (!(f3 > 0.0f)) continue;
            object = ((dux)object2).getName(n4);
            aMe.put(object, Float.valueOf(f3));
        }
        for (Object object3 : (fcv)euj.aIm()) {
            object = euj.ry((int)object3);
            for (Map.Entry object4 : object.entrySet()) {
                f2 = 0.0f;
                n2 = (Integer)object4.getKey();
                aax aax2 = (aax)object4.getValue();
                hou[] houArray = aax2.Ingredients;
                float f3 = aax2.rm();
                float f4 = aax2.rn();
                float f5 = aax2.eo();
                for (hou hou2 : houArray) {
                    if (((dux)object2).isDescendant(hou2.ResourceType, lft.las)) {
                        f2 += 1.0f * (float)hou2.jW;
                        continue;
                    }
                    float f6 = ((cex)((dux)object2).pi(hou2.ResourceType)).acZ();
                    f2 += f6 * (float)hou2.jW;
                }
                f2 = f2 * f5 + f3 + f4;
                aMf[object3].put(n2, new Float(f2));
            }
        }
        fcv fcv4 = ((dux)object2).pi(lft.lde);
        List list2 = ((dux)object2).a(fcv4, true, false);
        for (fcv fcv5 : list2) {
            int n5 = fcv5.getType();
            String string = ((dux)object2).getName(n5);
            cex cex2 = (cex)((dux)object2).pi(n5);
            f2 = cex2.acZ();
            if (f2 == 0.0f && (n2 = lft.Jp(n5)) != -1) {
                cex cex3 = (cex)((dux)object2).pi(n2);
                f2 = cex3.acZ();
            }
            if (f2 == 0.0f) {
                f2 = lft.Js(n5);
            }
            if (f2 == 0.0f) {
                f2 = 1.0f;
            }
            aMg.put(string, Float.valueOf(f2));
        }
    }

    public static float a(gg[] ggArray, float f2) {
        float f3 = 0.0f;
        for (int i2 = 0; i2 < ggArray.length; ++i2) {
            float f4;
            gg gg2 = ggArray[i2];
            if (gg2 == null) {
                dkh.c(5, "SFStatsItemValue", "getIngredientsValue() SFEnchantmentIngredient [" + i2 + "] IS NULL");
                assert (false);
                return f3;
            }
            int n2 = gg2.ResourceType;
            assert (n2 > 0);
            if (i2 == 0) {
                f4 = ((cex)hsj.bvJ().pi(gg2.ResourceType)).acZ();
                f3 += f4 * 1.0f;
                continue;
            }
            f4 = ((cex)hsj.bvJ().pi(gg2.ResourceType)).acZ();
            f3 += f4 * 5.0f;
        }
        return f3 + f2;
    }

    public static float v(int n2, int n3) {
        if (hsj.bvJ().isDescendant(n2, lft.lau)) {
            Map map2;
            Float f2 = Float.valueOf(1.0f);
            int n4 = euj.rz(n3);
            if (n4 != -1 && (map2 = aMf[n4]) != null && !map2.isEmpty() && (f2 = (Float)map2.get(n2)) != null) {
                return f2.floatValue();
            }
        }
        dkh.c(5, "SFStatsItemValue", "getTotalCraftingBaseCostValue() ResourceType [" + n2 + "] CraftingSkillType [" + n3 + "]");
        assert (false);
        return 1.0f;
    }

    public static float eD(int n2) {
        String string = hsj.bvJ().getName(n2);
        if (string == null) {
            dkh.c(5, "SFStatsItemValue", "getTotalBaseCostValue() ResourceType [" + n2 + "] is invalid");
            return 0.0f;
        }
        if (hsj.bvJ().isDescendant(n2, lft.kYd)) {
            Float f2 = (Float)aMe.get(string);
            if (f2 == null) {
                return 1.0f;
            }
            return f2.floatValue();
        }
        if (hsj.bvJ().isDescendant(n2, lft.lde)) {
            Float f3 = (Float)aMg.get(string);
            if (f3 != null) {
                return f3.floatValue();
            }
            return 1.0f;
        }
        return 1.0f;
    }
}


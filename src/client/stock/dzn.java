// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dzn {
    private static final Map aari = ner.rzk();
    private static final Map[] aarj = new Map[100];
    private static final Map aark = ner.rzk();
    private static final Map aarl = ner.rzk();

    public static void aaa(dzo dzo2) {
        Object object52;
        int n = 0;
        for (int n2 : dhc.ioe()) {
            dzn.aarj[n++] = ner.rzk();
        }
        Object object2 = SFGamelogicInfo.sby();
        ngx ngx2 = ((SFListItemTree)object2).dxj(SFResourceConstants.ucn);
        List list = ((SFListItemTree)object2).aaa(ngx2, true, false);
        for (ngx ngx3 : list) {
            int n3 = ((njb)ngx3).getType();
            float f = SFResourceConstants.bry(n3);
            if (!(f > 0.0f)) continue;
            object52 = ((SFListItemTree)object2).dww(n3);
            aari.put(object52, Float.valueOf(f));
        }
        n = 0;
        for (Object object3 : (ngx)dhc.ioe()) {
            object52 = dhc.bwd((int)object3);
            for (Map.Entry object4 : object52.entrySet()) {
                float njb2 = 0.0f;
                int n2 = (Integer)object4.getKey();
                deh deh2 = (deh)object4.getValue();
                ddz[] ddzArray = deh2.Ingredients;
                float f = deh2.ify();
                float f2 = deh2.ifz();
                float f3 = deh2.byd();
                for (ddz ddz2 : ddzArray) {
                    if (((SFListItemTree)object2).adz(ddz2.ResourceType, SFResourceConstants.ukv)) {
                        njb2 += 1.0f * (float)ddz2.gjm;
                        continue;
                    }
                    float f4 = ((njb)((SFListItemTree)object2).dxj(ddz2.ResourceType)).sjg();
                    njb2 += f4 * (float)ddz2.gjm;
                }
                njb2 = njb2 * f3 + f + f2;
                aarj[n].put(n2, new Float(njb2));
            }
            nhv.aav(5, "SFStatsItemValue", "=============== " + SFSkillConstants.bwo((int)object3) + " | " + n + " | " + aarj[n].size());
            aarl.put((int)object3, n);
            ++n;
        }
        ngx ngx4 = ((SFListItemTree)object2).dxj(SFResourceConstants.utx);
        ngx ngx5 = ((SFListItemTree)object2).dxj(SFResourceConstants.uyy);
        List list2 = ((SFListItemTree)object2).aaa(ngx4, true, false);
        list2.addAll(((SFListItemTree)object2).aaa(ngx5, true, false));
        for (Object object52 : list2) {
            int n3;
            int n6 = ((ngx)object52).getType();
            String string = ((SFListItemTree)object2).dww(n6);
            njb njb2 = (njb)((SFListItemTree)object2).dxj(n6);
            float f = njb2.sjg();
            if (f == 0.0f && (n3 = SFResourceConstants.brv(n6)) != -1) {
                njb2 = (njb)((SFListItemTree)object2).dxj(n3);
                f = njb2.sjg();
            }
            if (f == 0.0f) {
                f = SFResourceConstants.bry(n6);
            }
            if (f == 0.0f) {
                f = 1.0f;
            }
            aark.put(string, Float.valueOf(f));
        }
    }

    public static float aaa(azn[] aznArray, float f) {
        float f2 = 0.0f;
        for (int i = 0; i < aznArray.length; ++i) {
            float f3;
            azn azn2 = aznArray[i];
            if (azn2 == null) {
                nhv.aav(5, "SFStatsItemValue", "getIngredientsValue() SFEnchantmentIngredient [" + i + "] IS NULL");
                assert (false);
                return f2;
            }
            int n = azn2.hgw;
            assert (n > 0);
            if (i == 0) {
                f3 = ((njb)SFGamelogicInfo.sby().dxj(azn2.hgw)).sjg();
                f2 += f3 * 1.0f;
                continue;
            }
            f3 = ((njb)SFGamelogicInfo.sby().dxj(azn2.hgw)).sjg();
            f2 += f3 * 5.0f;
        }
        return f2 + f;
    }

    public static float afn(int n, int n2) {
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uml)) {
            return 1.0f;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uky)) {
            Map map2;
            Float f = Float.valueOf(1.0f);
            int n3 = (Integer)aarl.get(n2);
            if (n3 != -1 && (map2 = aarj[n3]) != null && !map2.isEmpty() && (f = (Float)map2.get(n)) != null) {
                return f.floatValue();
            }
        }
        nhv.aav(5, "SFStatsItemValue", "getTotalCraftingBaseCostValue() ResourceType [" + n + "] CraftingSkillType [" + n2 + "]");
        assert (false);
        return 1.0f;
    }

    public static float cgv(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            nhv.aav(5, "SFStatsItemValue", "getTotalBaseCostValue() ResourceType [" + n + "] is invalid");
            return 0.0f;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucn)) {
            Float f = (Float)aari.get(string);
            if (f == null) {
                return 1.0f;
            }
            return f.floatValue();
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.utx)) {
            Float f = (Float)aark.get(string);
            if (f != null) {
                return f.floatValue();
            }
            return 1.0f;
        }
        return 1.0f;
    }
}


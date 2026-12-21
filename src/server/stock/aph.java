// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;

public class aph {
    private static dux ResourceTree = hsj.bvJ();

    public static ft[] a(grv grv2) {
        if (grv2 == null) {
            dkh.c(5, "SFEquipmentItemConstants", "createChestContent() InventoryInfo is null.");
            return null;
        }
        return aph.a(grv2.hCp, 0.0f);
    }

    public static ft[] bv(List list) {
        if (list == null) {
            dkh.c(5, "SFEquipmentItemConstants", "createMovableObjectHarvestingContent() HarvestingItems is null.");
            return null;
        }
        return aph.a(list, 0.0f);
    }

    public static ft[] a(ftm ftm2) {
        if (ftm2 == null) {
            dkh.c(5, "SFEquipmentItemConstants", "createTreasureMapContent() InventoryInfo is null.");
            return null;
        }
        return aph.a(ftm2.gUh, 0.0f);
    }

    public static bee a(s s2) {
        if (s2 == null) {
            dkh.c(5, "SFEquipmentItemConstants", "createEnchantmentAttribute() AttributeInfo is null.");
            return null;
        }
        kop kop2 = s2.i();
        if (kop2 == null) {
            dkh.c(5, "SFEquipmentItemConstants", "createEnchantmentAttribute() Could not find recipe to create attribute '" + s2.getAttributeName() + "'");
            return null;
        }
        bee bee2 = new bee();
        bee2.setType(s2.AttributeType);
        bee2.cc(s2.Q);
        bee2.j(kop2.IngredientResourceTypes);
        if (kop2 instanceof SFRecipeTransmutation) {
            bee2.hg(0);
        } else {
            bee2.hg(((SFRecipeEnchantment)kop2).EnchantmentType);
        }
        return bee2;
    }

    public static ft[] eJ(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFEquipmentItemConstants", "createMonsterLoot() ResourceType is invalid.");
            return null;
        }
        csg csg2 = (csg)hsj.bwv().get(n2);
        if (csg2 == null) {
            dkh.c(5, "SFEquipmentItemConstants", "createMonsterLoot() No monsterinventoryinfo found for resource '" + hsj.bvJ().getName(n2) + "'");
            return null;
        }
        if (csg2.dYz == null) {
            return null;
        }
        return aph.a(csg2.dYz, 0.0f);
    }

    public static ft[] c(int n2, float f2) {
        if (n2 <= 0) {
            dkh.c(5, "SFEquipmentItemConstants", "createMonsterSkin() ResourceType is invalid.");
            return null;
        }
        csg csg2 = (csg)hsj.bwv().get(n2);
        if (csg2 == null) {
            dkh.c(5, "SFEquipmentItemConstants", "createMonsterSkin() No monsterinventoryinfo found for resource '" + hsj.bvJ().getName(n2) + "'");
            return null;
        }
        return aph.a(csg2.dYA, f2);
    }

    private static ft[] a(List list, float f2) {
        assert (list != null);
        assert (f2 >= 0.0f);
        ArrayList arrayList = kvs.Il(5);
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            Object e2 = list.get(i2);
            if (e2 instanceof imr) {
                imr imr2 = (imr)e2;
                float f3 = imr2.Probability;
                if (f2 > 0.0f) {
                    f3 = f2 * imr2.Probability;
                }
                if (!aph.bw(f3)) continue;
                aph.a(imr2, (List)arrayList);
                continue;
            }
            if (e2 instanceof List) {
                aph.a((List)e2, (List)arrayList);
                continue;
            }
            dkh.c(5, "SFEquipmentItemConstants", "createEquipmentItems() Unhandled object found: " + e2.getClass().getName());
        }
        ft[] ftArray = new ft[arrayList.size()];
        arrayList.toArray(ftArray);
        return ftArray;
    }

    private static void a(List list, List list2) {
        assert (list != null);
        assert (list2 != null);
        float f2 = lbh.ckg().nextFloat();
        float f3 = 0.0f;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            imr imr2 = (imr)list.get(i2);
            if (f3 + imr2.Probability > f2) {
                aph.a(imr2, list2);
                return;
            }
            f3 += imr2.Probability;
        }
    }

    public static void a(imr imr2, List list) {
        int n2;
        int n3;
        assert (imr2 != null);
        assert (list != null);
        ft ft2 = new ft();
        ft2.ResourceType = imr2.ResourceType;
        if (imr2.jW > 0) {
            ft2.jW = imr2.jW;
        } else {
            assert (imr2.eqC > 0);
            assert (imr2.eqB >= 0);
            assert (imr2.eqC > imr2.eqB);
            int n4 = Math.round(lbh.ckg().nextFloat() * (float)(imr2.eqC - imr2.eqB));
            ft2.jW = imr2.eqB + n4;
        }
        ft2.jX = false;
        list.add(ft2);
        dsy[] dsyArray = null;
        if (imr2.jZ != null) {
            dsyArray = new dsy[imr2.jZ.length];
            n3 = imr2.jZ.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                dsyArray[i2] = imr2.jZ[i2].FE();
            }
        }
        bee[] beeArray = null;
        if (imr2.iXz != null) {
            beeArray = new bee[imr2.iXz.length];
            n2 = imr2.iXz.length;
            for (n3 = 0; n3 < n2; ++n3) {
                beeArray[n3] = aph.a(imr2.iXz[n3]);
                if (beeArray[n3] != null) continue;
                dkh.c(5, "SFEquipmentItemConstants", "createEquipmentItem() Could not create enchantment attribute for '" + imr2.getResourceName() + "'");
                dkh.c(5, "SFEquipmentItemConstants", "createEquipmentItem() AttributeName='" + imr2.iXz[n3].getAttributeName() + "'");
            }
        }
        if (dsyArray != null && beeArray != null) {
            dsy[] dsyArray2 = new dsy[dsyArray.length + beeArray.length];
            for (dsy dsyArray2[n2] : dsyArray) {
            }
            n2 = dsyArray.length;
            for (dsy dsyArray2[var7_11 + n2] : beeArray) {
            }
            ft2.jZ = dsyArray2;
        } else if (dsyArray != null) {
            ft2.jZ = dsyArray;
        } else if (beeArray != null) {
            ft2.jZ = beeArray;
        }
        if (imr2.iXA != null) {
            n2 = imr2.iXA.length;
            for (int i3 = 0; i3 < n2; ++i3) {
                aph.a(imr2.iXA[i3], list);
            }
        }
    }

    private static boolean bw(float f2) {
        float f3 = lbh.ckg().nextFloat();
        return f3 <= f2;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dds {
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public static ddr[] aaa(ddk ddk2) {
        if (ddk2 == null) {
            nhv.aav(5, "SFEquipmentItemConstants", "createChestContent() InventoryInfo is null.");
            return null;
        }
        return dds.aaa(ddk2.tvv, 0.0f);
    }

    public static ddr[] acx(List list) {
        if (list == null) {
            nhv.aav(5, "SFEquipmentItemConstants", "createMovableObjectHarvestingContent() HarvestingItems is null.");
            return null;
        }
        return dds.aaa(list, 0.0f);
    }

    public static ddr[] aaa(dev dev2) {
        if (dev2 == null) {
            nhv.aav(5, "SFEquipmentItemConstants", "createTreasureMapContent() InventoryInfo is null.");
            return null;
        }
        return dds.aaa(dev2.vjy, 0.0f);
    }

    public static aft aaa(ddq ddq2) {
        if (ddq2 == null) {
            nhv.aav(5, "SFEquipmentItemConstants", "createEnchantmentAttribute() AttributeInfo is null.");
            return null;
        }
        dej dej2 = ddq2.ifn();
        if (dej2 == null) {
            nhv.aav(5, "SFEquipmentItemConstants", "createEnchantmentAttribute() Could not find recipe to create attribute '" + ddq2.getAttributeName() + "'");
            return null;
        }
        aft aft2 = new aft();
        aft2.setType(ddq2.AttributeType);
        aft2.aai(ddq2.cxh);
        aft2.aaa(dej2.IngredientResourceTypes);
        if (dej2 instanceof SFRecipeTransmutation) {
            aft2.aeo(0);
        } else {
            aft2.aeo(((SFRecipeEnchantment)dej2).EnchantmentType);
        }
        return aft2;
    }

    public static ddr[] bpz(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFEquipmentItemConstants", "createMonsterLoot() ResourceType is invalid.");
            return null;
        }
        deb deb2 = (deb)SFGamelogicInfo.sdk().get(n);
        if (deb2 == null) {
            nhv.aav(5, "SFEquipmentItemConstants", "createMonsterLoot() No monsterinventoryinfo found for resource '" + SFGamelogicInfo.sby().dww(n) + "'");
            return null;
        }
        if (deb2.uat == null) {
            return null;
        }
        return dds.aaa(deb2.uat, 0.0f);
    }

    public static ddr[] bqa(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFEquipmentItemConstants", "createMonsterLoot() ResourceType is invalid.");
            return null;
        }
        deb deb2 = (deb)SFGamelogicInfo.sdk().get(n);
        if (deb2 == null) {
            nhv.aav(5, "SFEquipmentItemConstants", "createMonsterLoot() No monsterinventoryinfo found for resource '" + SFGamelogicInfo.sby().dww(n) + "'");
            return null;
        }
        if (deb2.uaw == null) {
            return null;
        }
        return dds.aaa(deb2.uaw, 0.0f);
    }

    public static ddr[] bqb(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFEquipmentItemConstants", "createMonsterLoot() ResourceType is invalid.");
            return null;
        }
        deb deb2 = (deb)SFGamelogicInfo.sdk().get(n);
        if (deb2 == null) {
            nhv.aav(5, "SFEquipmentItemConstants", "createMonsterLoot() No monsterinventoryinfo found for resource '" + SFGamelogicInfo.sby().dww(n) + "'");
            return null;
        }
        if (deb2.uax == null) {
            return null;
        }
        return dds.aaa(deb2.uax, 0.0f);
    }

    public static ddr[] aaz(int n, float f) {
        if (n <= 0) {
            nhv.aav(5, "SFEquipmentItemConstants", "createMonsterSkin() ResourceType is invalid.");
            return null;
        }
        deb deb2 = (deb)SFGamelogicInfo.sdk().get(n);
        if (deb2 == null) {
            nhv.aav(5, "SFEquipmentItemConstants", "createMonsterSkin() No monsterinventoryinfo found for resource '" + SFGamelogicInfo.sby().dww(n) + "'");
            return null;
        }
        return dds.aaa(deb2.uau, f);
    }

    public static ddr[] bqc(int n) {
        ArrayList arrayList = ner.dwb(5);
        ddr ddr2 = new ddr();
        ddr2.ResourceType = SFResourceConstants.uqo;
        ddr2.gjm = n;
        ddr2.twr = false;
        arrayList.add(ddr2);
        ddr[] ddrArray = new ddr[arrayList.size()];
        arrayList.toArray(ddrArray);
        return ddrArray;
    }

    public static ddr[] bqd(int n) {
        ArrayList arrayList = ner.dwb(5);
        ddr ddr2 = new ddr();
        ddr2.ResourceType = SFResourceConstants.uqn;
        ddr2.gjm = n;
        ddr2.twr = false;
        arrayList.add(ddr2);
        ddr[] ddrArray = new ddr[arrayList.size()];
        arrayList.toArray(ddrArray);
        return ddrArray;
    }

    public static ddr[] bqe(int n) {
        ArrayList arrayList = ner.dwb(5);
        ddr ddr2 = new ddr();
        ddr2.ResourceType = SFResourceConstants.uqp;
        ddr2.gjm = n;
        ddr2.twr = false;
        arrayList.add(ddr2);
        ddr[] ddrArray = new ddr[arrayList.size()];
        arrayList.toArray(ddrArray);
        return ddrArray;
    }

    public static ddr[] aas(int n, SFGUID sFGUID) {
        if (!ResourceTree.adz(n, SFResourceConstants.vfy)) {
            nhv.acz("SFEquipmentItemConstants", "createObelisk: Not an obelisk!");
            return new ddr[0];
        }
        ArrayList arrayList = ner.dwb(5);
        ddr ddr2 = new ddr();
        ddr2.ResourceType = n;
        ddr2.gjm = 1;
        ddr2.twr = false;
        afm[] afmArray = new afm[1];
        afw afw2 = new afw();
        afw2.setType(4065);
        afw2.aae(sFGUID);
        afmArray[0] = afw2;
        ddr2.caq = afmArray;
        arrayList.add(ddr2);
        ddr[] ddrArray = new ddr[arrayList.size()];
        arrayList.toArray(ddrArray);
        return ddrArray;
    }

    public static ddr[] aab(dea[] deaArray) {
        ArrayList<ddr> arrayList = new ArrayList<ddr>();
        for (dea dea2 : deaArray) {
            int n;
            int n2;
            ddr ddr2 = new ddr();
            ddr2.ResourceType = dea2.ResourceType;
            if (dea2.gjm > 0) {
                ddr2.gjm = dea2.gjm;
            } else {
                assert (dea2.ngp > 0);
                assert (dea2.ngo >= 0);
                assert (dea2.ngp > dea2.ngo);
                int n3 = Math.round(niu.six().siy() * (float)(dea2.ngp - dea2.ngo));
                ddr2.gjm = dea2.ngo + n3;
            }
            ddr2.tvw = dea2.tvw;
            ddr2.twr = false;
            arrayList.add(ddr2);
            afm[] afmArray = null;
            if (dea2.caq != null) {
                afmArray = new afm[dea2.caq.length];
                n2 = dea2.caq.length;
                for (int i = 0; i < n2; ++i) {
                    afmArray[i] = dea2.caq[i].anj();
                }
            }
            aft[] aftArray = null;
            if (dea2.uap != null) {
                aftArray = new aft[dea2.uap.length];
                n = dea2.uap.length;
                for (n2 = 0; n2 < n; ++n2) {
                    aftArray[n2] = dds.aaa(dea2.uap[n2]);
                    if (aftArray[n2] != null) continue;
                    nhv.aav(5, "SFEquipmentItemConstants", "createDroppedItem() Could not create enchantment attribute for '" + dea2.getResourceName() + "'");
                    nhv.aav(5, "SFEquipmentItemConstants", "createDroppedItem() AttributeName='" + dea2.uap[n2].getAttributeName() + "'");
                }
            }
            if (afmArray != null && aftArray != null) {
                afm[] afmArray2 = new afm[afmArray.length + aftArray.length];
                for (afm afmArray2[n] : afmArray) {
                }
                n = afmArray.length;
                for (afm afmArray2[var11_14 + n] : aftArray) {
                }
                ddr2.caq = afmArray2;
            } else if (afmArray != null) {
                ddr2.caq = afmArray;
            } else if (aftArray != null) {
                ddr2.caq = aftArray;
            }
            if (dea2.uaq == null) continue;
            ddr2.twt = dds.aab(dea2.uaq);
        }
        return arrayList.toArray(new ddr[0]);
    }

    public static ddr[] acy(List list) {
        return dds.aaa(list, 0.0f);
    }

    public static ddr[] acz(List list) {
        return dds.aaa(list, 0.0f);
    }

    private static ddr[] aaa(List list, float f) {
        assert (list != null);
        assert (f >= 0.0f);
        ArrayList arrayList = ner.dwb(5);
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            Object e = list.get(i);
            if (e instanceof dea) {
                dea dea2 = (dea)e;
                float f2 = dea2.Probability;
                if (f > 0.0f) {
                    f2 = f * dea2.Probability;
                }
                if (!dds.agu(f2)) continue;
                dds.aaa(dea2, arrayList);
                continue;
            }
            if (e instanceof List) {
                dds.aab((List)e, arrayList);
                continue;
            }
            nhv.aav(5, "SFEquipmentItemConstants", "createEquipmentItems() Unhandled object found: " + e.getClass().getName());
        }
        ddr[] ddrArray = new ddr[arrayList.size()];
        arrayList.toArray(ddrArray);
        return ddrArray;
    }

    private static void aab(List list, List list2) {
        assert (list != null);
        assert (list2 != null);
        float f = niu.six().siy();
        float f2 = 0.0f;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            dea dea2 = (dea)list.get(i);
            if (f2 + dea2.Probability > f) {
                dds.aaa(dea2, list2);
                return;
            }
            f2 += dea2.Probability;
        }
    }

    public static void aaa(dea dea2, List list) {
        int n;
        int n2;
        assert (dea2 != null);
        assert (list != null);
        ddr ddr2 = new ddr();
        ddr2.ResourceType = dea2.ResourceType;
        if (dea2.gjm > 0) {
            ddr2.gjm = dea2.gjm;
        } else {
            assert (dea2.ngp > 0);
            assert (dea2.ngo >= 0);
            assert (dea2.ngp > dea2.ngo);
            int n3 = Math.round(niu.six().siy() * (float)(dea2.ngp - dea2.ngo));
            ddr2.gjm = dea2.ngo + n3;
        }
        ddr2.tvw = dea2.tvw;
        ddr2.twr = false;
        list.add(ddr2);
        afm[] afmArray = null;
        if (dea2.caq != null) {
            afmArray = new afm[dea2.caq.length];
            n2 = dea2.caq.length;
            for (int i = 0; i < n2; ++i) {
                afmArray[i] = dea2.caq[i].anj();
            }
        }
        aft[] aftArray = null;
        if (dea2.uap != null) {
            aftArray = new aft[dea2.uap.length];
            n = dea2.uap.length;
            for (n2 = 0; n2 < n; ++n2) {
                aftArray[n2] = dds.aaa(dea2.uap[n2]);
                if (aftArray[n2] != null) continue;
                nhv.aav(5, "SFEquipmentItemConstants", "createEquipmentItem() Could not create enchantment attribute for '" + dea2.getResourceName() + "'");
                nhv.aav(5, "SFEquipmentItemConstants", "createEquipmentItem() AttributeName='" + dea2.uap[n2].getAttributeName() + "'");
            }
        }
        if (afmArray != null && aftArray != null) {
            afm[] afmArray2 = new afm[afmArray.length + aftArray.length];
            for (afm afmArray2[n] : afmArray) {
            }
            n = afmArray.length;
            for (afm afmArray2[var7_11 + n] : aftArray) {
            }
            ddr2.caq = afmArray2;
        } else if (afmArray != null) {
            ddr2.caq = afmArray;
        } else if (aftArray != null) {
            ddr2.caq = aftArray;
        }
        if (dea2.uaq != null) {
            n = dea2.uaq.length;
            for (int i = 0; i < n; ++i) {
                dds.aaa(dea2.uaq[i], list);
            }
        }
    }

    private static boolean agu(float f) {
        float f2 = niu.six().siy();
        return f2 <= f;
    }
}


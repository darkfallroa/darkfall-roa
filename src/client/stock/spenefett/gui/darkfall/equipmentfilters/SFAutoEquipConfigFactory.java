// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.equipmentfilters;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gui.darkfall.equipmentfilters.SFAutoEquipConfigFactory$Presets;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory;

public class SFAutoEquipConfigFactory {
    public static List atjo = Arrays.asList(SFInventoryConstants$WeaponTypes.GREATSWORD, SFInventoryConstants$WeaponTypes.GREATCLUB, SFInventoryConstants$WeaponTypes.GREATAXE, SFInventoryConstants$WeaponTypes.POLEARM, SFInventoryConstants$WeaponTypes.KNIVES);
    public static List atjp = Arrays.asList(SFInventoryConstants$WeaponTypes.GREATSWORD, SFInventoryConstants$WeaponTypes.GREATCLUB, SFInventoryConstants$WeaponTypes.GREATAXE, SFInventoryConstants$WeaponTypes.POLEARM);
    public static List atjq = Arrays.asList(SFInventoryConstants$WeaponTypes.SITHRA, SFInventoryConstants$WeaponTypes.SWORD, SFInventoryConstants$WeaponTypes.CLUB, SFInventoryConstants$WeaponTypes.AXE);
    public static List atjr = Arrays.asList(SFInventoryConstants$WeaponTypes.GREATSWORD, SFInventoryConstants$WeaponTypes.GREATCLUB, SFInventoryConstants$WeaponTypes.GREATAXE, SFInventoryConstants$WeaponTypes.POLEARM, SFInventoryConstants$WeaponTypes.KNIVES, SFInventoryConstants$WeaponTypes.SITHRA, SFInventoryConstants$WeaponTypes.SWORD, SFInventoryConstants$WeaponTypes.CLUB, SFInventoryConstants$WeaponTypes.AXE, SFInventoryConstants$WeaponTypes.BOW, SFInventoryConstants$WeaponTypes.MAGIC_STAFF);

    public static jcr aaa(SFAutoEquipConfigFactory$Presets sFAutoEquipConfigFactory$Presets) {
        ArrayList<jcu> arrayList = new ArrayList<jcu>();
        jcr jcr2 = new jcr();
        ArrayList<SFInventoryConstants$WeaponTypes> arrayList2 = new ArrayList<SFInventoryConstants$WeaponTypes>();
        switch (sFAutoEquipConfigFactory$Presets.ordinal()) {
            case 1: {
                arrayList2.addAll(atjp);
                arrayList.add(SFItemListSortAndFilterFactory.adw(arrayList2));
                arrayList.add(SFItemListSortAndFilterFactory.bdl(true));
                arrayList.add(SFItemListSortAndFilterFactory.ady(arrayList2));
                arrayList.add(SFItemListSortAndFilterFactory.ntk());
                break;
            }
            case 2: {
                SFAutoEquipConfigFactory.aaa(arrayList, arrayList2, atjp, SFInventoryConstants$WeaponTypes.GREATSWORD);
                break;
            }
            case 3: {
                SFAutoEquipConfigFactory.aaa(arrayList, arrayList2, atjp, SFInventoryConstants$WeaponTypes.GREATCLUB);
                break;
            }
            case 4: {
                SFAutoEquipConfigFactory.aaa(arrayList, arrayList2, atjq, SFInventoryConstants$WeaponTypes.SWORD);
                break;
            }
            case 5: {
                SFAutoEquipConfigFactory.aaa(arrayList, arrayList2, atjq, SFInventoryConstants$WeaponTypes.AXE);
                break;
            }
            case 6: {
                arrayList2.add(SFInventoryConstants$WeaponTypes.KNIVES);
                arrayList.add(SFItemListSortAndFilterFactory.ady(arrayList2));
                arrayList.add(SFItemListSortAndFilterFactory.ntk());
                break;
            }
            case 7: {
                arrayList2.add(SFInventoryConstants$WeaponTypes.MAGIC_STAFF);
                arrayList.add(SFItemListSortAndFilterFactory.ady(arrayList2));
                arrayList.add(SFItemListSortAndFilterFactory.bdl(false));
                arrayList.add(SFItemListSortAndFilterFactory.ntk());
                break;
            }
            case 8: {
                arrayList2.add(SFInventoryConstants$WeaponTypes.MAGIC_STAFF);
                arrayList.add(SFItemListSortAndFilterFactory.ady(arrayList2));
                arrayList.add(SFItemListSortAndFilterFactory.ntk());
                arrayList.add(SFItemListSortAndFilterFactory.bdl(false));
                break;
            }
            default: {
                return jcr2;
            }
        }
        jcr2.setEnabled(true);
        jcr2.adt(arrayList);
        return jcr2;
    }

    private static void aaa(List list, List list2, List list3, SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        list2.addAll(list3);
        if (sFInventoryConstants$WeaponTypes != null) {
            list2.remove(sFInventoryConstants$WeaponTypes);
            list2.add(0, sFInventoryConstants$WeaponTypes);
        }
        list.add(SFItemListSortAndFilterFactory.ady(list2));
        list.add(SFItemListSortAndFilterFactory.ntk());
    }

    public static jcr aad(jrc jrc2) {
        ArrayList<jcu> arrayList = new ArrayList<jcu>();
        jcr jcr2 = new jcr();
        if (jrc2.nym() != null && jrc2.nym().mhw()) {
            hsc hsc2 = (hsc)jrc2.nym();
            int n = hsc2.mkj().getResourceType();
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(n);
            ArrayList<SFInventoryConstants$WeaponTypes> arrayList2 = new ArrayList<SFInventoryConstants$WeaponTypes>();
            if (SFInventoryConstants$WeaponTypes.isTwoHandedWeapon(sFInventoryConstants$WeaponTypes)) {
                arrayList2.addAll(atjo);
            } else if (jrc2.oqb() || SFInventoryConstants$WeaponTypes.isOneHandedWeapon(sFInventoryConstants$WeaponTypes) || SFInventoryConstants.bby(n)) {
                arrayList2.addAll(atjq);
            } else if (sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.MAGIC_STAFF || sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.BOW) {
                arrayList2.add(sFInventoryConstants$WeaponTypes);
            }
            if (arrayList2.size() > 0) {
                if (atjr.contains(sFInventoryConstants$WeaponTypes)) {
                    arrayList2.remove(sFInventoryConstants$WeaponTypes);
                    arrayList2.add(0, sFInventoryConstants$WeaponTypes);
                }
                arrayList.add(SFItemListSortAndFilterFactory.ady(arrayList2));
                if (sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.MAGIC_STAFF || sFInventoryConstants$WeaponTypes == SFInventoryConstants$WeaponTypes.BOW) {
                    arrayList.add(SFItemListSortAndFilterFactory.bdl(false));
                }
                arrayList.add(SFItemListSortAndFilterFactory.ntk());
            }
        }
        jcr2.adt(arrayList);
        jcr2.setEnabled(true);
        return jcr2;
    }
}


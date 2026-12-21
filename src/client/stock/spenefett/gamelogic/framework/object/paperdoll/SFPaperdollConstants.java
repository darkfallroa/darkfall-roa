// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$ShaderParams;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.instrument.SFInstrumentType;

public class SFPaperdollConstants {
    public static final int qoh = 1;
    public static final int qoi = 8;
    public static final String qoj = "ShaderDefault.xml";
    public static final String qok = "dds\\texture_of_doom_01.dds";
    public static final SFPaperdollConstants$LayerTypes[] qol = new SFPaperdollConstants$LayerTypes[]{SFPaperdollConstants$LayerTypes.LAYER_BEARD, SFPaperdollConstants$LayerTypes.LAYER_EAR, SFPaperdollConstants$LayerTypes.LAYER_FACIAL_VARIATION, SFPaperdollConstants$LayerTypes.LAYER_FOREHEAD, SFPaperdollConstants$LayerTypes.LAYER_HAIR, SFPaperdollConstants$LayerTypes.LAYER_MUSTACHE, SFPaperdollConstants$LayerTypes.LAYER_NOSE, SFPaperdollConstants$LayerTypes.LAYER_SKIN, SFPaperdollConstants$LayerTypes.LAYER_TUSK};
    private static final String qom = "shaderanimarmor";
    private static final String qon = "shaderanim";
    private static final String qoo = "shaderanimhair";
    private static final String qop = "shaderhair";
    public static final int qoq = 0;
    public static final int qor = 1;
    public static final int qos = 2;
    public static final int qot = 3;
    public static final int qou = 4;
    public static final int qov = 4;
    public static final int qow = 8;
    public static final int qox = 8;
    public static final int qoy = 1;
    public static final int qoz = 4;
    private static final String[] qpa = new String[]{"Subset Head", "Subset Torso", "Subset Arms", "Subset Legs", "Subset Template Head", "Subset Template Torso", "Subset Template Arms", "Subset Template Legs", "Subset Determination Head", "Subset Determination Torso", "Subset Determination Arms", "Subset Determination Legs"};
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private static SFPaperdollConstants qpb = new SFPaperdollConstants();

    public static int[] anz(String string) {
        if (string == null) {
            nhv.aav(5, "SFPaperdollConstants", "getShaderAttributeTypes() ShaderName is null.");
            return null;
        }
        if (string.toLowerCase().contains(qom)) {
            return new int[]{1232, 1234};
        }
        if (string.toLowerCase().contains(qon)) {
            return new int[]{352, 354};
        }
        return null;
    }

    public static SFPaperdollConstants$ShaderParams[] aak(int n, String string) {
        if (ResourceTree.aak(n, SFResourceConstants.ujb, false)) {
            if (string.toLowerCase().contains(qom)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.DURABILITY};
            }
            return null;
        }
        if (ResourceTree.aak(n, SFResourceConstants.ujt, false)) {
            if (SFPaperdollConstants.aob(string)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        if (ResourceTree.aak(n, SFResourceConstants.uke, false)) {
            if (SFPaperdollConstants.aob(string)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        if (ResourceTree.aak(n, SFResourceConstants.ukn, false)) {
            if (string.toLowerCase().contains(qon)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.PAIN_SKIN, SFPaperdollConstants$ShaderParams.SKIN_COLOR};
            }
            return null;
        }
        if (ResourceTree.aak(n, SFResourceConstants.ukx, false)) {
            if (SFPaperdollConstants.aob(string)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        if (ResourceTree.aak(n, SFResourceConstants.ulf, false)) {
            if (SFPaperdollConstants.aob(string)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        if (ResourceTree.aak(n, SFResourceConstants.ucs, false)) {
            if (string.toLowerCase().contains(qoo)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            if (string.toLowerCase().contains(qon)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.PAIN_SKIN, SFPaperdollConstants$ShaderParams.SKIN_COLOR};
            }
            return null;
        }
        if (ResourceTree.aak(n, SFResourceConstants.ulu, false)) {
            if (SFPaperdollConstants.aob(string)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        if (SFResourceConstants.ufd > 0 && ResourceTree.aak(n, SFResourceConstants.ufd, false)) {
            if (SFPaperdollConstants.aob(string)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        return null;
    }

    public static String[] aoa(String string) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (!ResourceTree.aak(n, SFResourceConstants.ufd, false)) {
            nhv.aav(5, "SFPaperdollConstants", "getNPCNamesForResourceType() ResourceType is invalid.");
            return null;
        }
        Map map2 = SFGamelogicInfo.dxa(n);
        if (map2 == null) {
            nhv.aav(5, "SFPaperdollConstants", "getNPCNamesForResourceType() PaperdollItemMap is null.");
            return null;
        }
        if (map2.isEmpty()) {
            return new String[0];
        }
        ArrayList arrayList = ner.rzj();
        for (cpr cpr2 : map2.keySet()) {
            if (!cpr2.getResourceName().equalsIgnoreCase(string)) continue;
            arrayList.add(cpr2.dyz());
        }
        String[] stringArray = new String[arrayList.size()];
        Collections.sort(arrayList);
        arrayList.toArray(stringArray);
        return stringArray;
    }

    public static boolean aob(String string) {
        if (string.toLowerCase().contains(qoo)) {
            return true;
        }
        return string.toLowerCase().contains(qop);
    }

    public static int aoc(String string) {
        if (string == null) {
            nhv.aav(5, "SFInventoryConstants", "getSubsetID() SubsetName is null.");
            return -1;
        }
        for (int i = 0; i < 4; ++i) {
            if (!qpa[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFInventoryConstants", "getSubsetID() SubsetName '" + string + "' is invalid.");
        return -1;
    }

    public static String bhb(int n) {
        if (n < 0 || n >= qpa.length) {
            nhv.aav(5, "SFInventoryConstants", "getSubsetName() SubsetID is invalid.");
            return null;
        }
        return qpa[n];
    }

    public static String[] grx() {
        String[] stringArray = new String[4];
        int n = stringArray.length;
        for (int i = 0; i < n; ++i) {
            stringArray[i] = qpa[i];
        }
        return stringArray;
    }

    public static String[] aaa(boolean bl, int n, boolean bl2) {
        if (n <= 0) {
            return null;
        }
        if (ResourceTree.adz(n, SFResourceConstants.ugx)) {
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(n);
            switch (sFInventoryConstants$WeaponTypes) {
                case AXE: 
                case CLUB: 
                case SITHRA: 
                case SWORD: {
                    if (bl2) {
                        return new String[]{"AttachPoint_Pelvis Left"};
                    }
                    return new String[]{"AttachPoint_Weapon"};
                }
                case BOW: {
                    if (bl2) {
                        return new String[]{"AttachPoint_Ribcage Back Bow"};
                    }
                    if (bl) {
                        return new String[]{"AttachPoint_Weapon Bow"};
                    }
                    return new String[]{"AttachPoint_Weapon"};
                }
                case GREATAXE: 
                case GREATCLUB: 
                case GREATSWORD: 
                case SIEGE_WEAPON: {
                    if (bl2) {
                        return new String[]{"AttachPoint_Pelvis Left"};
                    }
                    if (bl) {
                        return new String[]{"AttachPoint_Weapon TwoHanded"};
                    }
                    return new String[]{"AttachPoint_Weapon"};
                }
                case KNIVES: {
                    if (bl2) {
                        return new String[]{"AttachPoint_Pelvis Left", "AttachPoint_Pelvis Right"};
                    }
                    return new String[]{"AttachPoint_Weapon", "AttachPoint_Weapon Left"};
                }
                case MAGIC_STAFF: {
                    if (bl2) {
                        return new String[]{"AttachPoint_Ribcage Back Staff"};
                    }
                    if (bl) {
                        return new String[]{"AttachPoint_Weapon Staff"};
                    }
                    return new String[]{"AttachPoint_Weapon"};
                }
                case NATURAL_BOW: 
                case NATURAL_MAGIC_STAFF: 
                case NATURAL_MELEE: {
                    return null;
                }
                case POLEARM: {
                    if (bl2) {
                        return new String[]{"AttachPoint_Ribcage Back"};
                    }
                    if (bl) {
                        return new String[]{"AttachPoint_Weapon Halberd"};
                    }
                    return new String[]{"AttachPoint_Weapon"};
                }
                case THROWABLE_WEAPON: {
                    if (bl2) {
                        return new String[]{"AttachPoint_Pelvis Left"};
                    }
                    if (bl) {
                        return new String[]{"AttachPoint_Weapon Grenade"};
                    }
                    return new String[]{"AttachPoint_Weapon"};
                }
            }
            nhv.aav(5, "SFPaperdollConstants", "getAttachPointNames() Invalid weapontype provided: " + String.valueOf(sFInventoryConstants$WeaponTypes) + " for resource=" + n);
            return null;
        }
        if (ResourceTree.adz(n, SFResourceConstants.ulo)) {
            if (bl2) {
                return new String[]{"AttachPoint_Shield"};
            }
            return null;
        }
        if (ResourceTree.adz(n, SFResourceConstants.urk)) {
            if (bl2) {
                return new String[]{"AttachPoint_Pelvis Left"};
            }
            if (snh.fsp(n) != null) {
                return new String[]{SFPaperdollConstants.aaa(snh.fsp(n))};
            }
            if (n == SFResourceConstants.urm || n == SFResourceConstants.uqy) {
                return new String[]{"AttachPoint Shovel"};
            }
            return new String[]{"AttachPoint_Weapon"};
        }
        nhv.aav(5, "SFPaperdollConstants", "getAttachPointNames() Invalid resourcetype provided: '" + ResourceTree.dww(n) + "'");
        return null;
    }

    public static String aaa(SFInstrumentType sFInstrumentType) {
        if (sFInstrumentType == SFInstrumentType.FLUTE) {
            return "AttachPoint_Instrument Flute";
        }
        if (sFInstrumentType == SFInstrumentType.HARP) {
            return "AttachPoint_Instrument Harp";
        }
        if (sFInstrumentType == SFInstrumentType.DRUM) {
            return "AttachPoint_Instrument Drum";
        }
        return "AttachPoint_Instrument Lute";
    }

    public static String[] aaa(String[] stringArray, Map map2) {
        if (stringArray == null || map2 == null) {
            return stringArray;
        }
        String[] stringArray2 = stringArray;
        for (int i = 0; i < stringArray.length; ++i) {
            if (!afl.cci(stringArray[i]) || map2.containsKey(stringArray[i])) continue;
            if (stringArray2 == stringArray) {
                stringArray2 = (String[])stringArray.clone();
            }
            stringArray2[i] = "AttachPoint_Weapon Left";
        }
        return stringArray2;
    }

    public static boolean aam(int n, boolean bl) {
        return SFPaperdollConstants.aaa(false, n, bl) != null;
    }

    private SFPaperdollConstants() {
    }
}


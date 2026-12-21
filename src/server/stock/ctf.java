// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$ShaderParams;

public class ctf {
    public static final int dZk = 1;
    public static final int dZl = 8;
    public static final String dZm = "ShaderDefault.xml";
    public static final String dZn = "dds\\texture_of_doom_01.dds";
    public static final SFPaperdollConstants$LayerTypes[] dZo = new SFPaperdollConstants$LayerTypes[]{SFPaperdollConstants$LayerTypes.LAYER_BEARD, SFPaperdollConstants$LayerTypes.LAYER_EAR, SFPaperdollConstants$LayerTypes.LAYER_FACIAL_VARIATION, SFPaperdollConstants$LayerTypes.LAYER_FOREHEAD, SFPaperdollConstants$LayerTypes.LAYER_HAIR, SFPaperdollConstants$LayerTypes.LAYER_MUSTACHE, SFPaperdollConstants$LayerTypes.LAYER_NOSE, SFPaperdollConstants$LayerTypes.LAYER_SKIN, SFPaperdollConstants$LayerTypes.LAYER_TUSK};
    private static final String dZp = "ShaderAnim.xml";
    private static final String dZq = "ShaderAnimArmor.xml";
    private static final String dZr = "ShaderAnimFace.xml";
    private static final String dZs = "ShaderAnimHair.xml";
    private static final String dZt = "ShaderAnimOrkFace.xml";
    private static final String dZu = "ShaderHair.xml";
    private static final String dZv = "ShaderHairCKey.xml";
    private static final String dZw = "ShaderHair_Volume.xml";
    private static final String dZx = "ShaderHair_VolumeCKey.xml";
    public static final int dZy = 0;
    public static final int dZz = 1;
    public static final int dZA = 2;
    public static final int dZB = 3;
    public static final int dZC = 4;
    public static final int dZD = 4;
    public static final int dZE = 8;
    public static final int dZF = 8;
    public static final int dZG = 1;
    public static final int dZH = 4;
    private static final String[] dZI = new String[]{"Subset Head", "Subset Torso", "Subset Arms", "Subset Legs", "Subset Template Head", "Subset Template Torso", "Subset Template Arms", "Subset Template Legs", "Subset Determination Head", "Subset Determination Torso", "Subset Determination Arms", "Subset Determination Legs"};
    private static dux ResourceTree = hsj.bvJ();
    private static ctf dZJ = new ctf();

    public static int[] fH(String string) {
        if (string == null) {
            dkh.c(5, "SFPaperdollConstants", "getShaderAttributeTypes() ShaderName is null.");
            return null;
        }
        if (string.equalsIgnoreCase(dZp)) {
            return new int[]{352, 354};
        }
        if (string.equalsIgnoreCase(dZq)) {
            return new int[]{1232, 1234};
        }
        if (string.equalsIgnoreCase(dZr)) {
            return new int[]{352, 354};
        }
        return null;
    }

    public static SFPaperdollConstants$ShaderParams[] p(int n2, String string) {
        if (ResourceTree.b(n2, lft.kZU, false)) {
            if (string.equalsIgnoreCase(dZq)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.DURABILITY};
            }
            return null;
        }
        if (ResourceTree.b(n2, lft.lab, false)) {
            if (ctf.fJ(string)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        if (ResourceTree.b(n2, lft.lal, false)) {
            if (ctf.fJ(string)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        if (ResourceTree.b(n2, lft.lao, false)) {
            if (string.equalsIgnoreCase(dZp) || string.equalsIgnoreCase(dZr) || string.equalsIgnoreCase(dZt)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.PAIN_SKIN, SFPaperdollConstants$ShaderParams.SKIN_COLOR};
            }
            return null;
        }
        if (ResourceTree.b(n2, lft.lat, false)) {
            if (ctf.fJ(string)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        if (ResourceTree.b(n2, lft.lax, false)) {
            if (ctf.fJ(string)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        if (ResourceTree.b(n2, lft.kYg, false)) {
            if (string.equalsIgnoreCase(dZp) || string.equalsIgnoreCase(dZr) || string.equalsIgnoreCase(dZt)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.PAIN_SKIN, SFPaperdollConstants$ShaderParams.SKIN_COLOR};
            }
            if (string.equalsIgnoreCase(dZs)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        if (ResourceTree.b(n2, lft.laM, false)) {
            if (ctf.fJ(string)) {
                return new SFPaperdollConstants$ShaderParams[]{SFPaperdollConstants$ShaderParams.HAIR_COLOR};
            }
            return null;
        }
        return null;
    }

    public static String[] fI(String string) {
        int n2 = hsj.bvJ().getType(string);
        if (!ResourceTree.b(n2, lft.kYX, false)) {
            dkh.c(5, "SFPaperdollConstants", "getNPCNamesForResourceType() ResourceType is invalid.");
            return null;
        }
        Map map2 = hsj.AL(n2);
        if (map2 == null) {
            dkh.c(5, "SFPaperdollConstants", "getNPCNamesForResourceType() PaperdollItemMap is null.");
            return null;
        }
        if (map2.isEmpty()) {
            return new String[0];
        }
        ArrayList arrayList = kvs.cgy();
        for (rv rv2 : map2.keySet()) {
            if (!rv2.getResourceName().equalsIgnoreCase(string)) continue;
            arrayList.add(rv2.mN());
        }
        String[] stringArray = new String[arrayList.size()];
        Collections.sort(arrayList);
        arrayList.toArray(stringArray);
        return stringArray;
    }

    public static boolean fJ(String string) {
        if (string.equalsIgnoreCase(dZs)) {
            return true;
        }
        if (string.equalsIgnoreCase(dZu)) {
            return true;
        }
        if (string.equalsIgnoreCase(dZv)) {
            return true;
        }
        if (string.equalsIgnoreCase(dZw)) {
            return true;
        }
        return string.equalsIgnoreCase(dZx);
    }

    public static int fK(String string) {
        if (string == null) {
            dkh.c(5, "SFInventoryConstants", "getSubsetID() SubsetName is null.");
            return -1;
        }
        for (int i2 = 0; i2 < 4; ++i2) {
            if (!dZI[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFInventoryConstants", "getSubsetID() SubsetName '" + string + "' is invalid.");
        return -1;
    }

    public static String mn(int n2) {
        if (n2 < 0 || n2 >= dZI.length) {
            dkh.c(5, "SFInventoryConstants", "getSubsetName() SubsetID is invalid.");
            return null;
        }
        return dZI[n2];
    }

    public static String[] ajz() {
        String[] stringArray = new String[4];
        int n2 = stringArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = dZI[i2];
        }
        return stringArray;
    }

    public static String[] a(boolean bl2, int n2, boolean bl3) {
        if (n2 <= 0) {
            return null;
        }
        if (ResourceTree.isDescendant(n2, lft.kZw)) {
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(n2);
            switch (sFInventoryConstants$WeaponTypes) {
                case AXE: 
                case CLUB: 
                case SITHRA: 
                case SWORD: {
                    if (bl3) {
                        return new String[]{"AttachPoint_Pelvis Left"};
                    }
                    return new String[]{"AttachPoint_Weapon"};
                }
                case BOW: {
                    if (bl3) {
                        return new String[]{"AttachPoint_Ribcage Back Bow"};
                    }
                    if (bl2) {
                        return new String[]{"AttachPoint_Weapon Bow"};
                    }
                    return new String[]{"AttachPoint_Weapon"};
                }
                case GREATAXE: 
                case GREATCLUB: 
                case GREATSWORD: 
                case SIEGE_WEAPON: {
                    if (bl3) {
                        return new String[]{"AttachPoint_Pelvis Left"};
                    }
                    if (bl2) {
                        return new String[]{"AttachPoint_Weapon TwoHanded"};
                    }
                    return new String[]{"AttachPoint_Weapon"};
                }
                case KNIVES: {
                    if (bl3) {
                        return new String[]{"AttachPoint_Pelvis Left", "AttachPoint_Pelvis Right"};
                    }
                    return new String[]{"AttachPoint_Weapon", "AttachPoint_Weapon Left"};
                }
                case MAGIC_STAFF: {
                    if (bl3) {
                        return new String[]{"AttachPoint_Ribcage Back Staff"};
                    }
                    if (bl2) {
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
                    if (bl3) {
                        return new String[]{"AttachPoint_Ribcage Back"};
                    }
                    if (bl2) {
                        return new String[]{"AttachPoint_Weapon Halberd"};
                    }
                    return new String[]{"AttachPoint_Weapon"};
                }
                case THROWABLE_WEAPON: {
                    if (bl3) {
                        return new String[]{"AttachPoint_Pelvis Left"};
                    }
                    if (bl2) {
                        return new String[]{"AttachPoint_Weapon Grenade"};
                    }
                    return new String[]{"AttachPoint_Weapon"};
                }
            }
            dkh.c(5, "SFPaperdollConstants", "getAttachPointNames() Invalid weapontype provided: " + (Object)((Object)sFInventoryConstants$WeaponTypes) + " for resource=" + n2);
            return null;
        }
        if (ResourceTree.isDescendant(n2, lft.laG)) {
            if (bl3) {
                return new String[]{"AttachPoint_Shield"};
            }
            return null;
        }
        if (ResourceTree.isDescendant(n2, lft.lcr)) {
            if (bl3) {
                return new String[]{"AttachPoint_Pelvis Left"};
            }
            if (n2 == lft.lct) {
                return new String[]{"AttachPoint Shovel"};
            }
            return new String[]{"AttachPoint_Weapon"};
        }
        dkh.c(5, "SFPaperdollConstants", "getAttachPointNames() Invalid resourcetype provided: '" + ResourceTree.getName(n2) + "'");
        return null;
    }

    public static boolean m(int n2, boolean bl2) {
        return ctf.a(false, n2, bl2) != null;
    }

    private ctf() {
    }
}


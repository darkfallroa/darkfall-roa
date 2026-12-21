// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

import java.util.Arrays;
import java.util.Map;

public final class SFPaperdollConstants$LayerTypes
extends Enum {
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_UNDEFINED;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_NONE;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_AMMUNITION;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_ARMS;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_CAPE;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_ELBOW;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_GIRDLE;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_GLOVES;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_GREAVES;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_HELMET;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_NECK;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_PANTS;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_PANTSARMOR;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_RIGHT_EAR;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_RINGS;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_ROBE;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_SHIELD;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_SHIRT;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_SHOES;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_SHOULDERS;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_SKIRT;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_TORSO;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_WEAPON;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_BEARD;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_EAR;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_FACIAL_VARIATION;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_FOREHEAD;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_HAIR;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_MUSTACHE;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_NOSE;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_SKIN;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_TUSK;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_SKIN_COLOR;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_HAIR_COLOR;
    public static SFPaperdollConstants$LayerTypes[] ApparelLayerTypes;
    public static SFPaperdollConstants$LayerTypes[] ArmorLayerTypes;
    private static float[] eiQ;
    private static final float eiR = 17.0f;
    private static SFPaperdollConstants$LayerTypes[] eiS;
    private static SFPaperdollConstants$LayerTypes[] eiT;
    private static SFPaperdollConstants$LayerTypes[] eiU;
    private static final /* synthetic */ SFPaperdollConstants$LayerTypes[] eiV;
    static final /* synthetic */ boolean s;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_LOOT_BAG;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_RUNE_BOOK;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_TELEPORT_RUNE;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_FIGURINE;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_FOOD;
    public static final /* enum */ SFPaperdollConstants$LayerTypes LAYER_WORKBENCH;

    public static SFPaperdollConstants$LayerTypes[] values() {
        return (SFPaperdollConstants$LayerTypes[])eiV.clone();
    }

    public static SFPaperdollConstants$LayerTypes valueOf(String string) {
        return Enum.valueOf(SFPaperdollConstants$LayerTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPaperdollConstants$LayerTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFPaperdollConstants$LayerTypes chooseRandomArmorLayer() {
        int n = (int)(lbh.ckg().nextFloat() * (float)eiS.length);
        float f = eiQ[n] / 17.0f;
        if (lbh.ckg().bw(f)) {
            return eiS[n];
        }
        return null;
    }

    public static SFPaperdollConstants$LayerTypes chooseRandomArmorLayer(Map map2) {
        int n;
        if (map2.isEmpty()) {
            return null;
        }
        int n2 = 0;
        for (n = 0; n < eiS.length; ++n) {
            if (!map2.containsKey((Object)eiS[n])) continue;
            SFPaperdollConstants$LayerTypes.eiU[n2] = eiS[n];
            ++n2;
        }
        if (n2 == 0) {
            return null;
        }
        n = (int)(lbh.ckg().nextFloat() * (float)n2);
        if (!s && n >= eiU.length) {
            throw new AssertionError();
        }
        return eiU[n];
    }

    public static SFPaperdollConstants$LayerTypes chooseRandomNonArmorLayer(Map map2) {
        int n;
        if (map2.isEmpty()) {
            return null;
        }
        if (!lbh.ckg().bw(0.35f)) {
            return null;
        }
        int n2 = 0;
        for (n = 0; n < eiT.length; ++n) {
            if (!map2.containsKey((Object)eiT[n])) continue;
            SFPaperdollConstants$LayerTypes.eiU[n2] = eiT[n];
            ++n2;
        }
        if (n2 == 0) {
            return null;
        }
        n = (int)(lbh.ckg().nextFloat() * (float)n2);
        if (!s && n >= eiU.length) {
            throw new AssertionError();
        }
        return eiU[n];
    }

    public static boolean containsVisuallyAttachedApparels(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        if (sFPaperdollConstants$LayerTypes == null) {
            dkh.c((int)5, (String)"LayerTypes", (String)("containsVisuallyAttachedApparels() Invalid LayerType provided: " + (Object)((Object)sFPaperdollConstants$LayerTypes)));
            return false;
        }
        switch (dxq.dJl[sFPaperdollConstants$LayerTypes.ordinal()]) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: {
                return true;
            }
        }
        return false;
    }

    public static String findLayerName(int n) {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray = SFPaperdollConstants$LayerTypes.values();
        if (n < 0 || n >= sFPaperdollConstants$LayerTypesArray.length) {
            dkh.c((int)5, (String)"LayerTypes", (String)"findLayerName() LayerType is invalid.");
            return null;
        }
        return sFPaperdollConstants$LayerTypesArray[n].name();
    }

    public static SFPaperdollConstants$LayerTypes findLayerType(String string) {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray = SFPaperdollConstants$LayerTypes.values();
        int n = sFPaperdollConstants$LayerTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFPaperdollConstants$LayerTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$LayerTypesArray[i];
        }
        return null;
    }

    public static int findLayerType_int(String string) {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray = SFPaperdollConstants$LayerTypes.values();
        int n = sFPaperdollConstants$LayerTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFPaperdollConstants$LayerTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$LayerTypesArray[i].ordinal();
        }
        return -1;
    }

    public static String[] getAttachPointNames(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        if (sFPaperdollConstants$LayerTypes == null) {
            dkh.c((int)5, (String)"LayerTypes", (String)"getAttachPointNames() LayerType is null.");
            return null;
        }
        switch (dxq.dJl[sFPaperdollConstants$LayerTypes.ordinal()]) {
            case 15: {
                return new String[0];
            }
            case 16: {
                return new String[]{"AttachPoint_Shield"};
            }
            case 1: {
                return new String[]{"AttachPoint_Left Armpad", "AttachPoint_Right Armpad"};
            }
            case 2: {
                return new String[]{"AttachPoint_Cape"};
            }
            case 3: {
                return new String[]{"AttachPoint_Left Elbow", "AttachPoint_Right Elbow"};
            }
            case 4: {
                return new String[]{"AttachPoint_Left Girdle", "AttachPoint_Middle Girdle", "AttachPoint_Right Girdle"};
            }
            case 5: {
                return new String[]{"AttachPoint_Left Glove", "AttachPoint_Right Glove"};
            }
            case 6: {
                return new String[]{"AttachPoint_Left Greave", "AttachPoint_Right Greave"};
            }
            case 7: {
                return new String[]{"AttachPoint_Hair", "AttachPoint_Helmet"};
            }
            case 17: {
                return new String[]{"AttachPoint_Necklace"};
            }
            case 8: {
                return new String[]{"AttachPoint_Pants"};
            }
            case 9: {
                return new String[]{"AttachPoint_PantsArmor"};
            }
            case 18: {
                return new String[0];
            }
            case 19: {
                return new String[0];
            }
            case 10: {
                return new String[]{"AttachPoint_Robe"};
            }
            case 20: {
                return new String[]{"AttachPoint_Shield"};
            }
            case 11: {
                return new String[]{"AttachPoint_Shirt"};
            }
            case 12: {
                return new String[]{"AttachPoint_Left Shoe", "AttachPoint_Right Shoe"};
            }
            case 13: {
                return new String[]{"AttachPoint_Left Shoulderpad", "AttachPoint_Right Shoulderpad"};
            }
            case 14: {
                return new String[]{"AttachPoint_Torso"};
            }
            case 21: {
                return new String[]{"AttachPoint_Weapon", "AttachPoint_Weapon Left"};
            }
        }
        dkh.c((int)5, (String)"LayerTypes", (String)("getAttachPointNames() Unknown layertype provided: " + (Object)((Object)sFPaperdollConstants$LayerTypes)));
        return null;
    }

    public static int getLayerCount() {
        return SFPaperdollConstants$LayerTypes.values().length;
    }

    public static String getLayerName(int n) {
        String string = SFPaperdollConstants$LayerTypes.findLayerName(n);
        if (!s && string == null) {
            throw new AssertionError((Object)("Invalid layer type: " + n));
        }
        return string;
    }

    public static String[] getLayerNames() {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray = SFPaperdollConstants$LayerTypes.values();
        String[] stringArray = new String[sFPaperdollConstants$LayerTypesArray.length];
        int n = stringArray.length;
        for (int i = 0; i < n; ++i) {
            stringArray[i] = sFPaperdollConstants$LayerTypesArray[i].name();
        }
        return stringArray;
    }

    public static SFPaperdollConstants$LayerTypes getLayerType(int n) {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray = SFPaperdollConstants$LayerTypes.values();
        if (n < 0 || n >= sFPaperdollConstants$LayerTypesArray.length) {
            dkh.c((int)5, (String)"LayerTypes", (String)"getLayerType() Ordinal is invalid.");
            return null;
        }
        return sFPaperdollConstants$LayerTypesArray[n];
    }

    public static int getLayerType(String string) {
        int n = SFPaperdollConstants$LayerTypes.findLayerType_int(string);
        if (!s && n >= 0) {
            throw new AssertionError((Object)("Invalid layer name: '" + string + "'"));
        }
        return n;
    }

    public static boolean isArmorLayer(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        switch (dxq.dJl[sFPaperdollConstants$LayerTypes.ordinal()]) {
            case 1: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 9: 
            case 12: 
            case 13: 
            case 14: 
            case 20: {
                return true;
            }
        }
        return false;
    }

    public static boolean isHairLayer(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        switch (dxq.dJl[sFPaperdollConstants$LayerTypes.ordinal()]) {
            case 22: 
            case 23: 
            case 24: 
            case 25: 
            case 26: {
                return true;
            }
        }
        return false;
    }

    static {
        LAYER_LOOT_BAG = new SFPaperdollConstants$LayerTypes("LAYER_LOOT_BAG", 34);
        LAYER_RUNE_BOOK = new SFPaperdollConstants$LayerTypes("LAYER_RUNE_BOOK", 35);
        LAYER_TELEPORT_RUNE = new SFPaperdollConstants$LayerTypes("LAYER_TELEPORT_RUNE", 36);
        LAYER_FIGURINE = new SFPaperdollConstants$LayerTypes("LAYER_FIGURINE", 37);
        LAYER_FOOD = new SFPaperdollConstants$LayerTypes("LAYER_FOOD", 38);
        s = !ctf.class.desiredAssertionStatus();
        LAYER_UNDEFINED = new SFPaperdollConstants$LayerTypes("LAYER_UNDEFINED", 0);
        LAYER_NONE = new SFPaperdollConstants$LayerTypes("LAYER_NONE", 1);
        LAYER_AMMUNITION = new SFPaperdollConstants$LayerTypes("LAYER_AMMUNITION", 2);
        LAYER_ARMS = new SFPaperdollConstants$LayerTypes("LAYER_ARMS", 3);
        LAYER_CAPE = new SFPaperdollConstants$LayerTypes("LAYER_CAPE", 4);
        LAYER_ELBOW = new SFPaperdollConstants$LayerTypes("LAYER_ELBOW", 5);
        LAYER_GIRDLE = new SFPaperdollConstants$LayerTypes("LAYER_GIRDLE", 6);
        LAYER_GLOVES = new SFPaperdollConstants$LayerTypes("LAYER_GLOVES", 7);
        LAYER_GREAVES = new SFPaperdollConstants$LayerTypes("LAYER_GREAVES", 8);
        LAYER_HELMET = new SFPaperdollConstants$LayerTypes("LAYER_HELMET", 9);
        LAYER_NECK = new SFPaperdollConstants$LayerTypes("LAYER_NECK", 10);
        LAYER_PANTS = new SFPaperdollConstants$LayerTypes("LAYER_PANTS", 11);
        LAYER_PANTSARMOR = new SFPaperdollConstants$LayerTypes("LAYER_PANTSARMOR", 12);
        LAYER_RIGHT_EAR = new SFPaperdollConstants$LayerTypes("LAYER_RIGHT_EAR", 13);
        LAYER_RINGS = new SFPaperdollConstants$LayerTypes("LAYER_RINGS", 14);
        LAYER_ROBE = new SFPaperdollConstants$LayerTypes("LAYER_ROBE", 15);
        LAYER_SHIELD = new SFPaperdollConstants$LayerTypes("LAYER_SHIELD", 16);
        LAYER_SHIRT = new SFPaperdollConstants$LayerTypes("LAYER_SHIRT", 17);
        LAYER_SHOES = new SFPaperdollConstants$LayerTypes("LAYER_SHOES", 18);
        LAYER_SHOULDERS = new SFPaperdollConstants$LayerTypes("LAYER_SHOULDERS", 19);
        LAYER_SKIRT = new SFPaperdollConstants$LayerTypes("LAYER_SKIRT", 20);
        LAYER_TORSO = new SFPaperdollConstants$LayerTypes("LAYER_TORSO", 21);
        LAYER_WEAPON = new SFPaperdollConstants$LayerTypes("LAYER_WEAPON", 22);
        LAYER_BEARD = new SFPaperdollConstants$LayerTypes("LAYER_BEARD", 23);
        LAYER_EAR = new SFPaperdollConstants$LayerTypes("LAYER_EAR", 24);
        LAYER_FACIAL_VARIATION = new SFPaperdollConstants$LayerTypes("LAYER_FACIAL_VARIATION", 25);
        LAYER_FOREHEAD = new SFPaperdollConstants$LayerTypes("LAYER_FOREHEAD", 26);
        LAYER_HAIR = new SFPaperdollConstants$LayerTypes("LAYER_HAIR", 27);
        LAYER_MUSTACHE = new SFPaperdollConstants$LayerTypes("LAYER_MUSTACHE", 28);
        LAYER_NOSE = new SFPaperdollConstants$LayerTypes("LAYER_NOSE", 29);
        LAYER_SKIN = new SFPaperdollConstants$LayerTypes("LAYER_SKIN", 30);
        LAYER_TUSK = new SFPaperdollConstants$LayerTypes("LAYER_TUSK", 31);
        LAYER_SKIN_COLOR = new SFPaperdollConstants$LayerTypes("LAYER_SKIN_COLOR", 32);
        LAYER_HAIR_COLOR = new SFPaperdollConstants$LayerTypes("LAYER_HAIR_COLOR", 33);
        eiV = new SFPaperdollConstants$LayerTypes[]{LAYER_UNDEFINED, LAYER_NONE, LAYER_AMMUNITION, LAYER_ARMS, LAYER_CAPE, LAYER_ELBOW, LAYER_GIRDLE, LAYER_GLOVES, LAYER_GREAVES, LAYER_HELMET, LAYER_NECK, LAYER_PANTS, LAYER_PANTSARMOR, LAYER_RIGHT_EAR, LAYER_RINGS, LAYER_ROBE, LAYER_SHIELD, LAYER_SHIRT, LAYER_SHOES, LAYER_SHOULDERS, LAYER_SKIRT, LAYER_TORSO, LAYER_WEAPON, LAYER_BEARD, LAYER_EAR, LAYER_FACIAL_VARIATION, LAYER_FOREHEAD, LAYER_HAIR, LAYER_MUSTACHE, LAYER_NOSE, LAYER_SKIN, LAYER_TUSK, LAYER_SKIN_COLOR, LAYER_HAIR_COLOR, LAYER_LOOT_BAG, LAYER_RUNE_BOOK, LAYER_TELEPORT_RUNE, LAYER_FIGURINE, LAYER_FOOD};
        ApparelLayerTypes = new SFPaperdollConstants$LayerTypes[]{LAYER_ARMS, LAYER_CAPE, LAYER_ELBOW, LAYER_GIRDLE, LAYER_GLOVES, LAYER_GREAVES, LAYER_HELMET, LAYER_NECK, LAYER_PANTS, LAYER_PANTSARMOR, LAYER_RIGHT_EAR, LAYER_RINGS, LAYER_ROBE, LAYER_SHIRT, LAYER_SHOES, LAYER_SHOULDERS, LAYER_TORSO};
        ArmorLayerTypes = new SFPaperdollConstants$LayerTypes[]{LAYER_ARMS, LAYER_ELBOW, LAYER_GIRDLE, LAYER_GLOVES, LAYER_GREAVES, LAYER_HELMET, LAYER_PANTSARMOR, LAYER_SHOES, LAYER_SHOULDERS, LAYER_TORSO};
        eiQ = new float[]{1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 2.0f, 1.0f, 2.0f, 1.0f, 1.0f, 4.0f};
        eiS = new SFPaperdollConstants$LayerTypes[]{LAYER_ARMS, LAYER_ELBOW, LAYER_GIRDLE, LAYER_GLOVES, LAYER_GREAVES, LAYER_HELMET, LAYER_PANTSARMOR, LAYER_SHIELD, LAYER_SHOES, LAYER_SHOULDERS, LAYER_TORSO};
        eiT = new SFPaperdollConstants$LayerTypes[]{LAYER_NECK, LAYER_PANTS, LAYER_RIGHT_EAR, LAYER_RINGS, LAYER_ROBE, LAYER_SHIRT};
        eiU = new SFPaperdollConstants$LayerTypes[SFPaperdollConstants$LayerTypes.values().length + 10];
        LAYER_WORKBENCH = new SFPaperdollConstants$LayerTypes("LAYER_WORKBENCH", 39);
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray = Arrays.copyOf(eiV, 40);
        sFPaperdollConstants$LayerTypesArray[39] = LAYER_WORKBENCH;
        eiV = sFPaperdollConstants$LayerTypesArray;
    }
}


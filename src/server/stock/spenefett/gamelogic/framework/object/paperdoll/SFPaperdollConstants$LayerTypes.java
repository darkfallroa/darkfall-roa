// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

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
        int n2 = (int)(lbh.ckg().nextFloat() * (float)eiS.length);
        float f2 = eiQ[n2] / 17.0f;
        if (lbh.ckg().bw(f2)) {
            return eiS[n2];
        }
        return null;
    }

    public static SFPaperdollConstants$LayerTypes chooseRandomArmorLayer(Map map2) {
        int n2;
        if (map2.isEmpty()) {
            return null;
        }
        int n3 = 0;
        for (n2 = 0; n2 < eiS.length; ++n2) {
            if (!map2.containsKey((Object)eiS[n2])) continue;
            SFPaperdollConstants$LayerTypes.eiU[n3] = eiS[n2];
            ++n3;
        }
        if (n3 == 0) {
            return null;
        }
        n2 = (int)(lbh.ckg().nextFloat() * (float)n3);
        if (!s && n2 >= eiU.length) {
            throw new AssertionError();
        }
        return eiU[n2];
    }

    public static SFPaperdollConstants$LayerTypes chooseRandomNonArmorLayer(Map map2) {
        int n2;
        if (map2.isEmpty()) {
            return null;
        }
        if (!lbh.ckg().bw(0.35f)) {
            return null;
        }
        int n3 = 0;
        for (n2 = 0; n2 < eiT.length; ++n2) {
            if (!map2.containsKey((Object)eiT[n2])) continue;
            SFPaperdollConstants$LayerTypes.eiU[n3] = eiT[n2];
            ++n3;
        }
        if (n3 == 0) {
            return null;
        }
        n2 = (int)(lbh.ckg().nextFloat() * (float)n3);
        if (!s && n2 >= eiU.length) {
            throw new AssertionError();
        }
        return eiU[n2];
    }

    public static boolean containsVisuallyAttachedApparels(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        if (sFPaperdollConstants$LayerTypes == null) {
            dkh.c(5, "LayerTypes", "containsVisuallyAttachedApparels() Invalid LayerType provided: " + (Object)((Object)sFPaperdollConstants$LayerTypes));
            return false;
        }
        switch (sFPaperdollConstants$LayerTypes) {
            case LAYER_ARMS: 
            case LAYER_CAPE: 
            case LAYER_ELBOW: 
            case LAYER_GIRDLE: 
            case LAYER_GLOVES: 
            case LAYER_GREAVES: 
            case LAYER_HELMET: 
            case LAYER_PANTS: 
            case LAYER_PANTSARMOR: 
            case LAYER_ROBE: 
            case LAYER_SHIRT: 
            case LAYER_SHOES: 
            case LAYER_SHOULDERS: 
            case LAYER_TORSO: {
                return true;
            }
        }
        return false;
    }

    public static String findLayerName(int n2) {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray = SFPaperdollConstants$LayerTypes.values();
        if (n2 < 0 || n2 >= sFPaperdollConstants$LayerTypesArray.length) {
            dkh.c(5, "LayerTypes", "findLayerName() LayerType is invalid.");
            return null;
        }
        return sFPaperdollConstants$LayerTypesArray[n2].name();
    }

    public static SFPaperdollConstants$LayerTypes findLayerType(String string) {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray = SFPaperdollConstants$LayerTypes.values();
        int n2 = sFPaperdollConstants$LayerTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFPaperdollConstants$LayerTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$LayerTypesArray[i2];
        }
        return null;
    }

    public static int findLayerType_int(String string) {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray = SFPaperdollConstants$LayerTypes.values();
        int n2 = sFPaperdollConstants$LayerTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFPaperdollConstants$LayerTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFPaperdollConstants$LayerTypesArray[i2].ordinal();
        }
        return -1;
    }

    public static String[] getAttachPointNames(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        if (sFPaperdollConstants$LayerTypes == null) {
            dkh.c(5, "LayerTypes", "getAttachPointNames() LayerType is null.");
            return null;
        }
        switch (sFPaperdollConstants$LayerTypes) {
            case LAYER_NONE: {
                return new String[0];
            }
            case LAYER_AMMUNITION: {
                return new String[]{"AttachPoint_Shield"};
            }
            case LAYER_ARMS: {
                return new String[]{"AttachPoint_Left Armpad", "AttachPoint_Right Armpad"};
            }
            case LAYER_CAPE: {
                return new String[]{"AttachPoint_Cape"};
            }
            case LAYER_ELBOW: {
                return new String[]{"AttachPoint_Left Elbow", "AttachPoint_Right Elbow"};
            }
            case LAYER_GIRDLE: {
                return new String[]{"AttachPoint_Left Girdle", "AttachPoint_Middle Girdle", "AttachPoint_Right Girdle"};
            }
            case LAYER_GLOVES: {
                return new String[]{"AttachPoint_Left Glove", "AttachPoint_Right Glove"};
            }
            case LAYER_GREAVES: {
                return new String[]{"AttachPoint_Left Greave", "AttachPoint_Right Greave"};
            }
            case LAYER_HELMET: {
                return new String[]{"AttachPoint_Hair", "AttachPoint_Helmet"};
            }
            case LAYER_NECK: {
                return new String[]{"AttachPoint_Necklace"};
            }
            case LAYER_PANTS: {
                return new String[]{"AttachPoint_Pants"};
            }
            case LAYER_PANTSARMOR: {
                return new String[]{"AttachPoint_PantsArmor"};
            }
            case LAYER_RIGHT_EAR: {
                return new String[0];
            }
            case LAYER_RINGS: {
                return new String[0];
            }
            case LAYER_ROBE: {
                return new String[]{"AttachPoint_Robe"};
            }
            case LAYER_SHIELD: {
                return new String[]{"AttachPoint_Shield"};
            }
            case LAYER_SHIRT: {
                return new String[]{"AttachPoint_Shirt"};
            }
            case LAYER_SHOES: {
                return new String[]{"AttachPoint_Left Shoe", "AttachPoint_Right Shoe"};
            }
            case LAYER_SHOULDERS: {
                return new String[]{"AttachPoint_Left Shoulderpad", "AttachPoint_Right Shoulderpad"};
            }
            case LAYER_TORSO: {
                return new String[]{"AttachPoint_Torso"};
            }
            case LAYER_WEAPON: {
                return new String[]{"AttachPoint_Weapon", "AttachPoint_Weapon Left"};
            }
        }
        dkh.c(5, "LayerTypes", "getAttachPointNames() Unknown layertype provided: " + (Object)((Object)sFPaperdollConstants$LayerTypes));
        return null;
    }

    public static int getLayerCount() {
        return SFPaperdollConstants$LayerTypes.values().length;
    }

    public static String getLayerName(int n2) {
        String string = SFPaperdollConstants$LayerTypes.findLayerName(n2);
        if (!s && string == null) {
            throw new AssertionError((Object)("Invalid layer type: " + n2));
        }
        return string;
    }

    public static String[] getLayerNames() {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray = SFPaperdollConstants$LayerTypes.values();
        String[] stringArray = new String[sFPaperdollConstants$LayerTypesArray.length];
        int n2 = stringArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = sFPaperdollConstants$LayerTypesArray[i2].name();
        }
        return stringArray;
    }

    public static SFPaperdollConstants$LayerTypes getLayerType(int n2) {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray = SFPaperdollConstants$LayerTypes.values();
        if (n2 < 0 || n2 >= sFPaperdollConstants$LayerTypesArray.length) {
            dkh.c(5, "LayerTypes", "getLayerType() Ordinal is invalid.");
            return null;
        }
        return sFPaperdollConstants$LayerTypesArray[n2];
    }

    public static int getLayerType(String string) {
        int n2 = SFPaperdollConstants$LayerTypes.findLayerType_int(string);
        if (!s && n2 >= 0) {
            throw new AssertionError((Object)("Invalid layer name: '" + string + "'"));
        }
        return n2;
    }

    public static boolean isArmorLayer(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        switch (sFPaperdollConstants$LayerTypes) {
            case LAYER_ARMS: 
            case LAYER_ELBOW: 
            case LAYER_GIRDLE: 
            case LAYER_GLOVES: 
            case LAYER_GREAVES: 
            case LAYER_HELMET: 
            case LAYER_PANTSARMOR: 
            case LAYER_SHOES: 
            case LAYER_SHOULDERS: 
            case LAYER_TORSO: 
            case LAYER_SHIELD: {
                return true;
            }
        }
        return false;
    }

    public static boolean isHairLayer(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        switch (sFPaperdollConstants$LayerTypes) {
            case LAYER_BEARD: 
            case LAYER_EAR: 
            case LAYER_HAIR: 
            case LAYER_MUSTACHE: 
            case LAYER_TUSK: {
                return true;
            }
        }
        return false;
    }

    static {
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
        eiV = new SFPaperdollConstants$LayerTypes[]{LAYER_UNDEFINED, LAYER_NONE, LAYER_AMMUNITION, LAYER_ARMS, LAYER_CAPE, LAYER_ELBOW, LAYER_GIRDLE, LAYER_GLOVES, LAYER_GREAVES, LAYER_HELMET, LAYER_NECK, LAYER_PANTS, LAYER_PANTSARMOR, LAYER_RIGHT_EAR, LAYER_RINGS, LAYER_ROBE, LAYER_SHIELD, LAYER_SHIRT, LAYER_SHOES, LAYER_SHOULDERS, LAYER_SKIRT, LAYER_TORSO, LAYER_WEAPON, LAYER_BEARD, LAYER_EAR, LAYER_FACIAL_VARIATION, LAYER_FOREHEAD, LAYER_HAIR, LAYER_MUSTACHE, LAYER_NOSE, LAYER_SKIN, LAYER_TUSK, LAYER_SKIN_COLOR, LAYER_HAIR_COLOR};
        ApparelLayerTypes = new SFPaperdollConstants$LayerTypes[]{LAYER_ARMS, LAYER_CAPE, LAYER_ELBOW, LAYER_GIRDLE, LAYER_GLOVES, LAYER_GREAVES, LAYER_HELMET, LAYER_NECK, LAYER_PANTS, LAYER_PANTSARMOR, LAYER_RIGHT_EAR, LAYER_RINGS, LAYER_ROBE, LAYER_SHIRT, LAYER_SHOES, LAYER_SHOULDERS, LAYER_TORSO};
        ArmorLayerTypes = new SFPaperdollConstants$LayerTypes[]{LAYER_ARMS, LAYER_ELBOW, LAYER_GIRDLE, LAYER_GLOVES, LAYER_GREAVES, LAYER_HELMET, LAYER_PANTSARMOR, LAYER_SHOES, LAYER_SHOULDERS, LAYER_TORSO};
        eiQ = new float[]{1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 2.0f, 1.0f, 2.0f, 1.0f, 1.0f, 4.0f};
        eiS = new SFPaperdollConstants$LayerTypes[]{LAYER_ARMS, LAYER_ELBOW, LAYER_GIRDLE, LAYER_GLOVES, LAYER_GREAVES, LAYER_HELMET, LAYER_PANTSARMOR, LAYER_SHIELD, LAYER_SHOES, LAYER_SHOULDERS, LAYER_TORSO};
        eiT = new SFPaperdollConstants$LayerTypes[]{LAYER_NECK, LAYER_PANTS, LAYER_RIGHT_EAR, LAYER_RINGS, LAYER_ROBE, LAYER_SHIRT};
        eiU = new SFPaperdollConstants$LayerTypes[SFPaperdollConstants$LayerTypes.values().length + 10];
    }
}


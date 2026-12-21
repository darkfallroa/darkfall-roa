// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.level;

public final class SFLevelRemoveDynamicObjectsMessage$RemoveTypes
extends Enum {
    public static final /* enum */ SFLevelRemoveDynamicObjectsMessage$RemoveTypes ALL_DYNMIC_OBJECTS = new SFLevelRemoveDynamicObjectsMessage$RemoveTypes("ALL_DYNMIC_OBJECTS", 0);
    public static final /* enum */ SFLevelRemoveDynamicObjectsMessage$RemoveTypes SPECIAL_EFFECTS = new SFLevelRemoveDynamicObjectsMessage$RemoveTypes("SPECIAL_EFFECTS", 1);
    public static final /* enum */ SFLevelRemoveDynamicObjectsMessage$RemoveTypes VENDORS = new SFLevelRemoveDynamicObjectsMessage$RemoveTypes("VENDORS", 2);
    private static final /* synthetic */ SFLevelRemoveDynamicObjectsMessage$RemoveTypes[] ains;

    public static SFLevelRemoveDynamicObjectsMessage$RemoveTypes[] values() {
        return (SFLevelRemoveDynamicObjectsMessage$RemoveTypes[])ains.clone();
    }

    public static SFLevelRemoveDynamicObjectsMessage$RemoveTypes valueOf(String string) {
        return Enum.valueOf(SFLevelRemoveDynamicObjectsMessage$RemoveTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFLevelRemoveDynamicObjectsMessage$RemoveTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFLevelRemoveDynamicObjectsMessage$RemoveTypes[] lfv() {
        return new SFLevelRemoveDynamicObjectsMessage$RemoveTypes[]{ALL_DYNMIC_OBJECTS, SPECIAL_EFFECTS, VENDORS};
    }

    static {
        ains = SFLevelRemoveDynamicObjectsMessage$RemoveTypes.lfv();
    }
}


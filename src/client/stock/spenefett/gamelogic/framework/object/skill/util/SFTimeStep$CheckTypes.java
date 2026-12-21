// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

public final class SFTimeStep$CheckTypes
extends Enum {
    public static final /* enum */ SFTimeStep$CheckTypes NI_NI = new SFTimeStep$CheckTypes("NI_NI", 0);
    public static final /* enum */ SFTimeStep$CheckTypes NI_I = new SFTimeStep$CheckTypes("NI_I", 1);
    public static final /* enum */ SFTimeStep$CheckTypes I_NI = new SFTimeStep$CheckTypes("I_NI", 2);
    public static final /* enum */ SFTimeStep$CheckTypes I_I = new SFTimeStep$CheckTypes("I_I", 3);
    private static final /* synthetic */ SFTimeStep$CheckTypes[] xuh;

    public static SFTimeStep$CheckTypes[] values() {
        return (SFTimeStep$CheckTypes[])xuh.clone();
    }

    public static SFTimeStep$CheckTypes valueOf(String string) {
        return Enum.valueOf(SFTimeStep$CheckTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTimeStep$CheckTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFTimeStep$CheckTypes getCheckType(String string) {
        if (string == null) {
            return null;
        }
        SFTimeStep$CheckTypes[] sFTimeStep$CheckTypesArray = SFTimeStep$CheckTypes.values();
        for (int i = 0; i < sFTimeStep$CheckTypesArray.length; ++i) {
            if (!sFTimeStep$CheckTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFTimeStep$CheckTypesArray[i];
        }
        return null;
    }

    private static /* synthetic */ SFTimeStep$CheckTypes[] jbn() {
        return new SFTimeStep$CheckTypes[]{NI_NI, NI_I, I_NI, I_I};
    }

    static {
        xuh = SFTimeStep$CheckTypes.jbn();
    }
}


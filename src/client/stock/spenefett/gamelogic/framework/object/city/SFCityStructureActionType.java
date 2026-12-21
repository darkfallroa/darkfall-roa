// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

public final class SFCityStructureActionType
extends Enum {
    public static final /* enum */ SFCityStructureActionType NO_ACTION = new SFCityStructureActionType("NO_ACTION", 0);
    public static final /* enum */ SFCityStructureActionType DESTROY_BUILDING = new SFCityStructureActionType("DESTROY_BUILDING", 1);
    public static final /* enum */ SFCityStructureActionType DOWNGRADE_BUILDING = new SFCityStructureActionType("DOWNGRADE_BUILDING", 2);
    public static final /* enum */ SFCityStructureActionType DISABLE_BUILDING = new SFCityStructureActionType("DISABLE_BUILDING", 3);
    private static final /* synthetic */ SFCityStructureActionType[] kzz;

    public static SFCityStructureActionType[] values() {
        return (SFCityStructureActionType[])kzz.clone();
    }

    public static SFCityStructureActionType valueOf(String string) {
        return Enum.valueOf(SFCityStructureActionType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCityStructureActionType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCityStructureActionType[] eci() {
        return new SFCityStructureActionType[]{NO_ACTION, DESTROY_BUILDING, DOWNGRADE_BUILDING, DISABLE_BUILDING};
    }

    static {
        kzz = SFCityStructureActionType.eci();
    }
}


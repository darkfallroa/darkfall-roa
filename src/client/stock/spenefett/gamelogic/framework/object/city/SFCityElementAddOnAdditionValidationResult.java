// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

public final class SFCityElementAddOnAdditionValidationResult
extends Enum {
    public static final /* enum */ SFCityElementAddOnAdditionValidationResult OK = new SFCityElementAddOnAdditionValidationResult("OK", 0, 0);
    public static final /* enum */ SFCityElementAddOnAdditionValidationResult STRUCTURE_ALREADY_HAS_AN_ADD_ON = new SFCityElementAddOnAdditionValidationResult("STRUCTURE_ALREADY_HAS_AN_ADD_ON", 1, 50);
    public static final /* enum */ SFCityElementAddOnAdditionValidationResult STRUCTURE_IS_DISABLED = new SFCityElementAddOnAdditionValidationResult("STRUCTURE_IS_DISABLED", 2, 51);
    public static final /* enum */ SFCityElementAddOnAdditionValidationResult ALTAR_IS_VULNERABLE = new SFCityElementAddOnAdditionValidationResult("ALTAR_IS_VULNERABLE", 3, 100);
    public static final /* enum */ SFCityElementAddOnAdditionValidationResult ALTAR_IS_RESTORING = new SFCityElementAddOnAdditionValidationResult("ALTAR_IS_RESTORING", 4, 101);
    public static final /* enum */ SFCityElementAddOnAdditionValidationResult ALTAR_IS_BEING_CHALLENGED = new SFCityElementAddOnAdditionValidationResult("ALTAR_IS_BEING_CHALLENGED", 5, 102);
    public static final /* enum */ SFCityElementAddOnAdditionValidationResult ALTAR_ALREADY_HAS_AN_OBELISK = new SFCityElementAddOnAdditionValidationResult("ALTAR_ALREADY_HAS_AN_OBELISK", 6, 103);
    private final int kwj;
    private static final /* synthetic */ SFCityElementAddOnAdditionValidationResult[] kwk;

    public static SFCityElementAddOnAdditionValidationResult[] values() {
        return (SFCityElementAddOnAdditionValidationResult[])kwk.clone();
    }

    public static SFCityElementAddOnAdditionValidationResult valueOf(String string) {
        return Enum.valueOf(SFCityElementAddOnAdditionValidationResult.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCityElementAddOnAdditionValidationResult() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.kwj = var3_1;
    }

    public int getCityStructureModifyResponseMessageResult() {
        return this.kwj;
    }

    private static /* synthetic */ SFCityElementAddOnAdditionValidationResult[] dyo() {
        return new SFCityElementAddOnAdditionValidationResult[]{OK, STRUCTURE_ALREADY_HAS_AN_ADD_ON, STRUCTURE_IS_DISABLED, ALTAR_IS_VULNERABLE, ALTAR_IS_RESTORING, ALTAR_IS_BEING_CHALLENGED, ALTAR_ALREADY_HAS_AN_OBELISK};
    }

    static {
        kwk = SFCityElementAddOnAdditionValidationResult.dyo();
    }
}


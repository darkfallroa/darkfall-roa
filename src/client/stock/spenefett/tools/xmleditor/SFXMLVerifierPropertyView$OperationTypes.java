// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.tools.xmleditor;

public final class SFXMLVerifierPropertyView$OperationTypes
extends Enum {
    public static final /* enum */ SFXMLVerifierPropertyView$OperationTypes VERIFY_RESOURCE_FILES = new SFXMLVerifierPropertyView$OperationTypes("VERIFY_RESOURCE_FILES", 0);
    public static final /* enum */ SFXMLVerifierPropertyView$OperationTypes VERIFY_SKILL_FILES = new SFXMLVerifierPropertyView$OperationTypes("VERIFY_SKILL_FILES", 1);
    public static final /* enum */ SFXMLVerifierPropertyView$OperationTypes VERIFY_SKILL_TEST_FILES = new SFXMLVerifierPropertyView$OperationTypes("VERIFY_SKILL_TEST_FILES", 2);
    public static final /* enum */ SFXMLVerifierPropertyView$OperationTypes VERIFY_MONSTER_INVENTORY_FILES = new SFXMLVerifierPropertyView$OperationTypes("VERIFY_MONSTER_INVENTORY_FILES", 3);
    public static final /* enum */ SFXMLVerifierPropertyView$OperationTypes VERIFY_VENDOR_SHOP_INVENTORY_FILES = new SFXMLVerifierPropertyView$OperationTypes("VERIFY_VENDOR_SHOP_INVENTORY_FILES", 4);
    public static final /* enum */ SFXMLVerifierPropertyView$OperationTypes VERIFY_OBJECTSTATEMANAGER_FILES = new SFXMLVerifierPropertyView$OperationTypes("VERIFY_OBJECTSTATEMANAGER_FILES", 5);
    public static final /* enum */ SFXMLVerifierPropertyView$OperationTypes VERIFY_PAPERDOLLITEM_FILES = new SFXMLVerifierPropertyView$OperationTypes("VERIFY_PAPERDOLLITEM_FILES", 6);
    public static final /* enum */ SFXMLVerifierPropertyView$OperationTypes FIND_SUPERFLUOUS_FILES = new SFXMLVerifierPropertyView$OperationTypes("FIND_SUPERFLUOUS_FILES", 7);
    public static final /* enum */ SFXMLVerifierPropertyView$OperationTypes CHANGE_RESOURCE_CONTENT = new SFXMLVerifierPropertyView$OperationTypes("CHANGE_RESOURCE_CONTENT", 8);
    private static final /* synthetic */ SFXMLVerifierPropertyView$OperationTypes[] bonr;

    public static SFXMLVerifierPropertyView$OperationTypes[] values() {
        return (SFXMLVerifierPropertyView$OperationTypes[])bonr.clone();
    }

    public static SFXMLVerifierPropertyView$OperationTypes valueOf(String string) {
        return Enum.valueOf(SFXMLVerifierPropertyView$OperationTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFXMLVerifierPropertyView$OperationTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFXMLVerifierPropertyView$OperationTypes getOperationType(String string) {
        SFXMLVerifierPropertyView$OperationTypes[] sFXMLVerifierPropertyView$OperationTypesArray = SFXMLVerifierPropertyView$OperationTypes.values();
        for (int i = 0; i < sFXMLVerifierPropertyView$OperationTypesArray.length; ++i) {
            if (!sFXMLVerifierPropertyView$OperationTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFXMLVerifierPropertyView$OperationTypesArray[i];
        }
        return null;
    }

    private static /* synthetic */ SFXMLVerifierPropertyView$OperationTypes[] ryh() {
        return new SFXMLVerifierPropertyView$OperationTypes[]{VERIFY_RESOURCE_FILES, VERIFY_SKILL_FILES, VERIFY_SKILL_TEST_FILES, VERIFY_MONSTER_INVENTORY_FILES, VERIFY_VENDOR_SHOP_INVENTORY_FILES, VERIFY_OBJECTSTATEMANAGER_FILES, VERIFY_PAPERDOLLITEM_FILES, FIND_SUPERFLUOUS_FILES, CHANGE_RESOURCE_CONTENT};
    }

    static {
        bonr = SFXMLVerifierPropertyView$OperationTypes.ryh();
    }
}


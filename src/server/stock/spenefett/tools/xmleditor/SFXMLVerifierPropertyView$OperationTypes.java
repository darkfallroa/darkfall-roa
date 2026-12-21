// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.tools.xmleditor;

public enum SFXMLVerifierPropertyView$OperationTypes {
    VERIFY_RESOURCE_FILES,
    VERIFY_SKILL_FILES,
    VERIFY_SKILL_TEST_FILES,
    VERIFY_MONSTER_INVENTORY_FILES,
    VERIFY_VENDOR_SHOP_INVENTORY_FILES,
    VERIFY_OBJECTSTATEMANAGER_FILES,
    VERIFY_PAPERDOLLITEM_FILES,
    FIND_SUPERFLUOUS_FILES,
    CHANGE_RESOURCE_CONTENT;


    public static SFXMLVerifierPropertyView$OperationTypes getOperationType(String string) {
        SFXMLVerifierPropertyView$OperationTypes[] sFXMLVerifierPropertyView$OperationTypesArray = SFXMLVerifierPropertyView$OperationTypes.values();
        for (int i2 = 0; i2 < sFXMLVerifierPropertyView$OperationTypesArray.length; ++i2) {
            if (!sFXMLVerifierPropertyView$OperationTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFXMLVerifierPropertyView$OperationTypesArray[i2];
        }
        return null;
    }
}


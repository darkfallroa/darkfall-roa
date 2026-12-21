// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.tools.crafting;

public enum SFFilterRule$AttributeConfigTypes {
    ALL_ATTRIBUTES,
    ONLY_REQUIRED_AND_PROTECTION_ATTRIBUTES,
    ONLY_REQUIRED_ATTRIBUTES;


    public static SFFilterRule$AttributeConfigTypes getAttributeConfigType(String string) {
        if (string == null) {
            dkh.c(5, "AttributeConfigTypes", "getAttributeConfigType() AttributeConfigName is null.");
            return null;
        }
        SFFilterRule$AttributeConfigTypes[] sFFilterRule$AttributeConfigTypesArray = SFFilterRule$AttributeConfigTypes.values();
        int n2 = sFFilterRule$AttributeConfigTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFFilterRule$AttributeConfigTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFFilterRule$AttributeConfigTypesArray[i2];
        }
        dkh.c(5, "AttributeConfigTypes", "getAttributeConfigType() AttributeConfigName '" + string + "' is invalid.");
        return null;
    }
}


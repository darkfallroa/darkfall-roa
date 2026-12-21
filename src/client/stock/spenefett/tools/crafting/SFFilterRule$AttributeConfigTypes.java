// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.tools.crafting;

public final class SFFilterRule$AttributeConfigTypes
extends Enum {
    public static final /* enum */ SFFilterRule$AttributeConfigTypes ALL_ATTRIBUTES = new SFFilterRule$AttributeConfigTypes("ALL_ATTRIBUTES", 0);
    public static final /* enum */ SFFilterRule$AttributeConfigTypes ONLY_REQUIRED_AND_PROTECTION_ATTRIBUTES = new SFFilterRule$AttributeConfigTypes("ONLY_REQUIRED_AND_PROTECTION_ATTRIBUTES", 1);
    public static final /* enum */ SFFilterRule$AttributeConfigTypes ONLY_REQUIRED_ATTRIBUTES = new SFFilterRule$AttributeConfigTypes("ONLY_REQUIRED_ATTRIBUTES", 2);
    private static final /* synthetic */ SFFilterRule$AttributeConfigTypes[] bnhv;

    public static SFFilterRule$AttributeConfigTypes[] values() {
        return (SFFilterRule$AttributeConfigTypes[])bnhv.clone();
    }

    public static SFFilterRule$AttributeConfigTypes valueOf(String string) {
        return Enum.valueOf(SFFilterRule$AttributeConfigTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFFilterRule$AttributeConfigTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFFilterRule$AttributeConfigTypes getAttributeConfigType(String string) {
        if (string == null) {
            nhv.aav(5, "AttributeConfigTypes", "getAttributeConfigType() AttributeConfigName is null.");
            return null;
        }
        SFFilterRule$AttributeConfigTypes[] sFFilterRule$AttributeConfigTypesArray = SFFilterRule$AttributeConfigTypes.values();
        int n = sFFilterRule$AttributeConfigTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFFilterRule$AttributeConfigTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFFilterRule$AttributeConfigTypesArray[i];
        }
        nhv.aav(5, "AttributeConfigTypes", "getAttributeConfigType() AttributeConfigName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFFilterRule$AttributeConfigTypes[] rqg() {
        return new SFFilterRule$AttributeConfigTypes[]{ALL_ATTRIBUTES, ONLY_REQUIRED_AND_PROTECTION_ATTRIBUTES, ONLY_REQUIRED_ATTRIBUTES};
    }

    static {
        bnhv = SFFilterRule$AttributeConfigTypes.rqg();
    }
}


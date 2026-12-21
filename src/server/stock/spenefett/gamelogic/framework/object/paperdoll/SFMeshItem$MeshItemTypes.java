// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

public enum SFMeshItem$MeshItemTypes {
    ATTACHED_MESHITEM,
    DUMMY_MESHITEM,
    SUBSET_MESHITEM;


    public static SFMeshItem$MeshItemTypes getMeshItemType(String string) {
        if (string == null) {
            return null;
        }
        SFMeshItem$MeshItemTypes[] sFMeshItem$MeshItemTypesArray = SFMeshItem$MeshItemTypes.values();
        int n2 = sFMeshItem$MeshItemTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFMeshItem$MeshItemTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFMeshItem$MeshItemTypesArray[i2];
        }
        return null;
    }
}


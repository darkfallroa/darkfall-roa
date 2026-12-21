// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.paperdoll;

public final class SFMeshItem$MeshItemTypes
extends Enum {
    public static final /* enum */ SFMeshItem$MeshItemTypes ATTACHED_MESHITEM = new SFMeshItem$MeshItemTypes("ATTACHED_MESHITEM", 0);
    public static final /* enum */ SFMeshItem$MeshItemTypes DUMMY_MESHITEM = new SFMeshItem$MeshItemTypes("DUMMY_MESHITEM", 1);
    public static final /* enum */ SFMeshItem$MeshItemTypes SUBSET_MESHITEM = new SFMeshItem$MeshItemTypes("SUBSET_MESHITEM", 2);
    private static final /* synthetic */ SFMeshItem$MeshItemTypes[] qof;

    public static SFMeshItem$MeshItemTypes[] values() {
        return (SFMeshItem$MeshItemTypes[])qof.clone();
    }

    public static SFMeshItem$MeshItemTypes valueOf(String string) {
        return Enum.valueOf(SFMeshItem$MeshItemTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMeshItem$MeshItemTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFMeshItem$MeshItemTypes getMeshItemType(String string) {
        if (string == null) {
            return null;
        }
        SFMeshItem$MeshItemTypes[] sFMeshItem$MeshItemTypesArray = SFMeshItem$MeshItemTypes.values();
        int n = sFMeshItem$MeshItemTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFMeshItem$MeshItemTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFMeshItem$MeshItemTypesArray[i];
        }
        return null;
    }

    private static /* synthetic */ SFMeshItem$MeshItemTypes[] grt() {
        return new SFMeshItem$MeshItemTypes[]{ATTACHED_MESHITEM, DUMMY_MESHITEM, SUBSET_MESHITEM};
    }

    static {
        qof = SFMeshItem$MeshItemTypes.grt();
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;

class ncg {
    static final /* synthetic */ int[] bomk;

    static {
        bomk = new int[SFMeshItem$MeshItemTypes.values().length];
        try {
            ncg.bomk[SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ncg.bomk[SFMeshItem$MeshItemTypes.DUMMY_MESHITEM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ncg.bomk[SFMeshItem$MeshItemTypes.SUBSET_MESHITEM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


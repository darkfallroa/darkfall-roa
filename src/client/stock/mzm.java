// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;

class mzm {
    static final /* synthetic */ int[] bofq;

    static {
        bofq = new int[SFMeshItem$MeshItemTypes.values().length];
        try {
            mzm.bofq[SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mzm.bofq[SFMeshItem$MeshItemTypes.DUMMY_MESHITEM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mzm.bofq[SFMeshItem$MeshItemTypes.SUBSET_MESHITEM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


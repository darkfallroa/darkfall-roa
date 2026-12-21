// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;

class mzc {
    static final /* synthetic */ int[] bofd;

    static {
        bofd = new int[SFMeshItem$MeshItemTypes.values().length];
        try {
            mzc.bofd[SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mzc.bofd[SFMeshItem$MeshItemTypes.DUMMY_MESHITEM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mzc.bofd[SFMeshItem$MeshItemTypes.SUBSET_MESHITEM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


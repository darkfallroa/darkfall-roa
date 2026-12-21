// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$ShaderParams;

class bpn {
    static final /* synthetic */ int[] aLU;
    static final /* synthetic */ int[] cKB;

    static {
        cKB = new int[SFPaperdollConstants$ShaderParams.values().length];
        try {
            bpn.cKB[SFPaperdollConstants$ShaderParams.DURABILITY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpn.cKB[SFPaperdollConstants$ShaderParams.HAIR_COLOR.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpn.cKB[SFPaperdollConstants$ShaderParams.PAIN_SKIN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpn.cKB[SFPaperdollConstants$ShaderParams.SKIN_COLOR.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aLU = new int[SFMeshItem$MeshItemTypes.values().length];
        try {
            bpn.aLU[SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpn.aLU[SFMeshItem$MeshItemTypes.DUMMY_MESHITEM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpn.aLU[SFMeshItem$MeshItemTypes.SUBSET_MESHITEM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


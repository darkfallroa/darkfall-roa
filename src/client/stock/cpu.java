// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$ShaderParams;

class cpu {
    static final /* synthetic */ int[] qrk;
    static final /* synthetic */ int[] qrl;

    static {
        qrl = new int[SFPaperdollConstants$ShaderParams.values().length];
        try {
            cpu.qrl[SFPaperdollConstants$ShaderParams.DURABILITY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cpu.qrl[SFPaperdollConstants$ShaderParams.HAIR_COLOR.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cpu.qrl[SFPaperdollConstants$ShaderParams.PAIN_SKIN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cpu.qrl[SFPaperdollConstants$ShaderParams.SKIN_COLOR.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        qrk = new int[SFMeshItem$MeshItemTypes.values().length];
        try {
            cpu.qrk[SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cpu.qrk[SFMeshItem$MeshItemTypes.DUMMY_MESHITEM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cpu.qrk[SFMeshItem$MeshItemTypes.SUBSET_MESHITEM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

class awl {
    static final /* synthetic */ int[] gzl;

    static {
        gzl = new int[SFStateObjectConstants$StateObjectTypes.values().length];
        try {
            awl.gzl[SFStateObjectConstants$StateObjectTypes.ANIMATED_FRAME_RELATION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awl.gzl[SFStateObjectConstants$StateObjectTypes.OBJECT_TO_OBJECT_RELATION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awl.gzl[SFStateObjectConstants$StateObjectTypes.RELATION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            awl.gzl[SFStateObjectConstants$StateObjectTypes.TITLE_COLLECTION.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


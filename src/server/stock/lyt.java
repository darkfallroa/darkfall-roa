// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

class lyt {
    static final /* synthetic */ int[] cxw;

    static {
        cxw = new int[SFStateObjectConstants$StateObjectTypes.values().length];
        try {
            lyt.cxw[SFStateObjectConstants$StateObjectTypes.ANIMATED_FRAME_RELATION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyt.cxw[SFStateObjectConstants$StateObjectTypes.OBJECT_TO_OBJECT_RELATION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyt.cxw[SFStateObjectConstants$StateObjectTypes.RELATION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lyt.cxw[SFStateObjectConstants$StateObjectTypes.TITLE_COLLECTION.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


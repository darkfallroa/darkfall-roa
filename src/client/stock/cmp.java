// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

class cmp {
    static final /* synthetic */ int[] qez;

    static {
        qez = new int[SFObjectStateConstants$OperationTypes.values().length];
        try {
            cmp.qez[SFObjectStateConstants$OperationTypes.HANDLE_OBJECT_STOPPED_MOVING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmp.qez[SFObjectStateConstants$OperationTypes.HANDLE_WATERCONTACTMODE_CHANGED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmp.qez[SFObjectStateConstants$OperationTypes.UPDATE_MAXCONTACTVELOCITY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


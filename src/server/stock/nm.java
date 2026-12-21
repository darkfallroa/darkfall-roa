// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

class nm {
    static final /* synthetic */ int[] ez;

    static {
        ez = new int[SFObjectStateConstants$OperationTypes.values().length];
        try {
            nm.ez[SFObjectStateConstants$OperationTypes.HANDLE_OBJECT_STOPPED_MOVING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nm.ez[SFObjectStateConstants$OperationTypes.HANDLE_WATERCONTACTMODE_CHANGED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nm.ez[SFObjectStateConstants$OperationTypes.UPDATE_MAXCONTACTVELOCITY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


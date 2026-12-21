// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

class hlx {
    static final /* synthetic */ int[] ez;

    static {
        ez = new int[SFObjectStateConstants$OperationTypes.values().length];
        try {
            hlx.ez[SFObjectStateConstants$OperationTypes.HANDLE_POSTUREMODE_CHANGED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlx.ez[SFObjectStateConstants$OperationTypes.UPDATE_MAXCONTACTVELOCITY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


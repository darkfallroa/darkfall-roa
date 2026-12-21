// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

class cns {
    static final /* synthetic */ int[] qgc;

    static {
        qgc = new int[SFObjectStateConstants$OperationTypes.values().length];
        try {
            cns.qgc[SFObjectStateConstants$OperationTypes.HANDLE_POSTUREMODE_CHANGED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cns.qgc[SFObjectStateConstants$OperationTypes.UPDATE_MAXCONTACTVELOCITY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


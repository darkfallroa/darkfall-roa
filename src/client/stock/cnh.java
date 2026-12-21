// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

class cnh {
    static final /* synthetic */ int[] qfj;

    static {
        qfj = new int[SFObjectStateConstants$OperationTypes.values().length];
        try {
            cnh.qfj[SFObjectStateConstants$OperationTypes.HANDLE_FLYINGMODE_CHANGED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cnh.qfj[SFObjectStateConstants$OperationTypes.HANDLE_LIFEMODE_CHANGED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


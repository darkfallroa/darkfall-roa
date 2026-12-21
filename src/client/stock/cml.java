// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

class cml {
    static final /* synthetic */ int[] qeq;

    static {
        qeq = new int[SFObjectStateConstants$OperationTypes.values().length];
        try {
            cml.qeq[SFObjectStateConstants$OperationTypes.HANDLE_FLYINGMODE_CHANGED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cml.qeq[SFObjectStateConstants$OperationTypes.HANDLE_LIFEMODE_CHANGED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


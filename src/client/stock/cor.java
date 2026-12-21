// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

class cor {
    static final /* synthetic */ int[] qma;

    static {
        qma = new int[SFObjectStateConstants$OperationTypes.values().length];
        try {
            cor.qma[SFObjectStateConstants$OperationTypes.HANDLE_OBJECT_STOPPED_MOVING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cor.qma[SFObjectStateConstants$OperationTypes.HANDLE_FLYINGMODE_CHANGED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cor.qma[SFObjectStateConstants$OperationTypes.HANDLE_LIFEMODE_CHANGED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cor.qma[SFObjectStateConstants$OperationTypes.HANDLE_WATERCONTACTMODE_CHANGED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cor.qma[SFObjectStateConstants$OperationTypes.UPDATE_MAXCONTACTVELOCITY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


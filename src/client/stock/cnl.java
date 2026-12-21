// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

class cnl {
    static final /* synthetic */ int[] qfs;

    static {
        qfs = new int[SFObjectStateConstants$OperationTypes.values().length];
        try {
            cnl.qfs[SFObjectStateConstants$OperationTypes.HANDLE_OBJECT_STOPPED_MOVING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cnl.qfs[SFObjectStateConstants$OperationTypes.HANDLE_FLYINGMODE_CHANGED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cnl.qfs[SFObjectStateConstants$OperationTypes.HANDLE_LEANINGMODE_CHANGED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cnl.qfs[SFObjectStateConstants$OperationTypes.HANDLE_LIFEMODE_CHANGED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cnl.qfs[SFObjectStateConstants$OperationTypes.HANDLE_POSTUREMODE_CHANGED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cnl.qfs[SFObjectStateConstants$OperationTypes.HANDLE_WEAPONMODE_CHANGED.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cnl.qfs[SFObjectStateConstants$OperationTypes.START_FLYING_ANIMATION.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cnl.qfs[SFObjectStateConstants$OperationTypes.STOP_CLIMBING.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cnl.qfs[SFObjectStateConstants$OperationTypes.STOP_CURRENT_MOVEMENTSKILL.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


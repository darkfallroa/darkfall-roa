// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

class coj {
    static final /* synthetic */ int[] qlj;

    static {
        qlj = new int[SFObjectStateConstants$OperationTypes.values().length];
        try {
            coj.qlj[SFObjectStateConstants$OperationTypes.HANDLE_LIFEMODE_CHANGED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            coj.qlj[SFObjectStateConstants$OperationTypes.HANDLE_WATERCONTACTMODE_CHANGED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            coj.qlj[SFObjectStateConstants$OperationTypes.NOTIFY_BOBBERMANAGER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


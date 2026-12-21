// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterActionType;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

class fye {
    static final /* synthetic */ int[] gZr;
    static final /* synthetic */ int[] TF;

    static {
        TF = new int[SFChatFilterPropertyType.values().length];
        try {
            fye.TF[SFChatFilterPropertyType.Boolean.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fye.TF[SFChatFilterPropertyType.Integer.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gZr = new int[SFChatFilterActionType.values().length];
        try {
            fye.gZr[SFChatFilterActionType.AddValue.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fye.gZr[SFChatFilterActionType.SetValue.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fye.gZr[SFChatFilterActionType.ClearValue.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fye.gZr[SFChatFilterActionType.RemoveValue.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fye.gZr[SFChatFilterActionType.ReplaceText.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fye.gZr[SFChatFilterActionType.CallTable.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


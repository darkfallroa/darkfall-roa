// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterActionType;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

class bku {
    static final /* synthetic */ int[] ksx;
    static final /* synthetic */ int[] ksy;

    static {
        ksy = new int[SFChatFilterPropertyType.values().length];
        try {
            bku.ksy[SFChatFilterPropertyType.Boolean.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bku.ksy[SFChatFilterPropertyType.Integer.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ksx = new int[SFChatFilterActionType.values().length];
        try {
            bku.ksx[SFChatFilterActionType.AddValue.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bku.ksx[SFChatFilterActionType.SetValue.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bku.ksx[SFChatFilterActionType.ClearValue.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bku.ksx[SFChatFilterActionType.RemoveValue.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bku.ksx[SFChatFilterActionType.ReplaceText.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bku.ksx[SFChatFilterActionType.CallTable.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

class akl {
    static final /* synthetic */ int[] TF;

    static {
        TF = new int[SFChatFilterPropertyType.values().length];
        try {
            akl.TF[SFChatFilterPropertyType.StringSet.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            akl.TF[SFChatFilterPropertyType.String.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

class vd {
    static final /* synthetic */ int[] TF;

    static {
        TF = new int[SFChatFilterPropertyType.values().length];
        try {
            vd.TF[SFChatFilterPropertyType.Boolean.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vd.TF[SFChatFilterPropertyType.Integer.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vd.TF[SFChatFilterPropertyType.String.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vd.TF[SFChatFilterPropertyType.StringSet.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


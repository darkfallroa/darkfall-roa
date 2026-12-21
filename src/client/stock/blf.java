// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

class blf {
    static final /* synthetic */ int[] kui;

    static {
        kui = new int[SFChatFilterPropertyType.values().length];
        try {
            blf.kui[SFChatFilterPropertyType.Boolean.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            blf.kui[SFChatFilterPropertyType.Integer.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            blf.kui[SFChatFilterPropertyType.String.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            blf.kui[SFChatFilterPropertyType.StringSet.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;

public class hyk {
    public static final /* synthetic */ int[] apda;

    static {
        apda = new int[SFChatHighlightLevel.values().length];
        try {
            hyk.apda[SFChatHighlightLevel.LEVEL_HIGH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hyk.apda[SFChatHighlightLevel.LEVEL_MEDIUM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hyk.apda[SFChatHighlightLevel.LEVEL_LOW.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hyk.apda[SFChatHighlightLevel.LEVEL_NONE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatTextModifier$Motion;
import spenefett.gamelogic.framework.object.chat.SFChatTextModifier$Size;

class qud {
    static final /* synthetic */ int[] cish;
    static final /* synthetic */ int[] cisi;

    static {
        cisi = new int[SFChatTextModifier$Motion.values().length];
        try {
            qud.cisi[SFChatTextModifier$Motion.WAVE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qud.cisi[SFChatTextModifier$Motion.SHAKE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qud.cisi[SFChatTextModifier$Motion.SCROLL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qud.cisi[SFChatTextModifier$Motion.SCROLL2.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cish = new int[SFChatTextModifier$Size.values().length];
        try {
            qud.cish[SFChatTextModifier$Size.BIG.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qud.cish[SFChatTextModifier$Size.SMALL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatCommand$SFChatCommandParameterType;
import spenefett.gamelogic.framework.object.chat.SFChatCommandManager$ParserState;

public class ewk {
    public static final /* synthetic */ int[] fFP;
    static final /* synthetic */ int[] fFQ;

    static {
        fFQ = new int[SFChatCommand$SFChatCommandParameterType.values().length];
        try {
            ewk.fFQ[SFChatCommand$SFChatCommandParameterType.STRING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewk.fFQ[SFChatCommand$SFChatCommandParameterType.SINGLE_STRING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewk.fFQ[SFChatCommand$SFChatCommandParameterType.BOOLEAN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewk.fFQ[SFChatCommand$SFChatCommandParameterType.DOUBLE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewk.fFQ[SFChatCommand$SFChatCommandParameterType.FLOAT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewk.fFQ[SFChatCommand$SFChatCommandParameterType.INTEGER.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fFP = new int[SFChatCommandManager$ParserState.values().length];
        try {
            ewk.fFP[SFChatCommandManager$ParserState.psWhitespace.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewk.fFP[SFChatCommandManager$ParserState.psSingleQuotedText.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewk.fFP[SFChatCommandManager$ParserState.psDoubleQuotedText.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ewk.fFP[SFChatCommandManager$ParserState.psText.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


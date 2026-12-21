// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.object.chat.SFChatCommandManager;

final class SFChatCommandManager$ParserState
extends Enum {
    public static final /* enum */ SFChatCommandManager$ParserState psWhitespace;
    public static final /* enum */ SFChatCommandManager$ParserState psSingleQuotedText;
    public static final /* enum */ SFChatCommandManager$ParserState psDoubleQuotedText;
    public static final /* enum */ SFChatCommandManager$ParserState psText;
    private static final /* synthetic */ SFChatCommandManager$ParserState[] jqx;
    static final /* synthetic */ boolean jqy;

    public static SFChatCommandManager$ParserState[] values() {
        return (SFChatCommandManager$ParserState[])jqx.clone();
    }

    public static SFChatCommandManager$ParserState valueOf(String string) {
        return Enum.valueOf(SFChatCommandManager$ParserState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatCommandManager$ParserState() {
        void var2_-1;
        void var1_-1;
    }

    public static SFChatCommandManager$ParserState effectiveNewParserState(SFChatCommandManager$ParserState sFChatCommandManager$ParserState, SFChatCommandManager$ParserState sFChatCommandManager$ParserState2) {
        switch (sFChatCommandManager$ParserState.ordinal()) {
            case 0: {
                return sFChatCommandManager$ParserState2;
            }
            case 3: {
                switch (sFChatCommandManager$ParserState2.ordinal()) {
                    case 0: {
                        return sFChatCommandManager$ParserState2;
                    }
                }
                return sFChatCommandManager$ParserState;
            }
            case 1: {
                switch (sFChatCommandManager$ParserState2.ordinal()) {
                    case 1: {
                        return psWhitespace;
                    }
                }
                return sFChatCommandManager$ParserState;
            }
            case 2: {
                switch (sFChatCommandManager$ParserState2.ordinal()) {
                    case 2: {
                        return psWhitespace;
                    }
                }
                return sFChatCommandManager$ParserState;
            }
        }
        if (!jqy) {
            throw new AssertionError();
        }
        return null;
    }

    public static boolean includeCharacter(SFChatCommandManager$ParserState sFChatCommandManager$ParserState, SFChatCommandManager$ParserState sFChatCommandManager$ParserState2) {
        switch (sFChatCommandManager$ParserState.ordinal()) {
            case 1: 
            case 2: {
                return sFChatCommandManager$ParserState2 != sFChatCommandManager$ParserState;
            }
        }
        return true;
    }

    public static SFChatCommandManager$ParserState indicatedStateForCharacter(char c) {
        switch (c) {
            case '\"': {
                return psDoubleQuotedText;
            }
            case '\'': {
                return psSingleQuotedText;
            }
        }
        if (Character.isWhitespace(c)) {
            return psWhitespace;
        }
        return psText;
    }

    public static boolean includeEmptyTokens(SFChatCommandManager$ParserState sFChatCommandManager$ParserState) {
        switch (sFChatCommandManager$ParserState.ordinal()) {
            case 1: 
            case 2: {
                return true;
            }
        }
        return false;
    }

    private static /* synthetic */ SFChatCommandManager$ParserState[] dsp() {
        return new SFChatCommandManager$ParserState[]{psWhitespace, psSingleQuotedText, psDoubleQuotedText, psText};
    }

    static {
        jqy = !SFChatCommandManager.class.desiredAssertionStatus();
        psWhitespace = new SFChatCommandManager$ParserState("psWhitespace", 0);
        psSingleQuotedText = new SFChatCommandManager$ParserState("psSingleQuotedText", 1);
        psDoubleQuotedText = new SFChatCommandManager$ParserState("psDoubleQuotedText", 2);
        psText = new SFChatCommandManager$ParserState("psText", 3);
        jqx = SFChatCommandManager$ParserState.dsp();
    }
}


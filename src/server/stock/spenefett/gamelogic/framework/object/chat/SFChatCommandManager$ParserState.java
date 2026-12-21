// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

public final class SFChatCommandManager$ParserState
extends Enum {
    public static final /* enum */ SFChatCommandManager$ParserState psWhitespace;
    public static final /* enum */ SFChatCommandManager$ParserState psSingleQuotedText;
    public static final /* enum */ SFChatCommandManager$ParserState psDoubleQuotedText;
    public static final /* enum */ SFChatCommandManager$ParserState psText;
    private static final /* synthetic */ SFChatCommandManager$ParserState[] gbX;
    static final /* synthetic */ boolean s;

    public static SFChatCommandManager$ParserState[] values() {
        return (SFChatCommandManager$ParserState[])gbX.clone();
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
        switch (sFChatCommandManager$ParserState) {
            case psWhitespace: {
                return sFChatCommandManager$ParserState2;
            }
            case psText: {
                switch (sFChatCommandManager$ParserState2) {
                    case psWhitespace: {
                        return sFChatCommandManager$ParserState2;
                    }
                }
                return sFChatCommandManager$ParserState;
            }
            case psSingleQuotedText: {
                switch (sFChatCommandManager$ParserState2) {
                    case psSingleQuotedText: {
                        return psWhitespace;
                    }
                }
                return sFChatCommandManager$ParserState;
            }
            case psDoubleQuotedText: {
                switch (sFChatCommandManager$ParserState2) {
                    case psDoubleQuotedText: {
                        return psWhitespace;
                    }
                }
                return sFChatCommandManager$ParserState;
            }
        }
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    public static boolean includeCharacter(SFChatCommandManager$ParserState sFChatCommandManager$ParserState, SFChatCommandManager$ParserState sFChatCommandManager$ParserState2) {
        switch (sFChatCommandManager$ParserState) {
            case psSingleQuotedText: 
            case psDoubleQuotedText: {
                return sFChatCommandManager$ParserState2 != sFChatCommandManager$ParserState;
            }
        }
        return true;
    }

    public static SFChatCommandManager$ParserState indicatedStateForCharacter(char c2) {
        switch (c2) {
            case '\"': {
                return psDoubleQuotedText;
            }
            case '\'': {
                return psSingleQuotedText;
            }
        }
        if (Character.isWhitespace(c2)) {
            return psWhitespace;
        }
        return psText;
    }

    public static boolean includeEmptyTokens(SFChatCommandManager$ParserState sFChatCommandManager$ParserState) {
        switch (sFChatCommandManager$ParserState) {
            case psSingleQuotedText: 
            case psDoubleQuotedText: {
                return true;
            }
        }
        return false;
    }

    static {
        s = !cfv.class.desiredAssertionStatus();
        psWhitespace = new SFChatCommandManager$ParserState("psWhitespace", 0);
        psSingleQuotedText = new SFChatCommandManager$ParserState("psSingleQuotedText", 1);
        psDoubleQuotedText = new SFChatCommandManager$ParserState("psDoubleQuotedText", 2);
        psText = new SFChatCommandManager$ParserState("psText", 3);
        gbX = new SFChatCommandManager$ParserState[]{psWhitespace, psSingleQuotedText, psDoubleQuotedText, psText};
    }
}


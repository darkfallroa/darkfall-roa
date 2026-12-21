// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.tools.logviewer;

final class SFLogfileViewSession$ParserStates
extends Enum {
    public static final /* enum */ SFLogfileViewSession$ParserStates NEW_TOKEN = new SFLogfileViewSession$ParserStates("NEW_TOKEN", 0);
    public static final /* enum */ SFLogfileViewSession$ParserStates PARSING_LOGLEVEL = new SFLogfileViewSession$ParserStates("PARSING_LOGLEVEL", 1);
    public static final /* enum */ SFLogfileViewSession$ParserStates PARSING_FACILITY = new SFLogfileViewSession$ParserStates("PARSING_FACILITY", 2);
    public static final /* enum */ SFLogfileViewSession$ParserStates PARSING_OUTSTRING = new SFLogfileViewSession$ParserStates("PARSING_OUTSTRING", 3);
    public static final /* enum */ SFLogfileViewSession$ParserStates PARSING_TIME = new SFLogfileViewSession$ParserStates("PARSING_TIME", 4);
    private static final /* synthetic */ SFLogfileViewSession$ParserStates[] bntj;

    public static SFLogfileViewSession$ParserStates[] values() {
        return (SFLogfileViewSession$ParserStates[])bntj.clone();
    }

    public static SFLogfileViewSession$ParserStates valueOf(String string) {
        return Enum.valueOf(SFLogfileViewSession$ParserStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFLogfileViewSession$ParserStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFLogfileViewSession$ParserStates[] rsy() {
        return new SFLogfileViewSession$ParserStates[]{NEW_TOKEN, PARSING_LOGLEVEL, PARSING_FACILITY, PARSING_OUTSTRING, PARSING_TIME};
    }

    static {
        bntj = SFLogfileViewSession$ParserStates.rsy();
    }
}


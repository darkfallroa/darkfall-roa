// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.tools.logviewer.SFLogfileViewSession$ParserStates;

class cve {
    static final /* synthetic */ int[] eaG;

    static {
        eaG = new int[SFLogfileViewSession$ParserStates.values().length];
        try {
            cve.eaG[SFLogfileViewSession$ParserStates.NEW_TOKEN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cve.eaG[SFLogfileViewSession$ParserStates.PARSING_LOGLEVEL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cve.eaG[SFLogfileViewSession$ParserStates.PARSING_FACILITY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cve.eaG[SFLogfileViewSession$ParserStates.PARSING_OUTSTRING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cve.eaG[SFLogfileViewSession$ParserStates.PARSING_TIME.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


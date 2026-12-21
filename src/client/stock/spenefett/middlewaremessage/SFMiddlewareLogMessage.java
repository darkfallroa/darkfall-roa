// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.middlewaremessage;

import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFVector3;

public class SFMiddlewareLogMessage
extends SFMiddlewareMessage {
    public int aol;
    public int dfe;
    public SFVector3 ajra;
    private int goz;
    private int biuq;
    public String biur;
    public String gnq;

    public SFMiddlewareLogMessage() {
        super(278);
    }

    public SFMiddlewareLogMessage$LogEventType qqo() {
        return SFMiddlewareLogMessage$LogEventType.VALUES[this.goz];
    }

    public void aaa(SFMiddlewareLogMessage$LogEventType sFMiddlewareLogMessage$LogEventType) {
        this.goz = sFMiddlewareLogMessage$LogEventType.ordinal();
    }

    public SFMiddlewareLogMessage$LogEventSubType qqp() {
        return SFMiddlewareLogMessage$LogEventSubType.VALUES[this.biuq];
    }

    public void aaa(SFMiddlewareLogMessage$LogEventSubType sFMiddlewareLogMessage$LogEventSubType) {
        this.biuq = sFMiddlewareLogMessage$LogEventSubType.ordinal();
        switch (sFMiddlewareLogMessage$LogEventSubType.ordinal()) {
            case 0: {
                break;
            }
            case 1: 
            case 2: {
                assert (this.qqo() == SFMiddlewareLogMessage$LogEventType.Connect);
                break;
            }
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 35: 
            case 36: {
                assert (this.qqo() == SFMiddlewareLogMessage$LogEventType.Chat);
                break;
            }
        }
    }
}


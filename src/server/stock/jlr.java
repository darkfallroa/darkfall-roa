// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFVector3;

public class jlr
extends SFMiddlewareMessage {
    public int gP;
    public int M;
    public SFVector3 ecX;
    private int aGI;
    private int jKc;
    public String jKd;
    public String bD;

    jlr() {
        super(278);
    }

    public SFMiddlewareLogMessage$LogEventType bSk() {
        return SFMiddlewareLogMessage$LogEventType.VALUES[this.aGI];
    }

    public void a(SFMiddlewareLogMessage$LogEventType sFMiddlewareLogMessage$LogEventType) {
        this.aGI = sFMiddlewareLogMessage$LogEventType.ordinal();
    }

    public SFMiddlewareLogMessage$LogEventSubType bSl() {
        return SFMiddlewareLogMessage$LogEventSubType.VALUES[this.jKc];
    }

    public void a(SFMiddlewareLogMessage$LogEventSubType sFMiddlewareLogMessage$LogEventSubType) {
        this.jKc = sFMiddlewareLogMessage$LogEventSubType.ordinal();
        switch (sFMiddlewareLogMessage$LogEventSubType) {
            case None: {
                break;
            }
            case Connect_Connect: 
            case Connect_Disconnect: {
                assert (this.bSk() == SFMiddlewareLogMessage$LogEventType.Connect);
                break;
            }
            case Chat_Global: 
            case Chat_Node: 
            case Chat_Area: 
            case Chat_User: 
            case Chat_Clan: 
            case Chat_ClanOfficers: 
            case Chat_Party: 
            case Chat_GM: 
            case Chat_MGM: 
            case Chat_Admin: {
                assert (this.bSk() == SFMiddlewareLogMessage$LogEventType.Chat);
                break;
            }
        }
    }
}


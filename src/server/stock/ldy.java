// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class ldy {
    public static final hbe[] kVF = new hbe[SFWebGateClanRequest.values().length];
    public static final hbe[] kVG;

    static {
        for (SFWebGateClanRequest enum_ : SFWebGateClanRequest.values()) {
            ldy.kVF[enum_.ordinal()] = new aaw(enum_);
        }
        kVG = new hbe[SFWebGateJournalRequest.values().length];
        for (Enum enum_ : SFWebGateJournalRequest.values()) {
            ldy.kVG[enum_.ordinal()] = new aaw(enum_);
        }
    }
}


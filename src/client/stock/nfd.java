// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class nfd {
    public static final nlg[] bsxx = new nlg[SFWebGateClanRequest.values().length];
    public static final nlg[] bsxy;

    static {
        for (SFWebGateClanRequest enum_ : SFWebGateClanRequest.values()) {
            nfd.bsxx[enum_.ordinal()] = new nlz(enum_);
        }
        bsxy = new nlg[SFWebGateJournalRequest.values().length];
        for (Enum enum_ : SFWebGateJournalRequest.values()) {
            nfd.bsxy[enum_.ordinal()] = new nlz(enum_);
        }
    }
}


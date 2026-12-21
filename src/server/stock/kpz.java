// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

class kpz {
    static final /* synthetic */ int[] gUl;

    static {
        gUl = new int[SFWebGateClanRequest.values().length];
        try {
            kpz.gUl[SFWebGateClanRequest.RostersRosterFightingMemberStatsHarvester.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kpz.gUl[SFWebGateClanRequest.RostersRosterGankingMemberStatsHarvester.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kpz.gUl[SFWebGateClanRequest.RostersRosterSupportMemberStatsHarvester.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


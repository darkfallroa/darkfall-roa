// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

class edv {
    static final /* synthetic */ int[] abvd;

    static {
        abvd = new int[SFWebGateClanRequest.values().length];
        try {
            edv.abvd[SFWebGateClanRequest.RostersRosterFightingMemberStatsHarvester.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            edv.abvd[SFWebGateClanRequest.RostersRosterGankingMemberStatsHarvester.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            edv.abvd[SFWebGateClanRequest.RostersRosterSupportMemberStatsHarvester.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


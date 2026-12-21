// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletStatusFilters;
import spenefett.gamelogic.framework.webgate.Filters$GankReviveFilters;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelFilters;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelTimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$PoliticFilters;
import spenefett.gamelogic.framework.webgate.Filters$QuestFilters;
import spenefett.gamelogic.framework.webgate.Filters$SourceClanFilters;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;

public class fsv {
    public static final /* synthetic */ int[] gRq;
    public static final /* synthetic */ int[] cQa;
    public static final /* synthetic */ int[] gRr;
    public static final /* synthetic */ int[] gRs;
    public static final /* synthetic */ int[] gRt;
    public static final /* synthetic */ int[] gRu;
    public static final /* synthetic */ int[] aJQ;
    public static final /* synthetic */ int[] gRv;
    public static final /* synthetic */ int[] aFc;
    public static final /* synthetic */ int[] gRw;
    public static final /* synthetic */ int[] gRx;

    static {
        gRx = new int[Filters$SourceClanFilters.values().length];
        try {
            fsv.gRx[Filters$SourceClanFilters.OurStanding.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRx[Filters$SourceClanFilters.TheirStanding.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gRw = new int[Filters$PoliticFilters.values().length];
        try {
            fsv.gRw[Filters$PoliticFilters.ALLIED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRw[Filters$PoliticFilters.ENEMY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRw[Filters$PoliticFilters.FRIEND.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRw[Filters$PoliticFilters.NEUTRAL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRw[Filters$PoliticFilters.PEACE_TREATIES.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRw[Filters$PoliticFilters.WARY.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aFc = new int[Filters$QuestFilters.values().length];
        try {
            fsv.aFc[Filters$QuestFilters.Active.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.aFc[Filters$QuestFilters.Solved.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gRv = new int[Filters$GankReviveFilters.values().length];
        try {
            fsv.gRv[Filters$GankReviveFilters.FromMe.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRv[Filters$GankReviveFilters.ToMe.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aJQ = new int[Filters$CityHamletStatusFilters.values().length];
        try {
            fsv.aJQ[Filters$CityHamletStatusFilters.TakenOver.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.aJQ[Filters$CityHamletStatusFilters.Lost.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.aJQ[Filters$CityHamletStatusFilters.All.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gRu = new int[Filters$ChallengeStatusFilters.values().length];
        try {
            fsv.gRu[Filters$ChallengeStatusFilters.Active.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRu[Filters$ChallengeStatusFilters.Won.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRu[Filters$ChallengeStatusFilters.Lost.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRu[Filters$ChallengeStatusFilters.TimeOut.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRu[Filters$ChallengeStatusFilters.PeaceTreaty.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRu[Filters$ChallengeStatusFilters.All.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gRt = new int[Filters$NewsReelFilters.values().length];
        try {
            fsv.gRt[Filters$NewsReelFilters.Binding.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRt[Filters$NewsReelFilters.InOut.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRt[Filters$NewsReelFilters.LoginLogout.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRt[Filters$NewsReelFilters.Politics.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRt[Filters$NewsReelFilters.PromotionDemotion.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRt[Filters$NewsReelFilters.Structures.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRt[Filters$NewsReelFilters.Resources.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRt[Filters$NewsReelFilters.Workstations.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRt[Filters$NewsReelFilters.JoinLeft.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRt[Filters$NewsReelFilters.Misc.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRt[Filters$NewsReelFilters.ControlPoints.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRt[Filters$NewsReelFilters.Fortresses.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gRs = new int[Filters$VaultSourceFilters.values().length];
        try {
            fsv.gRs[Filters$VaultSourceFilters.Fortresses.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRs[Filters$VaultSourceFilters.Stations.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRs[Filters$VaultSourceFilters.Villages.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRs[Filters$VaultSourceFilters.Wars.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRs[Filters$VaultSourceFilters.Players.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRs[Filters$VaultSourceFilters.Challenges.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gRr = new int[Filters$VaultTypeFilters.values().length];
        try {
            fsv.gRr[Filters$VaultTypeFilters.Contributed.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRr[Filters$VaultTypeFilters.WithDrawn.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cQa = new int[Filters$TimeFilters.values().length];
        try {
            fsv.cQa[Filters$TimeFilters.AllTime.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.cQa[Filters$TimeFilters.Day.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.cQa[Filters$TimeFilters.Month.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.cQa[Filters$TimeFilters.Week.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gRq = new int[Filters$NewsReelTimeFilters.values().length];
        try {
            fsv.gRq[Filters$NewsReelTimeFilters.ONE_DAY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRq[Filters$NewsReelTimeFilters.THREE_DAYS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsv.gRq[Filters$NewsReelTimeFilters.MAXIMUM_DAYS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


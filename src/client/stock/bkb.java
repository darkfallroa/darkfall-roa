// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.party.SFPartyQuestOfferResults;

public class bkb {
    public static final /* synthetic */ int[] kfk;

    static {
        kfk = new int[SFPartyQuestOfferResults.values().length];
        try {
            bkb.kfk[SFPartyQuestOfferResults.PARTY_IS_NOT_CREATED_YET.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkb.kfk[SFPartyQuestOfferResults.YOU_ARE_NOT_A_MEMBER_IN_A_PARTY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkb.kfk[SFPartyQuestOfferResults.YOU_DO_NOT_HAVE_ACTIVE_QUESTS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bkb.kfk[SFPartyQuestOfferResults.INVALID_QUEST_NAME.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


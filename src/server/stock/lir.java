// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;

class lir {
    static final /* synthetic */ int[] gUi;

    static {
        gUi = new int[SFClanPoliticsTypes.values().length];
        try {
            lir.gUi[SFClanPoliticsTypes.ALLIED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lir.gUi[SFClanPoliticsTypes.ENEMY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lir.gUi[SFClanPoliticsTypes.PEACE_TREATY_ACCEPT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lir.gUi[SFClanPoliticsTypes.PEACE_TREATY_CANCEL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lir.gUi[SFClanPoliticsTypes.PEACE_TREATY_OFFER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lir.gUi[SFClanPoliticsTypes.PEACE_TREATY_REJECT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


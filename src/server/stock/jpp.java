// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;

public class jpp {
    public static final /* synthetic */ int[] gUi;

    static {
        gUi = new int[SFClanPoliticsTypes.values().length];
        try {
            jpp.gUi[SFClanPoliticsTypes.ALLIED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpp.gUi[SFClanPoliticsTypes.ENEMY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpp.gUi[SFClanPoliticsTypes.FRIEND.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpp.gUi[SFClanPoliticsTypes.NEUTRAL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpp.gUi[SFClanPoliticsTypes.WARY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


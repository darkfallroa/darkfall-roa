// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.applicationmanager.SFPlayerApplicationCheckResult;

class kx {
    static final /* synthetic */ int[] rb;

    static {
        rb = new int[SFPlayerApplicationCheckResult.values().length];
        try {
            kx.rb[SFPlayerApplicationCheckResult.SYSTEM_NOT_READY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kx.rb[SFPlayerApplicationCheckResult.PLAYER_HAS_ANOTHER_ACTIVE_CHECK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kx.rb[SFPlayerApplicationCheckResult.CLAN_DOES_NOT_ACCEPT_APPLICATIONS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kx.rb[SFPlayerApplicationCheckResult.PLAYER_IS_BANNED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kx.rb[SFPlayerApplicationCheckResult.PLAYER_IN_KOS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kx.rb[SFPlayerApplicationCheckResult.PLAYER_RACE_NOT_ALLOWED.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kx.rb[SFPlayerApplicationCheckResult.PLAYER_ALIGNMENT_TOO_LOW.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kx.rb[SFPlayerApplicationCheckResult.PLAYER_ALIGNMENT_TOO_HIGH.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kx.rb[SFPlayerApplicationCheckResult.PLAYER_ALREADY_A_MEMBER.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanBoardOperation;
import spenefett.gamelogic.framework.object.clan.SFClanForumType;

public class bnq {
    public static final /* synthetic */ int[] lgw;
    public static final /* synthetic */ int[] lgx;

    static {
        lgx = new int[SFClanForumType.values().length];
        try {
            bnq.lgx[SFClanForumType.PublicForum.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnq.lgx[SFClanForumType.PrivateForum.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnq.lgx[SFClanForumType.ManagementForum.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        lgw = new int[SFClanBoardOperation.values().length];
        try {
            bnq.lgw[SFClanBoardOperation.View.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnq.lgw[SFClanBoardOperation.Post.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnq.lgw[SFClanBoardOperation.Moderate.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnq.lgw[SFClanBoardOperation.ViewCalendar.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnq.lgw[SFClanBoardOperation.PostCalendar.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnq.lgw[SFClanBoardOperation.ModerateCalendar.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnq.lgw[SFClanBoardOperation.ViewAnnouncements.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnq.lgw[SFClanBoardOperation.PostAnnouncements.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bnq.lgw[SFClanBoardOperation.ModerateAnnouncements.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


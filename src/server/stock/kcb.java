// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanBoardOperation;
import spenefett.gamelogic.framework.object.clan.SFClanForumType;

public class kcb {
    public static final /* synthetic */ int[] jZg;
    public static final /* synthetic */ int[] jZh;

    static {
        jZh = new int[SFClanForumType.values().length];
        try {
            kcb.jZh[SFClanForumType.PublicForum.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kcb.jZh[SFClanForumType.PrivateForum.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kcb.jZh[SFClanForumType.ManagementForum.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        jZg = new int[SFClanBoardOperation.values().length];
        try {
            kcb.jZg[SFClanBoardOperation.View.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kcb.jZg[SFClanBoardOperation.Post.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kcb.jZg[SFClanBoardOperation.Moderate.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kcb.jZg[SFClanBoardOperation.ViewCalendar.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kcb.jZg[SFClanBoardOperation.PostCalendar.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kcb.jZg[SFClanBoardOperation.ModerateCalendar.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kcb.jZg[SFClanBoardOperation.ViewAnnouncements.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kcb.jZg[SFClanBoardOperation.PostAnnouncements.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kcb.jZg[SFClanBoardOperation.ModerateAnnouncements.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFClanBoardOperation
extends Enum {
    public static final /* enum */ SFClanBoardOperation View = new SFClanBoardOperation("View", 0);
    public static final /* enum */ SFClanBoardOperation Post = new SFClanBoardOperation("Post", 1);
    public static final /* enum */ SFClanBoardOperation Moderate = new SFClanBoardOperation("Moderate", 2);
    public static final /* enum */ SFClanBoardOperation ViewCalendar = new SFClanBoardOperation("ViewCalendar", 3);
    public static final /* enum */ SFClanBoardOperation PostCalendar = new SFClanBoardOperation("PostCalendar", 4);
    public static final /* enum */ SFClanBoardOperation ModerateCalendar = new SFClanBoardOperation("ModerateCalendar", 5);
    public static final /* enum */ SFClanBoardOperation ViewAnnouncements = new SFClanBoardOperation("ViewAnnouncements", 6);
    public static final /* enum */ SFClanBoardOperation PostAnnouncements = new SFClanBoardOperation("PostAnnouncements", 7);
    public static final /* enum */ SFClanBoardOperation ModerateAnnouncements = new SFClanBoardOperation("ModerateAnnouncements", 8);
    private static final /* synthetic */ SFClanBoardOperation[] lgy;

    public static SFClanBoardOperation[] values() {
        return (SFClanBoardOperation[])lgy.clone();
    }

    public static SFClanBoardOperation valueOf(String string) {
        return Enum.valueOf(SFClanBoardOperation.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanBoardOperation() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClanBoardOperation[] ege() {
        return new SFClanBoardOperation[]{View, Post, Moderate, ViewCalendar, PostCalendar, ModerateCalendar, ViewAnnouncements, PostAnnouncements, ModerateAnnouncements};
    }

    static {
        lgy = SFClanBoardOperation.ege();
    }
}


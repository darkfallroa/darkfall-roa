// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

import spenefett.gamelogic.framework.object.clan.SFClanBoardOperation;
import spenefett.gamelogic.framework.object.clan.SFClanCalendarType;
import spenefett.gamelogic.framework.object.clan.SFClanForumType;

public final class SFClanBoardMetaAccessLevel
extends Enum {
    public static final /* enum */ SFClanBoardMetaAccessLevel Junior = new SFClanBoardMetaAccessLevel("Junior", 0);
    public static final /* enum */ SFClanBoardMetaAccessLevel Senior = new SFClanBoardMetaAccessLevel("Senior", 1);
    public static final /* enum */ SFClanBoardMetaAccessLevel Management = new SFClanBoardMetaAccessLevel("Management", 2);
    private static final /* synthetic */ SFClanBoardMetaAccessLevel[] lgu;

    public static SFClanBoardMetaAccessLevel[] values() {
        return (SFClanBoardMetaAccessLevel[])lgu.clone();
    }

    public static SFClanBoardMetaAccessLevel valueOf(String string) {
        return Enum.valueOf(SFClanBoardMetaAccessLevel.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanBoardMetaAccessLevel() {
        void var2_-1;
        void var1_-1;
    }

    public boolean hasCalendarAccess(SFClanCalendarType sFClanCalendarType, SFClanBoardOperation sFClanBoardOperation) {
        return true;
    }

    public boolean hasBoardAccess(SFClanForumType sFClanForumType, SFClanBoardOperation sFClanBoardOperation) {
        int n = this.ordinal();
        switch (sFClanForumType) {
            case PublicForum: {
                switch (sFClanBoardOperation) {
                    case View: 
                    case Post: {
                        return true;
                    }
                    case Moderate: {
                        return n > Senior.ordinal();
                    }
                    case ViewCalendar: {
                        return true;
                    }
                    case PostCalendar: {
                        return n > Junior.ordinal();
                    }
                    case ModerateCalendar: {
                        return n > Senior.ordinal();
                    }
                    case ViewAnnouncements: {
                        return true;
                    }
                    case PostAnnouncements: {
                        return n > Senior.ordinal();
                    }
                    case ModerateAnnouncements: {
                        return n > Senior.ordinal();
                    }
                }
                assert (false) : "Unknown operation!";
                return false;
            }
            case PrivateForum: {
                switch (sFClanBoardOperation) {
                    case View: 
                    case Post: {
                        return n >= Junior.ordinal();
                    }
                    case Moderate: {
                        return n > Senior.ordinal();
                    }
                    case ViewCalendar: {
                        return n >= Junior.ordinal();
                    }
                    case PostCalendar: {
                        return n > Junior.ordinal();
                    }
                    case ModerateCalendar: {
                        return n > Senior.ordinal();
                    }
                    case ViewAnnouncements: {
                        return n >= Junior.ordinal();
                    }
                    case PostAnnouncements: {
                        return n > Junior.ordinal();
                    }
                    case ModerateAnnouncements: {
                        return n > Senior.ordinal();
                    }
                }
                assert (false) : "Unknown operation!";
                return false;
            }
            case ManagementForum: {
                switch (sFClanBoardOperation) {
                    case View: 
                    case Post: {
                        return n > Junior.ordinal();
                    }
                    case Moderate: {
                        return n > Senior.ordinal();
                    }
                    case ViewCalendar: {
                        return n > Junior.ordinal();
                    }
                    case PostCalendar: {
                        return n > Junior.ordinal();
                    }
                    case ModerateCalendar: {
                        return n > Senior.ordinal();
                    }
                    case ViewAnnouncements: {
                        return n > Junior.ordinal();
                    }
                    case PostAnnouncements: {
                        return n > Junior.ordinal();
                    }
                    case ModerateAnnouncements: {
                        return n > Senior.ordinal();
                    }
                }
                assert (false) : "Unknown operation!";
                return false;
            }
        }
        assert (false) : "Unknown Forum!";
        return false;
    }

    private static /* synthetic */ SFClanBoardMetaAccessLevel[] egd() {
        return new SFClanBoardMetaAccessLevel[]{Junior, Senior, Management};
    }

    static {
        lgu = SFClanBoardMetaAccessLevel.egd();
    }
}


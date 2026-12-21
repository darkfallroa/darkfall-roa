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
    private static final /* synthetic */ SFClanBoardMetaAccessLevel[] egc;

    public static SFClanBoardMetaAccessLevel[] values() {
        return (SFClanBoardMetaAccessLevel[])egc.clone();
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
        int n2 = this.ordinal();
        switch (sFClanForumType) {
            case PublicForum: {
                switch (sFClanBoardOperation) {
                    case View: 
                    case Post: {
                        return true;
                    }
                    case Moderate: {
                        return n2 > Senior.ordinal();
                    }
                    case ViewCalendar: {
                        return true;
                    }
                    case PostCalendar: {
                        return n2 > Junior.ordinal();
                    }
                    case ModerateCalendar: {
                        return n2 > Senior.ordinal();
                    }
                    case ViewAnnouncements: {
                        return true;
                    }
                    case PostAnnouncements: {
                        return n2 > Senior.ordinal();
                    }
                    case ModerateAnnouncements: {
                        return n2 > Senior.ordinal();
                    }
                }
                assert (false) : "Unknown operation!";
                return false;
            }
            case PrivateForum: {
                switch (sFClanBoardOperation) {
                    case View: 
                    case Post: {
                        return n2 >= Junior.ordinal();
                    }
                    case Moderate: {
                        return n2 > Senior.ordinal();
                    }
                    case ViewCalendar: {
                        return n2 >= Junior.ordinal();
                    }
                    case PostCalendar: {
                        return n2 > Junior.ordinal();
                    }
                    case ModerateCalendar: {
                        return n2 > Senior.ordinal();
                    }
                    case ViewAnnouncements: {
                        return n2 >= Junior.ordinal();
                    }
                    case PostAnnouncements: {
                        return n2 > Junior.ordinal();
                    }
                    case ModerateAnnouncements: {
                        return n2 > Senior.ordinal();
                    }
                }
                assert (false) : "Unknown operation!";
                return false;
            }
            case ManagementForum: {
                switch (sFClanBoardOperation) {
                    case View: 
                    case Post: {
                        return n2 > Junior.ordinal();
                    }
                    case Moderate: {
                        return n2 > Senior.ordinal();
                    }
                    case ViewCalendar: {
                        return n2 > Junior.ordinal();
                    }
                    case PostCalendar: {
                        return n2 > Junior.ordinal();
                    }
                    case ModerateCalendar: {
                        return n2 > Senior.ordinal();
                    }
                    case ViewAnnouncements: {
                        return n2 > Junior.ordinal();
                    }
                    case PostAnnouncements: {
                        return n2 > Junior.ordinal();
                    }
                    case ModerateAnnouncements: {
                        return n2 > Senior.ordinal();
                    }
                }
                assert (false) : "Unknown operation!";
                return false;
            }
        }
        assert (false) : "Unknown Forum!";
        return false;
    }

    static {
        egc = new SFClanBoardMetaAccessLevel[]{Junior, Senior, Management};
    }
}


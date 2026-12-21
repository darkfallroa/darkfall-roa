// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

import java.util.ArrayList;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public enum Filters$NewsReelFilters {
    Binding,
    InOut,
    LoginLogout,
    Politics,
    PromotionDemotion,
    Structures,
    Resources,
    Workstations,
    JoinLeft,
    ControlPoints,
    Fortresses,
    Misc;

    private static final Filters$NewsReelFilters[] eHi;

    public static final int getValueCount() {
        return eHi.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$NewsReelFilters.getValueCount();
    }

    public static final Filters$NewsReelFilters getValueByOrdinal(int n2) {
        if (Filters$NewsReelFilters.isValidOrdinal(n2)) {
            return eHi[n2];
        }
        return Misc;
    }

    public boolean isDefault() {
        return this == Misc;
    }

    public String getName() {
        switch (this) {
            case Binding: {
                return "Binds";
            }
            case InOut: {
                return "Proximity";
            }
            case LoginLogout: {
                return "Connections";
            }
            case Politics: {
                return "Politics";
            }
            case PromotionDemotion: {
                return "Ranks";
            }
            case Structures: {
                return "Structures";
            }
            case Resources: {
                return "Resources";
            }
            case Workstations: {
                return "WorkStations";
            }
            case JoinLeft: {
                return "Members";
            }
            case Misc: {
                return "Misc";
            }
            case ControlPoints: {
                return "Control Points";
            }
            case Fortresses: {
                return "Fortresses";
            }
        }
        return "Misc";
    }

    public String getTootip() {
        switch (this) {
            case Binding: {
                return "Changes to binds on clanstones.";
            }
            case InOut: {
                return "People entering/leaving the towns and hamlets.";
            }
            case LoginLogout: {
                return " logins/logouts.";
            }
            case Politics: {
                return "Political changes.";
            }
            case PromotionDemotion: {
                return "Changes to ranks within the clan.";
            }
            case Structures: {
                return "New buildings/buildings damaged.";
            }
            case Resources: {
                return "Harvesting of resources in towns/hamlets.";
            }
            case Workstations: {
                return "Use of crafting stations in hamlets.";
            }
            case JoinLeft: {
                return "New members joining/members leaving the clan.";
            }
            case ControlPoints: {
                return "Control points related events.";
            }
            case Fortresses: {
                return "Fortresses related events.";
            }
            case Misc: {
                return "Every other event not listed here.";
            }
        }
        return "Every other event not listed here.";
    }

    public static int[] getDefaultValues() {
        int[] nArray = new int[eHi.length - 1];
        for (int i2 = 0; i2 < eHi.length; ++i2) {
            if (eHi[i2] == Misc) continue;
            nArray[i2] = eHi[i2].ordinal();
        }
        return nArray;
    }

    public static String getDefaultList(int[] nArray) {
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (Filters$NewsReelFilters.getValueByOrdinal(nArray[i2]) == Misc) continue;
            arrayList.add(Filters$NewsReelFilters.getValueByOrdinal(nArray[i2]));
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (!arrayList.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); ++i3) {
                stringBuffer.append(((Filters$NewsReelFilters)((Object)arrayList.get(i3))).getEventNotificationType());
                if (i3 + 1 >= arrayList.size()) continue;
                stringBuffer.append(",");
            }
        }
        return " And EventType In (" + stringBuffer.toString() + ") ";
    }

    public static String getEventsList(Filters$NewsReelFilters[] filters$NewsReelFiltersArray) {
        if (filters$NewsReelFiltersArray == null || filters$NewsReelFiltersArray.length == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Filters$NewsReelFilters filters$NewsReelFilters : filters$NewsReelFiltersArray) {
            stringBuffer.append(filters$NewsReelFilters.getEventNotificationType() + ",");
        }
        if (stringBuffer.toString().endsWith(",")) {
            stringBuffer = new StringBuffer(stringBuffer.substring(0, stringBuffer.lastIndexOf(",")));
        }
        return " And EventType In (" + stringBuffer.toString() + ")";
    }

    public String getEventNotificationType() {
        switch (this) {
            case PromotionDemotion: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_DEMOTED.ordinal();
            }
            case Binding: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_PLAYER_BOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_PLAYER_UNBOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_BOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_UNBOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_BOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_UNBOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_NOCLAN_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_NOCLAN_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDLIST_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDLIST_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PLAYERBINDLIST_REMOVED_BECAUSE_OF_CLAN_JOIN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED_FROM_BINDSTONE.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDSTONE_KICKED.ordinal();
            }
            case InOut: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLAN_PLAYER_ENTERED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLAN_PLAYER_LEFT.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_WARHULK_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_WARHULK_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_MOUNT_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_MOUNT_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_SHIP_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_SHIP_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STATIONARY_CANNON_ENTERED.ordinal();
            }
            case LoginLogout: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLANMEMBER_ONLINE.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLANMEMBER_OFFLINE.ordinal();
            }
            case Politics: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_OFFERED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_CANCELLED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_REJECTED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_OFFERED_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_CANCELLED_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_REJECTED_OTHERCLAN.ordinal();
            }
            case Structures: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_CREATED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DESTROYED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_UPGRADED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DOWNGRADED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DISABLED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_ENABLED.ordinal();
            }
            case Resources: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_RESOURCE_SPAWN_USED_BY_MEMBER.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_RESOURCE_SPAWN_USED_BY_NONMEMBER.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_RESOURCE_SPAWN_USED_BY_NONMEMBER_CLANLESS.ordinal();
            }
            case Workstations: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_WORKSTATION_USED_BY_MEMBER.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_WORKSTATION_USED_BY_NONMEMBER.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_WORKSTATION_USED_BY_NONMEMBER_CLANLESS.ordinal();
            }
            case JoinLeft: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_JOINED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_INVITATION_ACCEPTED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_LEFT.ordinal();
            }
            case ControlPoints: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_CAPTURED_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_RE_CAPTURED_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_LOST_TO_OTHER_CLAN_CLAN.ordinal();
            }
            case Fortresses: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_RE_CAPTURED_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_LOST_TO_OTHER_CLAN_CLAN.ordinal();
            }
            case Misc: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_PLAYER_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_NOCLAN_PLAYER_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_PLAYER_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_NONCLAN_PLAYER_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_KOSLIST_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_KOSLIST_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_KOSLIST_REMOVED_BECAUSE_OF_CLAN_JOIN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_GUARDTOWER_KOS_POLICY_CHANGED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_APPLICATION_REJECTED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED_PERSONAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED_NOCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED_PERSONAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED_NOCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED_PERSONAL.ordinal();
            }
        }
        return "";
    }

    static {
        eHi = (Filters$NewsReelFilters[])Filters$NewsReelFilters.class.getEnumConstants();
    }
}


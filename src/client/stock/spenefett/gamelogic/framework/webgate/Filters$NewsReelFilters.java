// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public final class Filters$NewsReelFilters
extends Enum {
    public static final /* enum */ Filters$NewsReelFilters Binding = new Filters$NewsReelFilters("Binding", 0);
    public static final /* enum */ Filters$NewsReelFilters InOut = new Filters$NewsReelFilters("InOut", 1);
    public static final /* enum */ Filters$NewsReelFilters LoginLogout = new Filters$NewsReelFilters("LoginLogout", 2);
    public static final /* enum */ Filters$NewsReelFilters Politics = new Filters$NewsReelFilters("Politics", 3);
    public static final /* enum */ Filters$NewsReelFilters PromotionDemotion = new Filters$NewsReelFilters("PromotionDemotion", 4);
    public static final /* enum */ Filters$NewsReelFilters Structures = new Filters$NewsReelFilters("Structures", 5);
    public static final /* enum */ Filters$NewsReelFilters Resources = new Filters$NewsReelFilters("Resources", 6);
    public static final /* enum */ Filters$NewsReelFilters Workstations = new Filters$NewsReelFilters("Workstations", 7);
    public static final /* enum */ Filters$NewsReelFilters JoinLeft = new Filters$NewsReelFilters("JoinLeft", 8);
    public static final /* enum */ Filters$NewsReelFilters ControlPoints = new Filters$NewsReelFilters("ControlPoints", 9);
    public static final /* enum */ Filters$NewsReelFilters Fortresses = new Filters$NewsReelFilters("Fortresses", 10);
    public static final /* enum */ Filters$NewsReelFilters Villages = new Filters$NewsReelFilters("Villages", 11);
    public static final /* enum */ Filters$NewsReelFilters Misc = new Filters$NewsReelFilters("Misc", 12);
    private static final Filters$NewsReelFilters[] abcj;
    private static Map azgx;
    private static final /* synthetic */ Filters$NewsReelFilters[] abck;

    public static Filters$NewsReelFilters[] values() {
        return (Filters$NewsReelFilters[])abck.clone();
    }

    public static Filters$NewsReelFilters valueOf(String string) {
        return Enum.valueOf(Filters$NewsReelFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$NewsReelFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abcj.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$NewsReelFilters.getValueCount();
    }

    public static final Filters$NewsReelFilters getValueByOrdinal(int n) {
        if (Filters$NewsReelFilters.isValidOrdinal(n)) {
            return abcj[n];
        }
        return Misc;
    }

    public boolean isDefault() {
        return this == Misc;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 0: {
                return "Binds";
            }
            case 1: {
                return "Proximity";
            }
            case 2: {
                return "Connections";
            }
            case 3: {
                return "Politics";
            }
            case 4: {
                return "Ranks";
            }
            case 5: {
                return "Structures";
            }
            case 6: {
                return "Resources";
            }
            case 7: {
                return "WorkStations";
            }
            case 8: {
                return "Members";
            }
            case 12: {
                return "Misc";
            }
            case 9: {
                return "Control Points";
            }
            case 10: {
                return "Fortresses";
            }
            case 11: {
                return "Villages";
            }
        }
        return "Misc";
    }

    public nlg getUtterance() {
        switch (this.ordinal()) {
            case 0: {
                return nfb.bsav;
            }
            case 1: {
                return nfb.bsaw;
            }
            case 2: {
                return nfb.bsax;
            }
            case 3: {
                return nfb.bsay;
            }
            case 4: {
                return nfb.bsaz;
            }
            case 5: {
                return nfb.bsba;
            }
            case 6: {
                return nfb.bsbb;
            }
            case 7: {
                return nfb.bsbc;
            }
            case 8: {
                return nfb.bsbd;
            }
            case 12: {
                return nfb.bsbe;
            }
            case 9: {
                return nfb.bsbf;
            }
            case 10: {
                return nfb.bsbg;
            }
            case 11: {
                return nfb.bsbh;
            }
        }
        return nfb.bsbe;
    }

    public String getTootip() {
        switch (this.ordinal()) {
            case 0: {
                return "Changes to binds on clanstones.";
            }
            case 1: {
                return "People entering/leaving the towns and hamlets.";
            }
            case 2: {
                return " logins/logouts.";
            }
            case 3: {
                return "Political changes.";
            }
            case 4: {
                return "Changes to ranks within the clan.";
            }
            case 5: {
                return "New buildings/buildings damaged.";
            }
            case 6: {
                return "Harvesting of resources in towns/hamlets.";
            }
            case 7: {
                return "Use of crafting stations in hamlets.";
            }
            case 8: {
                return "New members joining/members leaving the clan.";
            }
            case 9: {
                return "Control points related events.";
            }
            case 10: {
                return "Fortresses related events.";
            }
            case 11: {
                return "Village control point related events.";
            }
            case 12: {
                return "Every other event not listed here.";
            }
        }
        return "Every other event not listed here.";
    }

    public static int[] getDefaultValues() {
        int[] nArray = new int[abcj.length - 1];
        for (int i = 0; i < abcj.length; ++i) {
            if (abcj[i] == Misc) continue;
            nArray[i] = abcj[i].ordinal();
        }
        return nArray;
    }

    public static String getDefaultList(int[] nArray) {
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < nArray.length; ++i) {
            if (Filters$NewsReelFilters.getValueByOrdinal(nArray[i]) == Misc) continue;
            arrayList.add(Filters$NewsReelFilters.getValueByOrdinal(nArray[i]));
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); ++i) {
                stringBuffer.append(((Filters$NewsReelFilters)((Object)arrayList.get(i))).getEventNotificationType());
                if (i + 1 >= arrayList.size()) continue;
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
        switch (this.ordinal()) {
            case 4: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_DEMOTED.ordinal();
            }
            case 0: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_PLAYER_BOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_PLAYER_UNBOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_BOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_UNBOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_BOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_UNBOUND.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_NOCLAN_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_NOCLAN_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDLIST_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDLIST_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PLAYERBINDLIST_REMOVED_BECAUSE_OF_CLAN_JOIN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED_FROM_BINDSTONE.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDSTONE_KICKED.ordinal();
            }
            case 1: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLAN_PLAYER_ENTERED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLAN_PLAYER_LEFT.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_WARHULK_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_WARHULK_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_MOUNT_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_MOUNT_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_SHIP_ENTERED_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_SHIP_ENTERED_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STATIONARY_CANNON_ENTERED.ordinal();
            }
            case 2: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLANMEMBER_ONLINE.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLANMEMBER_OFFLINE.ordinal();
            }
            case 3: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_OFFERED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED_GLOBAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_CANCELLED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_REJECTED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_OFFERED_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_CANCELLED_OTHERCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_REJECTED_OTHERCLAN.ordinal();
            }
            case 5: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_CREATED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DESTROYED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_UPGRADED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DOWNGRADED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_DISABLED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STRUCTURE_ENABLED.ordinal();
            }
            case 6: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_RESOURCE_SPAWN_USED_BY_MEMBER.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_RESOURCE_SPAWN_USED_BY_NONMEMBER.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_RESOURCE_SPAWN_USED_BY_NONMEMBER_CLANLESS.ordinal();
            }
            case 7: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_WORKSTATION_USED_BY_MEMBER.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_WORKSTATION_USED_BY_NONMEMBER.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_WORKSTATION_USED_BY_NONMEMBER_CLANLESS.ordinal();
            }
            case 8: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_JOINED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_INVITATION_ACCEPTED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_LEFT.ordinal();
            }
            case 9: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_CAPTURED_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_RE_CAPTURED_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_LOST_TO_OTHER_CLAN_CLAN.ordinal();
            }
            case 10: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_RE_CAPTURED_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_LOST_TO_OTHER_CLAN_CLAN.ordinal();
            }
            case 11: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CONTROL_POINT_HEALTH_THRESHOLD_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_OUR_CLAN_VILLAGE_CONTROL_POINT_SHIELDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_OUR_CLAN_VILLAGE_CONTROL_POINT_SHIELD_LOST.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CONTROL_POINT_CAPTURED_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CONTROL_POINT_RE_CAPTURED_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_VILLAGE_CONTROL_POINT_LOST_CLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_OUR_CLAN_VILLAGE_CONTROL_POINT_OWNERSHIP_EXPIRED.ordinal();
            }
            case 12: {
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_PLAYER_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_NOCLAN_PLAYER_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_PLAYER_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_NONCLAN_PLAYER_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_KOSLIST_ADDED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_KOSLIST_REMOVED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_KOSLIST_REMOVED_BECAUSE_OF_CLAN_JOIN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_GUARDTOWER_KOS_POLICY_CHANGED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_APPLICATION_REJECTED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED_PERSONAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED_NOCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED_PERSONAL.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED_NOCLAN.ordinal() + "," + SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED_PERSONAL.ordinal();
            }
        }
        return "";
    }

    public static Filters$NewsReelFilters getFilterForEventType(int n) {
        Object object;
        if (azgx == null) {
            object = new HashMap();
            for (Filters$NewsReelFilters filters$NewsReelFilters : Filters$NewsReelFilters.values()) {
                String string = filters$NewsReelFilters.getEventNotificationType();
                if (string == null || string.isEmpty()) continue;
                for (String string2 : string.split(",")) {
                    if ((string2 = string2.trim()).isEmpty()) continue;
                    try {
                        object.put(Integer.valueOf(string2), filters$NewsReelFilters);
                    }
                    catch (NumberFormatException numberFormatException) {
                        // empty catch block
                    }
                }
            }
            azgx = object;
        }
        return (object = (Filters$NewsReelFilters)((Object)azgx.get(n))) != null ? object : Misc;
    }

    private static /* synthetic */ Filters$NewsReelFilters[] kjp() {
        return new Filters$NewsReelFilters[]{Binding, InOut, LoginLogout, Politics, PromotionDemotion, Structures, Resources, Workstations, JoinLeft, ControlPoints, Fortresses, Villages, Misc};
    }

    static {
        abck = Filters$NewsReelFilters.kjp();
        abcj = (Filters$NewsReelFilters[])Filters$NewsReelFilters.class.getEnumConstants();
        azgx = null;
    }
}


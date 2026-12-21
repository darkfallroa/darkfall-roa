// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public enum SFClanMemberOperations {
    NO_OPERATION,
    MemberKick,
    MemberBan,
    MemberLeave,
    MemberSetAccessLevel,
    MemberJoin,
    MemberUnban,
    ApplicationRejected,
    MemberDeletedCharacter;

    public static SFClanMemberOperations[] Values;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFClanMemberOperations.getValueCount();
    }

    public static final SFClanMemberOperations getValueByOrdinal(int n2) {
        return Values[n2];
    }

    public String getName() {
        switch (this) {
            case MemberKick: {
                return "Kick";
            }
            case MemberBan: {
                return "Ban";
            }
            case MemberLeave: {
                return "Leave";
            }
            case MemberJoin: {
                return "Join";
            }
            case MemberUnban: {
                return "Unban";
            }
            case MemberSetAccessLevel: {
                return "Set Access Level";
            }
            case ApplicationRejected: {
                return "Application Rejected";
            }
        }
        return "Unknown Operation";
    }

    static {
        Values = (SFClanMemberOperations[])SFClanMemberOperations.class.getEnumConstants();
    }
}


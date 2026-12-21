// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFClanMemberOperations
extends Enum {
    public static final /* enum */ SFClanMemberOperations NO_OPERATION = new SFClanMemberOperations("NO_OPERATION", 0);
    public static final /* enum */ SFClanMemberOperations MemberKick = new SFClanMemberOperations("MemberKick", 1);
    public static final /* enum */ SFClanMemberOperations MemberBan = new SFClanMemberOperations("MemberBan", 2);
    public static final /* enum */ SFClanMemberOperations MemberLeave = new SFClanMemberOperations("MemberLeave", 3);
    public static final /* enum */ SFClanMemberOperations MemberSetAccessLevel = new SFClanMemberOperations("MemberSetAccessLevel", 4);
    public static final /* enum */ SFClanMemberOperations MemberJoin = new SFClanMemberOperations("MemberJoin", 5);
    public static final /* enum */ SFClanMemberOperations MemberUnban = new SFClanMemberOperations("MemberUnban", 6);
    public static final /* enum */ SFClanMemberOperations ApplicationRejected = new SFClanMemberOperations("ApplicationRejected", 7);
    public static final /* enum */ SFClanMemberOperations MemberDeletedCharacter = new SFClanMemberOperations("MemberDeletedCharacter", 8);
    public static SFClanMemberOperations[] Values;
    private static final /* synthetic */ SFClanMemberOperations[] ljz;

    public static SFClanMemberOperations[] values() {
        return (SFClanMemberOperations[])ljz.clone();
    }

    public static SFClanMemberOperations valueOf(String string) {
        return Enum.valueOf(SFClanMemberOperations.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanMemberOperations() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFClanMemberOperations.getValueCount();
    }

    public static final SFClanMemberOperations getValueByOrdinal(int n) {
        return Values[n];
    }

    public String getName() {
        switch (this.ordinal()) {
            case 1: {
                return "Kick";
            }
            case 2: {
                return "Ban";
            }
            case 3: {
                return "Leave";
            }
            case 5: {
                return "Join";
            }
            case 6: {
                return "Unban";
            }
            case 4: {
                return "Set Access Level";
            }
            case 7: {
                return "Application Rejected";
            }
        }
        return "Unknown Operation";
    }

    private static /* synthetic */ SFClanMemberOperations[] egy() {
        return new SFClanMemberOperations[]{NO_OPERATION, MemberKick, MemberBan, MemberLeave, MemberSetAccessLevel, MemberJoin, MemberUnban, ApplicationRejected, MemberDeletedCharacter};
    }

    static {
        ljz = SFClanMemberOperations.egy();
        Values = (SFClanMemberOperations[])SFClanMemberOperations.class.getEnumConstants();
    }
}


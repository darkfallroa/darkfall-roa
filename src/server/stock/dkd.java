// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;

public class dkd {
    public static final /* synthetic */ int[] dMM;

    static {
        dMM = new int[SFClanMemberOperations.values().length];
        try {
            dkd.dMM[SFClanMemberOperations.MemberKick.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dkd.dMM[SFClanMemberOperations.MemberBan.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dkd.dMM[SFClanMemberOperations.MemberLeave.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dkd.dMM[SFClanMemberOperations.MemberJoin.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dkd.dMM[SFClanMemberOperations.MemberUnban.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dkd.dMM[SFClanMemberOperations.MemberSetAccessLevel.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dkd.dMM[SFClanMemberOperations.ApplicationRejected.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


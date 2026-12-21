// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityElementCategory;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;

public class ivl {
    public static final /* synthetic */ int[] jiU;
    public static final /* synthetic */ int[] esk;
    public static final /* synthetic */ int[] dMM;

    static {
        dMM = new int[SFClanMemberOperations.values().length];
        try {
            ivl.dMM[SFClanMemberOperations.MemberBan.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.dMM[SFClanMemberOperations.MemberUnban.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.dMM[SFClanMemberOperations.MemberKick.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.dMM[SFClanMemberOperations.MemberSetAccessLevel.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.dMM[SFClanMemberOperations.MemberLeave.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        esk = new int[SFCityElementCategory.values().length];
        try {
            ivl.esk[SFCityElementCategory.CATEGORY_CANNONS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.esk[SFCityElementCategory.CATEGORY_TOWERS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.esk[SFCityElementCategory.CATEGORY_WALLS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.esk[SFCityElementCategory.CATEGORY_NONE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        jiU = new int[SFClanAccessLevelType.values().length];
        try {
            ivl.jiU[SFClanAccessLevelType.Captain.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.jiU[SFClanAccessLevelType.Colonel.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.jiU[SFClanAccessLevelType.Corporal.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.jiU[SFClanAccessLevelType.General.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.jiU[SFClanAccessLevelType.Lieutenant.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.jiU[SFClanAccessLevelType.Major.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.jiU[SFClanAccessLevelType.NoMember.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.jiU[SFClanAccessLevelType.Private.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.jiU[SFClanAccessLevelType.Recruit.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.jiU[SFClanAccessLevelType.Sergeant.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ivl.jiU[SFClanAccessLevelType.SupremeGeneral.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


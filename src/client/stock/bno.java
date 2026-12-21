// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityElementCategory;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;

public class bno {
    public static final /* synthetic */ int[] lgh;
    public static final /* synthetic */ int[] lgi;

    static {
        lgi = new int[SFClanMemberOperations.values().length];
        try {
            bno.lgi[SFClanMemberOperations.MemberBan.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bno.lgi[SFClanMemberOperations.MemberUnban.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bno.lgi[SFClanMemberOperations.MemberKick.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bno.lgi[SFClanMemberOperations.MemberSetAccessLevel.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bno.lgi[SFClanMemberOperations.MemberLeave.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        lgh = new int[SFCityElementCategory.values().length];
        try {
            bno.lgh[SFCityElementCategory.CATEGORY_CANNONS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bno.lgh[SFCityElementCategory.CATEGORY_TOWERS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bno.lgh[SFCityElementCategory.CATEGORY_WALLS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bno.lgh[SFCityElementCategory.CATEGORY_NONE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;

public class adc {
    public static final /* synthetic */ int[] ajs;
    public static final /* synthetic */ int[] ajt;

    static {
        ajt = new int[SFClanPoliticsTypes.values().length];
        try {
            adc.ajt[SFClanPoliticsTypes.ALLIED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajt[SFClanPoliticsTypes.FRIEND.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ajs = new int[SFAlignmentInteractionType.values().length];
        try {
            adc.ajs[SFAlignmentInteractionType.REVIVE_SKILL_USE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajs[SFAlignmentInteractionType.GANK_SKILL_USE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajs[SFAlignmentInteractionType.BOAT_USE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajs[SFAlignmentInteractionType.MOUNT_USE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajs[SFAlignmentInteractionType.WARHULK_USE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajs[SFAlignmentInteractionType.PLAYER_GRAVE_USE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajs[SFAlignmentInteractionType.MONSTER_GRAVE_USE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajs[SFAlignmentInteractionType.OWNED_OBJECT_HARMED.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajs[SFAlignmentInteractionType.UNSPAWN_OWNED_OBJECT.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajs[SFAlignmentInteractionType.ALIGNMENT_MODIFICATION_GANK.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajs[SFAlignmentInteractionType.ALIGNMENT_MODIFICATION_KILL.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            adc.ajs[SFAlignmentInteractionType.ALIGNMENT_MODIFICATION_REVIVE.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


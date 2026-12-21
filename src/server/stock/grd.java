// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.SFObject$States;

class grd {
    static final /* synthetic */ int[] aKg;
    static final /* synthetic */ int[] cKo;

    static {
        cKo = new int[SFPlayerAccessLevelType.values().length];
        try {
            grd.cKo[SFPlayerAccessLevelType.ADMIN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.PLAYER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_02.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_03.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_04.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_05.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_06.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_07.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_08.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_09.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_10.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_11.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_12.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_13.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_14.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.cKo[SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aKg = new int[SFObject$States.values().length];
        try {
            grd.aKg[SFObject$States.UNINITIALIZED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.aKg[SFObject$States.INITIALIZED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.aKg[SFObject$States.READY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.aKg[SFObject$States.RUNNING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.aKg[SFObject$States.PREPARE_FOR_CLEANUP.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            grd.aKg[SFObject$States.CLEANUP.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


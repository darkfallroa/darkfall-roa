// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAISoundModifier;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetPriority;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetType;

public class fay {
    public static final /* synthetic */ int[] fUa;
    public static final /* synthetic */ int[] fUb;
    static final /* synthetic */ int[] fEL;

    static {
        fEL = new int[SFAIMonsterTarget$SFAITargetType.values().length];
        try {
            fay.fEL[SFAIMonsterTarget$SFAITargetType.ARTILLERY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fEL[SFAIMonsterTarget$SFAITargetType.MONSTER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fEL[SFAIMonsterTarget$SFAITargetType.MOUNT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fEL[SFAIMonsterTarget$SFAITargetType.SHIP.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fEL[SFAIMonsterTarget$SFAITargetType.SPAWN.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fEL[SFAIMonsterTarget$SFAITargetType.VEHICLE_WAR.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fEL[SFAIMonsterTarget$SFAITargetType.VEHICLE_FUN.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fEL[SFAIMonsterTarget$SFAITargetType.WILDLIFE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fEL[SFAIMonsterTarget$SFAITargetType.PLAYER.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fUb = new int[SFAIMonsterTarget$SFAITargetPriority.values().length];
        try {
            fay.fUb[SFAIMonsterTarget$SFAITargetPriority.LOWEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUb[SFAIMonsterTarget$SFAITargetPriority.LOW.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUb[SFAIMonsterTarget$SFAITargetPriority.NORMAL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUb[SFAIMonsterTarget$SFAITargetPriority.HIGH.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUb[SFAIMonsterTarget$SFAITargetPriority.HIGHEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fUa = new int[SFAIMonsterTarget$SFAISoundModifier.values().length];
        try {
            fay.fUa[SFAIMonsterTarget$SFAISoundModifier.EXTREMELY_SILENT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUa[SFAIMonsterTarget$SFAISoundModifier.VERY_SILENT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUa[SFAIMonsterTarget$SFAISoundModifier.SILENT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUa[SFAIMonsterTarget$SFAISoundModifier.QUIET.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUa[SFAIMonsterTarget$SFAISoundModifier.NORMAL.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUa[SFAIMonsterTarget$SFAISoundModifier.ACTION.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUa[SFAIMonsterTarget$SFAISoundModifier.NOISY.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUa[SFAIMonsterTarget$SFAISoundModifier.VERY_NOISY.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fay.fUa[SFAIMonsterTarget$SFAISoundModifier.EXTREMELY_NOISY.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


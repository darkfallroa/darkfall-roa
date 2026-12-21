// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget$SFAITargetType;

public class rfg {
    public static final /* synthetic */ int[] cmjf;
    public static final /* synthetic */ int[] cmjg;

    static {
        cmjg = new int[SFAIInternalMessage$SFAIInternalMessageTypes.values().length];
        try {
            rfg.cmjg[SFAIInternalMessage$SFAIInternalMessageTypes.CREATE_GRAPHPATH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cmjf = new int[SFAIMonsterTarget$SFAITargetType.values().length];
        try {
            rfg.cmjf[SFAIMonsterTarget$SFAITargetType.MONSTER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rfg.cmjf[SFAIMonsterTarget$SFAITargetType.SPAWN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


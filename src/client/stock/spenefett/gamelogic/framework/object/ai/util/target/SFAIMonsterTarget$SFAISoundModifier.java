// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util.target;

public final class SFAIMonsterTarget$SFAISoundModifier
extends Enum {
    public static final /* enum */ SFAIMonsterTarget$SFAISoundModifier ACTION = new SFAIMonsterTarget$SFAISoundModifier("ACTION", 0);
    public static final /* enum */ SFAIMonsterTarget$SFAISoundModifier EXTREMELY_NOISY = new SFAIMonsterTarget$SFAISoundModifier("EXTREMELY_NOISY", 1);
    public static final /* enum */ SFAIMonsterTarget$SFAISoundModifier EXTREMELY_SILENT = new SFAIMonsterTarget$SFAISoundModifier("EXTREMELY_SILENT", 2);
    public static final /* enum */ SFAIMonsterTarget$SFAISoundModifier NOISY = new SFAIMonsterTarget$SFAISoundModifier("NOISY", 3);
    public static final /* enum */ SFAIMonsterTarget$SFAISoundModifier NORMAL = new SFAIMonsterTarget$SFAISoundModifier("NORMAL", 4);
    public static final /* enum */ SFAIMonsterTarget$SFAISoundModifier QUIET = new SFAIMonsterTarget$SFAISoundModifier("QUIET", 5);
    public static final /* enum */ SFAIMonsterTarget$SFAISoundModifier SILENT = new SFAIMonsterTarget$SFAISoundModifier("SILENT", 6);
    public static final /* enum */ SFAIMonsterTarget$SFAISoundModifier VERY_NOISY = new SFAIMonsterTarget$SFAISoundModifier("VERY_NOISY", 7);
    public static final /* enum */ SFAIMonsterTarget$SFAISoundModifier VERY_SILENT = new SFAIMonsterTarget$SFAISoundModifier("VERY_SILENT", 8);
    private static final /* synthetic */ SFAIMonsterTarget$SFAISoundModifier[] jiu;

    public static SFAIMonsterTarget$SFAISoundModifier[] values() {
        return (SFAIMonsterTarget$SFAISoundModifier[])jiu.clone();
    }

    public static SFAIMonsterTarget$SFAISoundModifier valueOf(String string) {
        return Enum.valueOf(SFAIMonsterTarget$SFAISoundModifier.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIMonsterTarget$SFAISoundModifier() {
        void var2_-1;
        void var1_-1;
    }

    public float getNoiseModifierValue() {
        switch (this.ordinal()) {
            case 2: {
                return 0.01f;
            }
            case 8: {
                return 0.03f;
            }
            case 6: {
                return 0.1f;
            }
            case 5: {
                return 0.3f;
            }
            case 4: {
                return 0.5f;
            }
            case 0: {
                return 0.7f;
            }
            case 3: {
                return 1.2f;
            }
            case 7: {
                return 1.5f;
            }
            case 1: {
                return 2.0f;
            }
        }
        return 0.0f;
    }

    private static /* synthetic */ SFAIMonsterTarget$SFAISoundModifier[] dpw() {
        return new SFAIMonsterTarget$SFAISoundModifier[]{ACTION, EXTREMELY_NOISY, EXTREMELY_SILENT, NOISY, NORMAL, QUIET, SILENT, VERY_NOISY, VERY_SILENT};
    }

    static {
        jiu = SFAIMonsterTarget$SFAISoundModifier.dpw();
    }
}


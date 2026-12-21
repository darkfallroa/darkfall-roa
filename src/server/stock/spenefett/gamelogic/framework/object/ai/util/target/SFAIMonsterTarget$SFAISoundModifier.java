// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util.target;

public enum SFAIMonsterTarget$SFAISoundModifier {
    ACTION,
    EXTREMELY_NOISY,
    EXTREMELY_SILENT,
    NOISY,
    NORMAL,
    QUIET,
    SILENT,
    VERY_NOISY,
    VERY_SILENT;


    public float getNoiseModifierValue() {
        switch (this) {
            case EXTREMELY_SILENT: {
                return 0.01f;
            }
            case VERY_SILENT: {
                return 0.03f;
            }
            case SILENT: {
                return 0.1f;
            }
            case QUIET: {
                return 0.3f;
            }
            case NORMAL: {
                return 0.5f;
            }
            case ACTION: {
                return 0.7f;
            }
            case NOISY: {
                return 1.2f;
            }
            case VERY_NOISY: {
                return 1.5f;
            }
            case EXTREMELY_NOISY: {
                return 2.0f;
            }
        }
        return 0.0f;
    }
}


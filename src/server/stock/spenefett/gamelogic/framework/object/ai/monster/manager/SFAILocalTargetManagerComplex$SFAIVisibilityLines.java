// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.manager;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFAILocalTargetManagerComplex$SFAIVisibilityLines {
    EYE_TO_EYE,
    EYE_TO_LEG,
    EYE_TO_PELVIS;

    public static final List Values;

    public static int getOrdinal(SFAILocalTargetManagerComplex$SFAIVisibilityLines sFAILocalTargetManagerComplex$SFAIVisibilityLines) {
        return Values.indexOf((Object)sFAILocalTargetManagerComplex$SFAIVisibilityLines);
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFAILocalTargetManagerComplex$SFAIVisibilityLines.class.getEnumConstants()));
    }
}


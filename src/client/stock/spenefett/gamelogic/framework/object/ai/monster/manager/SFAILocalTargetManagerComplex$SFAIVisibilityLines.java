// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.manager;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFAILocalTargetManagerComplex$SFAIVisibilityLines
extends Enum {
    public static final /* enum */ SFAILocalTargetManagerComplex$SFAIVisibilityLines EYE_TO_EYE = new SFAILocalTargetManagerComplex$SFAIVisibilityLines("EYE_TO_EYE", 0);
    public static final /* enum */ SFAILocalTargetManagerComplex$SFAIVisibilityLines EYE_TO_LEG = new SFAILocalTargetManagerComplex$SFAIVisibilityLines("EYE_TO_LEG", 1);
    public static final /* enum */ SFAILocalTargetManagerComplex$SFAIVisibilityLines EYE_TO_PELVIS = new SFAILocalTargetManagerComplex$SFAIVisibilityLines("EYE_TO_PELVIS", 2);
    public static final List Values;
    private static final /* synthetic */ SFAILocalTargetManagerComplex$SFAIVisibilityLines[] imc;

    public static SFAILocalTargetManagerComplex$SFAIVisibilityLines[] values() {
        return (SFAILocalTargetManagerComplex$SFAIVisibilityLines[])imc.clone();
    }

    public static SFAILocalTargetManagerComplex$SFAIVisibilityLines valueOf(String string) {
        return Enum.valueOf(SFAILocalTargetManagerComplex$SFAIVisibilityLines.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAILocalTargetManagerComplex$SFAIVisibilityLines() {
        void var2_-1;
        void var1_-1;
    }

    public static int getOrdinal(SFAILocalTargetManagerComplex$SFAIVisibilityLines sFAILocalTargetManagerComplex$SFAIVisibilityLines) {
        return Values.indexOf((Object)sFAILocalTargetManagerComplex$SFAIVisibilityLines);
    }

    private static /* synthetic */ SFAILocalTargetManagerComplex$SFAIVisibilityLines[] cxs() {
        return new SFAILocalTargetManagerComplex$SFAIVisibilityLines[]{EYE_TO_EYE, EYE_TO_LEG, EYE_TO_PELVIS};
    }

    static {
        imc = SFAILocalTargetManagerComplex$SFAIVisibilityLines.cxs();
        Values = Collections.unmodifiableList(Arrays.asList((SFAILocalTargetManagerComplex$SFAIVisibilityLines[])SFAILocalTargetManagerComplex$SFAIVisibilityLines.class.getEnumConstants()));
    }
}


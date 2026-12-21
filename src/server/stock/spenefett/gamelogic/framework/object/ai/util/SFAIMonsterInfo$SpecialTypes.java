// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFAIMonsterInfo$SpecialTypes {
    GIANT,
    NONE,
    QUADRUPED;

    public static final List Values;

    public static SFAIMonsterInfo$SpecialTypes getValue(String string) {
        for (SFAIMonsterInfo$SpecialTypes sFAIMonsterInfo$SpecialTypes : Values) {
            if (!sFAIMonsterInfo$SpecialTypes.toString().equalsIgnoreCase(string)) continue;
            return sFAIMonsterInfo$SpecialTypes;
        }
        return NONE;
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFAIMonsterInfo$SpecialTypes.class.getEnumConstants()));
    }
}


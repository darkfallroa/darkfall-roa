// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFAIMonsterInfo$SpecialTypes
extends Enum {
    public static final /* enum */ SFAIMonsterInfo$SpecialTypes GIANT = new SFAIMonsterInfo$SpecialTypes("GIANT", 0);
    public static final /* enum */ SFAIMonsterInfo$SpecialTypes NONE = new SFAIMonsterInfo$SpecialTypes("NONE", 1);
    public static final /* enum */ SFAIMonsterInfo$SpecialTypes QUADRUPED = new SFAIMonsterInfo$SpecialTypes("QUADRUPED", 2);
    public static final /* enum */ SFAIMonsterInfo$SpecialTypes CITIZEN = new SFAIMonsterInfo$SpecialTypes("CITIZEN", 3);
    public static final List Values;
    private static final /* synthetic */ SFAIMonsterInfo$SpecialTypes[] jdb;

    public static SFAIMonsterInfo$SpecialTypes[] values() {
        return (SFAIMonsterInfo$SpecialTypes[])jdb.clone();
    }

    public static SFAIMonsterInfo$SpecialTypes valueOf(String string) {
        return Enum.valueOf(SFAIMonsterInfo$SpecialTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIMonsterInfo$SpecialTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFAIMonsterInfo$SpecialTypes getValue(String string) {
        for (SFAIMonsterInfo$SpecialTypes sFAIMonsterInfo$SpecialTypes : Values) {
            if (!sFAIMonsterInfo$SpecialTypes.toString().equalsIgnoreCase(string)) continue;
            return sFAIMonsterInfo$SpecialTypes;
        }
        return NONE;
    }

    private static /* synthetic */ SFAIMonsterInfo$SpecialTypes[] dmu() {
        return new SFAIMonsterInfo$SpecialTypes[]{GIANT, NONE, QUADRUPED, CITIZEN};
    }

    static {
        jdb = SFAIMonsterInfo$SpecialTypes.dmu();
        Values = Collections.unmodifiableList(Arrays.asList((SFAIMonsterInfo$SpecialTypes[])SFAIMonsterInfo$SpecialTypes.class.getEnumConstants()));
    }
}


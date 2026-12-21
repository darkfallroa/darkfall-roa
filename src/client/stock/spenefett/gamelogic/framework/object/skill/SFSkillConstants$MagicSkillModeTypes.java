// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public final class SFSkillConstants$MagicSkillModeTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$MagicSkillModeTypes MODE_NONE = new SFSkillConstants$MagicSkillModeTypes("MODE_NONE", 0);
    public static final /* enum */ SFSkillConstants$MagicSkillModeTypes MODE_BUFF = new SFSkillConstants$MagicSkillModeTypes("MODE_BUFF", 1);
    public static final /* enum */ SFSkillConstants$MagicSkillModeTypes MODE_DEBUFF = new SFSkillConstants$MagicSkillModeTypes("MODE_DEBUFF", 2);
    public static final /* enum */ SFSkillConstants$MagicSkillModeTypes MODE_HEALING = new SFSkillConstants$MagicSkillModeTypes("MODE_HEALING", 3);
    public static final /* enum */ SFSkillConstants$MagicSkillModeTypes MODE_OFFENSIVE = new SFSkillConstants$MagicSkillModeTypes("MODE_OFFENSIVE", 4);
    public static List Values;
    private static final /* synthetic */ SFSkillConstants$MagicSkillModeTypes[] wqx;

    public static SFSkillConstants$MagicSkillModeTypes[] values() {
        return (SFSkillConstants$MagicSkillModeTypes[])wqx.clone();
    }

    public static SFSkillConstants$MagicSkillModeTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$MagicSkillModeTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$MagicSkillModeTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$MagicSkillModeTypes getModeType(String string) {
        if (string == null) {
            nhv.aav(5, "MagicSkillModeTypes", "getModeType() ModeName is null.");
            return null;
        }
        int n = Values.size();
        for (int i = 0; i < n; ++i) {
            if (!((SFSkillConstants$MagicSkillModeTypes)((Object)Values.get(i))).name().equalsIgnoreCase(string)) continue;
            return (SFSkillConstants$MagicSkillModeTypes)((Object)Values.get(i));
        }
        nhv.aav(5, "MagicSkillModeTypes", "getModeType() ModeName '" + string + "' is invalid.");
        return null;
    }

    public static SFSkillConstants$MagicSkillModeTypes getMagicSkillModeTypeFromSkillType(int n) {
        njq njq2 = (njq)SFSkillConstants.kps.dxj(n);
        if (njq2 == null) {
            nhv.aav(5, "MagicSkillModeTypes", "getMagicSkillModeTypeFromSkillType() Invalid skilltype provided: " + n);
            return MODE_NONE;
        }
        return njq2.sjx();
    }

    private static /* synthetic */ SFSkillConstants$MagicSkillModeTypes[] ipn() {
        return new SFSkillConstants$MagicSkillModeTypes[]{MODE_NONE, MODE_BUFF, MODE_DEBUFF, MODE_HEALING, MODE_OFFENSIVE};
    }

    static {
        wqx = SFSkillConstants$MagicSkillModeTypes.ipn();
        Values = Collections.unmodifiableList(Arrays.asList((SFSkillConstants$MagicSkillModeTypes[])SFSkillConstants$MagicSkillModeTypes.class.getEnumConstants()));
    }
}


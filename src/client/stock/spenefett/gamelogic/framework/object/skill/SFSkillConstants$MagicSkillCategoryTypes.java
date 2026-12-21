// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFSkillConstants$MagicSkillCategoryTypes
extends Enum {
    public static final /* enum */ SFSkillConstants$MagicSkillCategoryTypes CATEGORY_UNDEFINED = new SFSkillConstants$MagicSkillCategoryTypes("CATEGORY_UNDEFINED", 0);
    public static final /* enum */ SFSkillConstants$MagicSkillCategoryTypes CATEGORY_AREA_OF_EFFECT = new SFSkillConstants$MagicSkillCategoryTypes("CATEGORY_AREA_OF_EFFECT", 1);
    public static final /* enum */ SFSkillConstants$MagicSkillCategoryTypes CATEGORY_AREA_OF_EFFECT_ITSELF = new SFSkillConstants$MagicSkillCategoryTypes("CATEGORY_AREA_OF_EFFECT_ITSELF", 2);
    public static final /* enum */ SFSkillConstants$MagicSkillCategoryTypes CATEGORY_FRONT_MULTIHIT = new SFSkillConstants$MagicSkillCategoryTypes("CATEGORY_FRONT_MULTIHIT", 3);
    public static final /* enum */ SFSkillConstants$MagicSkillCategoryTypes CATEGORY_FRONT_SINGLEHIT = new SFSkillConstants$MagicSkillCategoryTypes("CATEGORY_FRONT_SINGLEHIT", 4);
    public static final /* enum */ SFSkillConstants$MagicSkillCategoryTypes CATEGORY_MISSILE_AREA_OF_EFFECT = new SFSkillConstants$MagicSkillCategoryTypes("CATEGORY_MISSILE_AREA_OF_EFFECT", 5);
    public static final /* enum */ SFSkillConstants$MagicSkillCategoryTypes CATEGORY_MISSILE_SINGLEHIT = new SFSkillConstants$MagicSkillCategoryTypes("CATEGORY_MISSILE_SINGLEHIT", 6);
    public static final /* enum */ SFSkillConstants$MagicSkillCategoryTypes CATEGORY_SELF = new SFSkillConstants$MagicSkillCategoryTypes("CATEGORY_SELF", 7);
    public static final /* enum */ SFSkillConstants$MagicSkillCategoryTypes CATEGORY_SPECIAL = new SFSkillConstants$MagicSkillCategoryTypes("CATEGORY_SPECIAL", 8);
    public static List Values;
    private static final /* synthetic */ SFSkillConstants$MagicSkillCategoryTypes[] wqw;

    public static SFSkillConstants$MagicSkillCategoryTypes[] values() {
        return (SFSkillConstants$MagicSkillCategoryTypes[])wqw.clone();
    }

    public static SFSkillConstants$MagicSkillCategoryTypes valueOf(String string) {
        return Enum.valueOf(SFSkillConstants$MagicSkillCategoryTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSkillConstants$MagicSkillCategoryTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSkillConstants$MagicSkillCategoryTypes getCategoryType(String string) {
        if (string == null) {
            nhv.aav(5, "MagicSkillCategoryTypes", "getCategoryType() CategoryName is null.");
            return null;
        }
        int n = Values.size();
        for (int i = 0; i < n; ++i) {
            if (!((SFSkillConstants$MagicSkillCategoryTypes)((Object)Values.get(i))).name().equalsIgnoreCase(string)) continue;
            return (SFSkillConstants$MagicSkillCategoryTypes)((Object)Values.get(i));
        }
        nhv.aav(5, "MagicSkillCategoryTypes", "getCategoryType() CategoryName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFSkillConstants$MagicSkillCategoryTypes[] ipm() {
        return new SFSkillConstants$MagicSkillCategoryTypes[]{CATEGORY_UNDEFINED, CATEGORY_AREA_OF_EFFECT, CATEGORY_AREA_OF_EFFECT_ITSELF, CATEGORY_FRONT_MULTIHIT, CATEGORY_FRONT_SINGLEHIT, CATEGORY_MISSILE_AREA_OF_EFFECT, CATEGORY_MISSILE_SINGLEHIT, CATEGORY_SELF, CATEGORY_SPECIAL};
    }

    static {
        wqw = SFSkillConstants$MagicSkillCategoryTypes.ipm();
        Values = Collections.unmodifiableList(Arrays.asList((SFSkillConstants$MagicSkillCategoryTypes[])SFSkillConstants$MagicSkillCategoryTypes.class.getEnumConstants()));
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject;

public enum SFPhysicalObject$Aspects {
    ASPECT_CREATURE_STATS,
    ASPECT_MODIFIERINFO_LIST,
    ASPECT_OBJECT_STATE,
    ASPECT_SELECTED_SKILL,
    ASPECT_SKILL_EXTENSIONS,
    ASPECT_SKILLS;


    public static SFPhysicalObject$Aspects getAspect(int n2) {
        SFPhysicalObject$Aspects[] sFPhysicalObject$AspectsArray = SFPhysicalObject$Aspects.values();
        if (n2 < 0 || n2 >= sFPhysicalObject$AspectsArray.length) {
            dkh.c(5, "Aspects", "getAspect() Ordinal is invalid.");
            return null;
        }
        return sFPhysicalObject$AspectsArray[n2];
    }
}


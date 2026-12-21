// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject;

public final class SFPhysicalObject$Aspects
extends Enum {
    public static final /* enum */ SFPhysicalObject$Aspects ASPECT_CREATURE_STATS = new SFPhysicalObject$Aspects("ASPECT_CREATURE_STATS", 0);
    public static final /* enum */ SFPhysicalObject$Aspects ASPECT_MODIFIERINFO_LIST = new SFPhysicalObject$Aspects("ASPECT_MODIFIERINFO_LIST", 1);
    public static final /* enum */ SFPhysicalObject$Aspects ASPECT_OBJECT_STATE = new SFPhysicalObject$Aspects("ASPECT_OBJECT_STATE", 2);
    public static final /* enum */ SFPhysicalObject$Aspects ASPECT_SELECTED_SKILL = new SFPhysicalObject$Aspects("ASPECT_SELECTED_SKILL", 3);
    public static final /* enum */ SFPhysicalObject$Aspects ASPECT_SKILL_EXTENSIONS = new SFPhysicalObject$Aspects("ASPECT_SKILL_EXTENSIONS", 4);
    public static final /* enum */ SFPhysicalObject$Aspects ASPECT_SKILLS = new SFPhysicalObject$Aspects("ASPECT_SKILLS", 5);
    private static final /* synthetic */ SFPhysicalObject$Aspects[] qvj;

    public static SFPhysicalObject$Aspects[] values() {
        return (SFPhysicalObject$Aspects[])qvj.clone();
    }

    public static SFPhysicalObject$Aspects valueOf(String string) {
        return Enum.valueOf(SFPhysicalObject$Aspects.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPhysicalObject$Aspects() {
        void var2_-1;
        void var1_-1;
    }

    public static SFPhysicalObject$Aspects getAspect(int n) {
        SFPhysicalObject$Aspects[] sFPhysicalObject$AspectsArray = SFPhysicalObject$Aspects.values();
        if (n < 0 || n >= sFPhysicalObject$AspectsArray.length) {
            nhv.aav(5, "Aspects", "getAspect() Ordinal is invalid.");
            return null;
        }
        return sFPhysicalObject$AspectsArray[n];
    }

    private static /* synthetic */ SFPhysicalObject$Aspects[] gwp() {
        return new SFPhysicalObject$Aspects[]{ASPECT_CREATURE_STATS, ASPECT_MODIFIERINFO_LIST, ASPECT_OBJECT_STATE, ASPECT_SELECTED_SKILL, ASPECT_SKILL_EXTENSIONS, ASPECT_SKILLS};
    }

    static {
        qvj = SFPhysicalObject$Aspects.gwp();
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

public final class SFListItemTree$TreeTypes
extends Enum {
    public static final /* enum */ SFListItemTree$TreeTypes ACTION_TREE = new SFListItemTree$TreeTypes("ACTION_TREE", 0);
    public static final /* enum */ SFListItemTree$TreeTypes EFFECT_TREE = new SFListItemTree$TreeTypes("EFFECT_TREE", 1);
    public static final /* enum */ SFListItemTree$TreeTypes FUNCTION_TREE = new SFListItemTree$TreeTypes("FUNCTION_TREE", 2);
    public static final /* enum */ SFListItemTree$TreeTypes OBJECT_TREE = new SFListItemTree$TreeTypes("OBJECT_TREE", 3);
    public static final /* enum */ SFListItemTree$TreeTypes RESOURCE_TREE = new SFListItemTree$TreeTypes("RESOURCE_TREE", 4);
    public static final /* enum */ SFListItemTree$TreeTypes SKILL_TREE = new SFListItemTree$TreeTypes("SKILL_TREE", 5);
    public static final /* enum */ SFListItemTree$TreeTypes SKILL_LAYOUT_TREE = new SFListItemTree$TreeTypes("SKILL_LAYOUT_TREE", 6);
    private static final /* synthetic */ SFListItemTree$TreeTypes[] bthr;

    public static SFListItemTree$TreeTypes[] values() {
        return (SFListItemTree$TreeTypes[])bthr.clone();
    }

    public static SFListItemTree$TreeTypes valueOf(String string) {
        return Enum.valueOf(SFListItemTree$TreeTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFListItemTree$TreeTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFListItemTree$TreeTypes[] sgm() {
        return new SFListItemTree$TreeTypes[]{ACTION_TREE, EFFECT_TREE, FUNCTION_TREE, OBJECT_TREE, RESOURCE_TREE, SKILL_TREE, SKILL_LAYOUT_TREE};
    }

    static {
        bthr = SFListItemTree$TreeTypes.sgm();
    }
}


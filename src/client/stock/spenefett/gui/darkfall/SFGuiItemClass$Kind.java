// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFGuiItemClass$Kind
extends Enum {
    public static final /* enum */ SFGuiItemClass$Kind Skill = new SFGuiItemClass$Kind("Skill", 0);
    public static final /* enum */ SFGuiItemClass$Kind Resource = new SFGuiItemClass$Kind("Resource", 1);
    private static final /* synthetic */ SFGuiItemClass$Kind[] aoch;

    public static SFGuiItemClass$Kind[] values() {
        return (SFGuiItemClass$Kind[])aoch.clone();
    }

    public static SFGuiItemClass$Kind valueOf(String string) {
        return Enum.valueOf(SFGuiItemClass$Kind.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGuiItemClass$Kind() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGuiItemClass$Kind[] miz() {
        return new SFGuiItemClass$Kind[]{Skill, Resource};
    }

    static {
        aoch = SFGuiItemClass$Kind.miz();
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.structure;

public final class SFStructureModifierScope
extends Enum {
    public static final /* enum */ SFStructureModifierScope CityPlayerScope = new SFStructureModifierScope("CityPlayerScope", 0);
    public static final /* enum */ SFStructureModifierScope GlobalPlayerScope = new SFStructureModifierScope("GlobalPlayerScope", 1);
    private static final /* synthetic */ SFStructureModifierScope[] yth;

    public static SFStructureModifierScope[] values() {
        return (SFStructureModifierScope[])yth.clone();
    }

    public static SFStructureModifierScope valueOf(String string) {
        return Enum.valueOf(SFStructureModifierScope.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStructureModifierScope() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStructureModifierScope[] jkh() {
        return new SFStructureModifierScope[]{CityPlayerScope, GlobalPlayerScope};
    }

    static {
        yth = SFStructureModifierScope.jkh();
    }
}


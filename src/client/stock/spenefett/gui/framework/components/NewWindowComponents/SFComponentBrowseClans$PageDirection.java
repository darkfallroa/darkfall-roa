// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.NewWindowComponents;

public final class SFComponentBrowseClans$PageDirection
extends Enum {
    public static final /* enum */ SFComponentBrowseClans$PageDirection forward = new SFComponentBrowseClans$PageDirection("forward", 0);
    public static final /* enum */ SFComponentBrowseClans$PageDirection backward = new SFComponentBrowseClans$PageDirection("backward", 1);
    private static final /* synthetic */ SFComponentBrowseClans$PageDirection[] axxm;

    public static SFComponentBrowseClans$PageDirection[] values() {
        return (SFComponentBrowseClans$PageDirection[])axxm.clone();
    }

    public static SFComponentBrowseClans$PageDirection valueOf(String string) {
        return Enum.valueOf(SFComponentBrowseClans$PageDirection.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentBrowseClans$PageDirection() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentBrowseClans$PageDirection[] pdy() {
        return new SFComponentBrowseClans$PageDirection[]{forward, backward};
    }

    static {
        axxm = SFComponentBrowseClans$PageDirection.pdy();
    }
}


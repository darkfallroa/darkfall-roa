// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.managers;

public final class SFLevelConverter$LevelTypes
extends Enum {
    public static final /* enum */ SFLevelConverter$LevelTypes BORDER = new SFLevelConverter$LevelTypes("BORDER", 0);
    public static final /* enum */ SFLevelConverter$LevelTypes DUNGEON = new SFLevelConverter$LevelTypes("DUNGEON", 1);
    public static final /* enum */ SFLevelConverter$LevelTypes LAND = new SFLevelConverter$LevelTypes("LAND", 2);
    public static final /* enum */ SFLevelConverter$LevelTypes SEA = new SFLevelConverter$LevelTypes("SEA", 3);
    public static final /* enum */ SFLevelConverter$LevelTypes TESTING = new SFLevelConverter$LevelTypes("TESTING", 4);
    private static final /* synthetic */ SFLevelConverter$LevelTypes[] cbxh;

    public static SFLevelConverter$LevelTypes[] values() {
        return (SFLevelConverter$LevelTypes[])cbxh.clone();
    }

    public static SFLevelConverter$LevelTypes valueOf(String string) {
        return Enum.valueOf(SFLevelConverter$LevelTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFLevelConverter$LevelTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFLevelConverter$LevelTypes[] uhj() {
        return new SFLevelConverter$LevelTypes[]{BORDER, DUNGEON, LAND, SEA, TESTING};
    }

    static {
        cbxh = SFLevelConverter$LevelTypes.uhj();
    }
}


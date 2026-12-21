// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.level;

public final class SFLevelObject$Types
extends Enum {
    public static final /* enum */ SFLevelObject$Types SPECIAL_EFFECT = new SFLevelObject$Types("SPECIAL_EFFECT", 0);
    public static final /* enum */ SFLevelObject$Types INTERACTION = new SFLevelObject$Types("INTERACTION", 1);
    public static final /* enum */ SFLevelObject$Types SPAWN_POINT = new SFLevelObject$Types("SPAWN_POINT", 2);
    public static final /* enum */ SFLevelObject$Types BINDSTONE = new SFLevelObject$Types("BINDSTONE", 3);
    public static final /* enum */ SFLevelObject$Types GAMBLING = new SFLevelObject$Types("GAMBLING", 4);
    public static final /* enum */ SFLevelObject$Types GUARD_TOWER = new SFLevelObject$Types("GUARD_TOWER", 5);
    public static final /* enum */ SFLevelObject$Types PORTAL = new SFLevelObject$Types("PORTAL", 6);
    public static final /* enum */ SFLevelObject$Types CITY = new SFLevelObject$Types("CITY", 7);
    public static final /* enum */ SFLevelObject$Types SOUND_EMITTER = new SFLevelObject$Types("SOUND_EMITTER", 8);
    public static final /* enum */ SFLevelObject$Types NPC_CITY = new SFLevelObject$Types("NPC_CITY", 9);
    private static final /* synthetic */ SFLevelObject$Types[] oul;

    public static SFLevelObject$Types[] values() {
        return (SFLevelObject$Types[])oul.clone();
    }

    public static SFLevelObject$Types valueOf(String string) {
        return Enum.valueOf(SFLevelObject$Types.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFLevelObject$Types() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFLevelObject$Types[] ful() {
        return new SFLevelObject$Types[]{SPECIAL_EFFECT, INTERACTION, SPAWN_POINT, BINDSTONE, GAMBLING, GUARD_TOWER, PORTAL, CITY, SOUND_EMITTER, NPC_CITY};
    }

    static {
        oul = SFLevelObject$Types.ful();
    }
}


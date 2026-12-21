// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.alignment;

public final class SFAlignmentInteractionType
extends Enum {
    public static final /* enum */ SFAlignmentInteractionType NONE = new SFAlignmentInteractionType("NONE", 0);
    public static final /* enum */ SFAlignmentInteractionType MOUNT_USE = new SFAlignmentInteractionType("MOUNT_USE", 1);
    public static final /* enum */ SFAlignmentInteractionType BOAT_USE = new SFAlignmentInteractionType("BOAT_USE", 2);
    public static final /* enum */ SFAlignmentInteractionType WARHULK_USE = new SFAlignmentInteractionType("WARHULK_USE", 3);
    public static final /* enum */ SFAlignmentInteractionType PLAYER_GRAVE_USE = new SFAlignmentInteractionType("PLAYER_GRAVE_USE", 4);
    public static final /* enum */ SFAlignmentInteractionType MONSTER_GRAVE_USE = new SFAlignmentInteractionType("MONSTER_GRAVE_USE", 5);
    public static final /* enum */ SFAlignmentInteractionType REVIVE_SKILL_USE = new SFAlignmentInteractionType("REVIVE_SKILL_USE", 6);
    public static final /* enum */ SFAlignmentInteractionType GANK_SKILL_USE = new SFAlignmentInteractionType("GANK_SKILL_USE", 7);
    public static final /* enum */ SFAlignmentInteractionType UNSPAWN_OWNED_OBJECT = new SFAlignmentInteractionType("UNSPAWN_OWNED_OBJECT", 8);
    public static final /* enum */ SFAlignmentInteractionType OWNED_OBJECT_HARMED = new SFAlignmentInteractionType("OWNED_OBJECT_HARMED", 9);
    public static final /* enum */ SFAlignmentInteractionType ALIGNMENT_MODIFICATION_KILL = new SFAlignmentInteractionType("ALIGNMENT_MODIFICATION_KILL", 10);
    public static final /* enum */ SFAlignmentInteractionType ALIGNMENT_MODIFICATION_GANK = new SFAlignmentInteractionType("ALIGNMENT_MODIFICATION_GANK", 11);
    public static final /* enum */ SFAlignmentInteractionType ALIGNMENT_MODIFICATION_REVIVE = new SFAlignmentInteractionType("ALIGNMENT_MODIFICATION_REVIVE", 12);
    private static final SFAlignmentInteractionType[] jjv;
    private static final /* synthetic */ SFAlignmentInteractionType[] jjw;

    public static SFAlignmentInteractionType[] values() {
        return (SFAlignmentInteractionType[])jjw.clone();
    }

    public static SFAlignmentInteractionType valueOf(String string) {
        return Enum.valueOf(SFAlignmentInteractionType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAlignmentInteractionType() {
        void var2_-1;
        void var1_-1;
    }

    public static SFAlignmentInteractionType fromOrdinal(int n) {
        if (n < 0 || n >= jjv.length) {
            return NONE;
        }
        return jjv[n];
    }

    private static /* synthetic */ SFAlignmentInteractionType[] dqo() {
        return new SFAlignmentInteractionType[]{NONE, MOUNT_USE, BOAT_USE, WARHULK_USE, PLAYER_GRAVE_USE, MONSTER_GRAVE_USE, REVIVE_SKILL_USE, GANK_SKILL_USE, UNSPAWN_OWNED_OBJECT, OWNED_OBJECT_HARMED, ALIGNMENT_MODIFICATION_KILL, ALIGNMENT_MODIFICATION_GANK, ALIGNMENT_MODIFICATION_REVIVE};
    }

    static {
        jjw = SFAlignmentInteractionType.dqo();
        jjv = (SFAlignmentInteractionType[])SFAlignmentInteractionType.class.getEnumConstants();
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.objectstate;

public final class SFObjectStateConstants$ControllerTypes
extends Enum {
    public static final /* enum */ SFObjectStateConstants$ControllerTypes ATTACHED = new SFObjectStateConstants$ControllerTypes("ATTACHED", 0);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes CLIMBING = new SFObjectStateConstants$ControllerTypes("CLIMBING", 1);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes CROUCH_MOVEMENT = new SFObjectStateConstants$ControllerTypes("CROUCH_MOVEMENT", 2);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes DEAD = new SFObjectStateConstants$ControllerTypes("DEAD", 3);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes GANKMODE = new SFObjectStateConstants$ControllerTypes("GANKMODE", 4);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MAGIC_SPRINT = new SFObjectStateConstants$ControllerTypes("MAGIC_SPRINT", 5);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MAGIC_RUN = new SFObjectStateConstants$ControllerTypes("MAGIC_RUN", 6);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MAGIC_WALK = new SFObjectStateConstants$ControllerTypes("MAGIC_WALK", 7);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MELEE_HALBERD_SPRINT = new SFObjectStateConstants$ControllerTypes("MELEE_HALBERD_SPRINT", 8);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MELEE_HALBERD_RUN = new SFObjectStateConstants$ControllerTypes("MELEE_HALBERD_RUN", 9);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MELEE_HALBERD_WALK = new SFObjectStateConstants$ControllerTypes("MELEE_HALBERD_WALK", 10);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MELEE_ONE_HANDED_SPRINT = new SFObjectStateConstants$ControllerTypes("MELEE_ONE_HANDED_SPRINT", 11);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MELEE_ONE_HANDED_RUN = new SFObjectStateConstants$ControllerTypes("MELEE_ONE_HANDED_RUN", 12);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MELEE_ONE_HANDED_WALK = new SFObjectStateConstants$ControllerTypes("MELEE_ONE_HANDED_WALK", 13);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MELEE_TWO_HANDED_SPRINT = new SFObjectStateConstants$ControllerTypes("MELEE_TWO_HANDED_SPRINT", 14);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MELEE_TWO_HANDED_RUN = new SFObjectStateConstants$ControllerTypes("MELEE_TWO_HANDED_RUN", 15);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MELEE_TWO_HANDED_WALK = new SFObjectStateConstants$ControllerTypes("MELEE_TWO_HANDED_WALK", 16);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MOUNT_RUN = new SFObjectStateConstants$ControllerTypes("MOUNT_RUN", 17);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MOUNT_SWIMMING = new SFObjectStateConstants$ControllerTypes("MOUNT_SWIMMING", 18);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MOUNT_WALK = new SFObjectStateConstants$ControllerTypes("MOUNT_WALK", 19);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MOUNTED_LEANING = new SFObjectStateConstants$ControllerTypes("MOUNTED_LEANING", 20);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MOUNTED_MELEE_RUN = new SFObjectStateConstants$ControllerTypes("MOUNTED_MELEE_RUN", 21);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MOUNTED_MELEE_WALK = new SFObjectStateConstants$ControllerTypes("MOUNTED_MELEE_WALK", 22);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MOUNTED_MELEE_SWIMMING = new SFObjectStateConstants$ControllerTypes("MOUNTED_MELEE_SWIMMING", 23);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MOUNTED_RUN = new SFObjectStateConstants$ControllerTypes("MOUNTED_RUN", 24);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MOUNTED_WALK = new SFObjectStateConstants$ControllerTypes("MOUNTED_WALK", 25);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes MOUNTED_SWIMMING = new SFObjectStateConstants$ControllerTypes("MOUNTED_SWIMMING", 26);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes SWIMMING_FAST = new SFObjectStateConstants$ControllerTypes("SWIMMING_FAST", 27);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes SWIMMING_NORMAL = new SFObjectStateConstants$ControllerTypes("SWIMMING_NORMAL", 28);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes UNARMED_SPRINT = new SFObjectStateConstants$ControllerTypes("UNARMED_SPRINT", 29);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes UNARMED_RUN = new SFObjectStateConstants$ControllerTypes("UNARMED_RUN", 30);
    public static final /* enum */ SFObjectStateConstants$ControllerTypes UNARMED_WALK = new SFObjectStateConstants$ControllerTypes("UNARMED_WALK", 31);
    private static final /* synthetic */ SFObjectStateConstants$ControllerTypes[] qjg;

    public static SFObjectStateConstants$ControllerTypes[] values() {
        return (SFObjectStateConstants$ControllerTypes[])qjg.clone();
    }

    public static SFObjectStateConstants$ControllerTypes valueOf(String string) {
        return Enum.valueOf(SFObjectStateConstants$ControllerTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFObjectStateConstants$ControllerTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFObjectStateConstants$ControllerTypes[] gop() {
        return new SFObjectStateConstants$ControllerTypes[]{ATTACHED, CLIMBING, CROUCH_MOVEMENT, DEAD, GANKMODE, MAGIC_SPRINT, MAGIC_RUN, MAGIC_WALK, MELEE_HALBERD_SPRINT, MELEE_HALBERD_RUN, MELEE_HALBERD_WALK, MELEE_ONE_HANDED_SPRINT, MELEE_ONE_HANDED_RUN, MELEE_ONE_HANDED_WALK, MELEE_TWO_HANDED_SPRINT, MELEE_TWO_HANDED_RUN, MELEE_TWO_HANDED_WALK, MOUNT_RUN, MOUNT_SWIMMING, MOUNT_WALK, MOUNTED_LEANING, MOUNTED_MELEE_RUN, MOUNTED_MELEE_WALK, MOUNTED_MELEE_SWIMMING, MOUNTED_RUN, MOUNTED_WALK, MOUNTED_SWIMMING, SWIMMING_FAST, SWIMMING_NORMAL, UNARMED_SPRINT, UNARMED_RUN, UNARMED_WALK};
    }

    static {
        qjg = SFObjectStateConstants$ControllerTypes.gop();
    }
}


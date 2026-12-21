// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.creature.player;

final class SFFirstPersonViewManager$FirstPersonModes
extends Enum {
    public static final /* enum */ SFFirstPersonViewManager$FirstPersonModes FP_MODE_INACTIVE = new SFFirstPersonViewManager$FirstPersonModes("FP_MODE_INACTIVE", 0);
    public static final /* enum */ SFFirstPersonViewManager$FirstPersonModes FP_MODE_UNARMED = new SFFirstPersonViewManager$FirstPersonModes("FP_MODE_UNARMED", 1);
    public static final /* enum */ SFFirstPersonViewManager$FirstPersonModes FP_MODE_BOW = new SFFirstPersonViewManager$FirstPersonModes("FP_MODE_BOW", 2);
    public static final /* enum */ SFFirstPersonViewManager$FirstPersonModes FP_MODE_MAGIC = new SFFirstPersonViewManager$FirstPersonModes("FP_MODE_MAGIC", 3);
    public static final /* enum */ SFFirstPersonViewManager$FirstPersonModes FP_MODE_GRENADE = new SFFirstPersonViewManager$FirstPersonModes("FP_MODE_GRENADE", 4);
    private static final /* synthetic */ SFFirstPersonViewManager$FirstPersonModes[] rns;

    public static SFFirstPersonViewManager$FirstPersonModes[] values() {
        return (SFFirstPersonViewManager$FirstPersonModes[])rns.clone();
    }

    public static SFFirstPersonViewManager$FirstPersonModes valueOf(String string) {
        return Enum.valueOf(SFFirstPersonViewManager$FirstPersonModes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFFirstPersonViewManager$FirstPersonModes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFFirstPersonViewManager$FirstPersonModes[] hey() {
        return new SFFirstPersonViewManager$FirstPersonModes[]{FP_MODE_INACTIVE, FP_MODE_UNARMED, FP_MODE_BOW, FP_MODE_MAGIC, FP_MODE_GRENADE};
    }

    static {
        rns = SFFirstPersonViewManager$FirstPersonModes.hey();
    }
}


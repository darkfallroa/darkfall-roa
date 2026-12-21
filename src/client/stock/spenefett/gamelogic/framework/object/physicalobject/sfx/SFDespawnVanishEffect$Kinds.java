// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.sfx;

final class SFDespawnVanishEffect$Kinds
extends Enum {
    public static final /* enum */ SFDespawnVanishEffect$Kinds MOUNT = new SFDespawnVanishEffect$Kinds("MOUNT", 0);
    public static final /* enum */ SFDespawnVanishEffect$Kinds WATER_VESSEL = new SFDespawnVanishEffect$Kinds("WATER_VESSEL", 1);
    public static final /* enum */ SFDespawnVanishEffect$Kinds LAND_VEHICLE = new SFDespawnVanishEffect$Kinds("LAND_VEHICLE", 2);
    private static final /* synthetic */ SFDespawnVanishEffect$Kinds[] cnzg;

    public static SFDespawnVanishEffect$Kinds[] values() {
        return (SFDespawnVanishEffect$Kinds[])cnzg.clone();
    }

    public static SFDespawnVanishEffect$Kinds valueOf(String string) {
        return Enum.valueOf(SFDespawnVanishEffect$Kinds.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDespawnVanishEffect$Kinds() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDespawnVanishEffect$Kinds[] xbh() {
        return new SFDespawnVanishEffect$Kinds[]{MOUNT, WATER_VESSEL, LAND_VEHICLE};
    }

    static {
        cnzg = SFDespawnVanishEffect$Kinds.xbh();
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.functionobject.combat;

final class SFAreaPickupSpawnerFO$SpawnerStates
extends Enum {
    public static final /* enum */ SFAreaPickupSpawnerFO$SpawnerStates AWAITING_SPAWN = new SFAreaPickupSpawnerFO$SpawnerStates("AWAITING_SPAWN", 0);
    public static final /* enum */ SFAreaPickupSpawnerFO$SpawnerStates SPAWN_CREATED = new SFAreaPickupSpawnerFO$SpawnerStates("SPAWN_CREATED", 1);
    public static final /* enum */ SFAreaPickupSpawnerFO$SpawnerStates SPAWN_PICKED_UP = new SFAreaPickupSpawnerFO$SpawnerStates("SPAWN_PICKED_UP", 2);
    private static final /* synthetic */ SFAreaPickupSpawnerFO$SpawnerStates[] nki;

    public static SFAreaPickupSpawnerFO$SpawnerStates[] values() {
        return (SFAreaPickupSpawnerFO$SpawnerStates[])nki.clone();
    }

    public static SFAreaPickupSpawnerFO$SpawnerStates valueOf(String string) {
        return Enum.valueOf(SFAreaPickupSpawnerFO$SpawnerStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAreaPickupSpawnerFO$SpawnerStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAreaPickupSpawnerFO$SpawnerStates[] fdf() {
        return new SFAreaPickupSpawnerFO$SpawnerStates[]{AWAITING_SPAWN, SPAWN_CREATED, SPAWN_PICKED_UP};
    }

    static {
        nki = SFAreaPickupSpawnerFO$SpawnerStates.fdf();
    }
}


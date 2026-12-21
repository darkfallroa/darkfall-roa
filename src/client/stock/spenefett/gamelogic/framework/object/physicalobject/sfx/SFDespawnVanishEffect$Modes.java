// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.sfx;

final class SFDespawnVanishEffect$Modes
extends Enum {
    public static final /* enum */ SFDespawnVanishEffect$Modes OFF = new SFDespawnVanishEffect$Modes("OFF", 0);
    public static final /* enum */ SFDespawnVanishEffect$Modes LOG = new SFDespawnVanishEffect$Modes("LOG", 1);
    public static final /* enum */ SFDespawnVanishEffect$Modes ON = new SFDespawnVanishEffect$Modes("ON", 2);
    private static final /* synthetic */ SFDespawnVanishEffect$Modes[] cnzh;

    public static SFDespawnVanishEffect$Modes[] values() {
        return (SFDespawnVanishEffect$Modes[])cnzh.clone();
    }

    public static SFDespawnVanishEffect$Modes valueOf(String string) {
        return Enum.valueOf(SFDespawnVanishEffect$Modes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDespawnVanishEffect$Modes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDespawnVanishEffect$Modes[] xbi() {
        return new SFDespawnVanishEffect$Modes[]{OFF, LOG, ON};
    }

    static {
        cnzh = SFDespawnVanishEffect$Modes.xbi();
    }
}


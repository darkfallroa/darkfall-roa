// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFComponentVitalstats$OptionType
extends Enum {
    public static final /* enum */ SFComponentVitalstats$OptionType CHARACTER = new SFComponentVitalstats$OptionType("CHARACTER", 0);
    public static final /* enum */ SFComponentVitalstats$OptionType HEALTH = new SFComponentVitalstats$OptionType("HEALTH", 1);
    public static final /* enum */ SFComponentVitalstats$OptionType STAMINA = new SFComponentVitalstats$OptionType("STAMINA", 2);
    public static final /* enum */ SFComponentVitalstats$OptionType MANA = new SFComponentVitalstats$OptionType("MANA", 3);
    public static final /* enum */ SFComponentVitalstats$OptionType ALIGNMENT = new SFComponentVitalstats$OptionType("ALIGNMENT", 4);
    public static final /* enum */ SFComponentVitalstats$OptionType MOUNT_NAME = new SFComponentVitalstats$OptionType("MOUNT_NAME", 5);
    public static final /* enum */ SFComponentVitalstats$OptionType MOUNT_HEALTH = new SFComponentVitalstats$OptionType("MOUNT_HEALTH", 6);
    public static final /* enum */ SFComponentVitalstats$OptionType MOUNT_STAMINA = new SFComponentVitalstats$OptionType("MOUNT_STAMINA", 7);
    private static final /* synthetic */ SFComponentVitalstats$OptionType[] atcs;

    public static SFComponentVitalstats$OptionType[] values() {
        return (SFComponentVitalstats$OptionType[])atcs.clone();
    }

    public static SFComponentVitalstats$OptionType valueOf(String string) {
        return Enum.valueOf(SFComponentVitalstats$OptionType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentVitalstats$OptionType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentVitalstats$OptionType[] nsa() {
        return new SFComponentVitalstats$OptionType[]{CHARACTER, HEALTH, STAMINA, MANA, ALIGNMENT, MOUNT_NAME, MOUNT_HEALTH, MOUNT_STAMINA};
    }

    static {
        atcs = SFComponentVitalstats$OptionType.nsa();
    }
}


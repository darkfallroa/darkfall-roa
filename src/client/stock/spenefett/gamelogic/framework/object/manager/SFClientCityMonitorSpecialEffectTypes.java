// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.manager;

public final class SFClientCityMonitorSpecialEffectTypes
extends Enum {
    public static final /* enum */ SFClientCityMonitorSpecialEffectTypes se_citymonitor_enter = new SFClientCityMonitorSpecialEffectTypes("se_citymonitor_enter", 0);
    public static final /* enum */ SFClientCityMonitorSpecialEffectTypes se_citymonitor_leave = new SFClientCityMonitorSpecialEffectTypes("se_citymonitor_leave", 1);
    public static final /* enum */ SFClientCityMonitorSpecialEffectTypes se_citymonitor_update = new SFClientCityMonitorSpecialEffectTypes("se_citymonitor_update", 2);
    private static SFClientCityMonitorSpecialEffectTypes[] ozi;
    private static final /* synthetic */ SFClientCityMonitorSpecialEffectTypes[] ozj;

    public static SFClientCityMonitorSpecialEffectTypes[] values() {
        return (SFClientCityMonitorSpecialEffectTypes[])ozj.clone();
    }

    public static SFClientCityMonitorSpecialEffectTypes valueOf(String string) {
        return Enum.valueOf(SFClientCityMonitorSpecialEffectTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClientCityMonitorSpecialEffectTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return ozi.length;
    }

    public static final SFClientCityMonitorSpecialEffectTypes getValueByOrdinal(int n) {
        return ozi[n];
    }

    private static /* synthetic */ SFClientCityMonitorSpecialEffectTypes[] fvr() {
        return new SFClientCityMonitorSpecialEffectTypes[]{se_citymonitor_enter, se_citymonitor_leave, se_citymonitor_update};
    }

    static {
        ozj = SFClientCityMonitorSpecialEffectTypes.fvr();
        ozi = (SFClientCityMonitorSpecialEffectTypes[])SFClientCityMonitorSpecialEffectTypes.class.getEnumConstants();
    }
}


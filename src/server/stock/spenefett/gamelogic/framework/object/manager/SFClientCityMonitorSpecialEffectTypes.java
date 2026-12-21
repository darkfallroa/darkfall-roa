// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.manager;

public enum SFClientCityMonitorSpecialEffectTypes {
    se_citymonitor_enter,
    se_citymonitor_leave,
    se_citymonitor_update;

    private static SFClientCityMonitorSpecialEffectTypes[] eft;

    public static final int getValueCount() {
        return eft.length;
    }

    public static final SFClientCityMonitorSpecialEffectTypes getValueByOrdinal(int n2) {
        return eft[n2];
    }

    static {
        eft = (SFClientCityMonitorSpecialEffectTypes[])SFClientCityMonitorSpecialEffectTypes.class.getEnumConstants();
    }
}


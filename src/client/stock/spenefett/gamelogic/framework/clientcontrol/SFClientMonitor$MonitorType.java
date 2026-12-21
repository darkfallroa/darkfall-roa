// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFClientMonitor$MonitorType
extends Enum {
    public static final /* enum */ SFClientMonitor$MonitorType MonitorTypeCFUNC = new SFClientMonitor$MonitorType("MonitorTypeCFUNC", 0);
    public static final /* enum */ SFClientMonitor$MonitorType MonitorTypePLOG = new SFClientMonitor$MonitorType("MonitorTypePLOG", 1);
    public static final SFClientMonitor$MonitorType[] VALUES;
    private static final /* synthetic */ SFClientMonitor$MonitorType[] dgd;

    public static SFClientMonitor$MonitorType[] values() {
        return (SFClientMonitor$MonitorType[])dgd.clone();
    }

    public static SFClientMonitor$MonitorType valueOf(String string) {
        return Enum.valueOf(SFClientMonitor$MonitorType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClientMonitor$MonitorType() {
        void var2_-1;
        void var1_-1;
    }

    public String toString() {
        switch (this.ordinal()) {
            case 0: {
                return "cfunc";
            }
            case 1: {
                return "plog";
            }
        }
        return null;
    }

    public static SFClientMonitor$MonitorType fromString(String string) {
        for (int i = 0; i < VALUES.length; ++i) {
            if (!VALUES[i].toString().equals(string)) continue;
            return SFClientMonitor$MonitorType.values()[i];
        }
        return null;
    }

    private static /* synthetic */ SFClientMonitor$MonitorType[] asg() {
        return new SFClientMonitor$MonitorType[]{MonitorTypeCFUNC, MonitorTypePLOG};
    }

    static {
        dgd = SFClientMonitor$MonitorType.asg();
        VALUES = SFClientMonitor$MonitorType.values();
    }
}


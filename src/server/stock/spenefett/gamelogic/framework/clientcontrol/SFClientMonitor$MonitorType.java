// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public enum SFClientMonitor$MonitorType {
    MonitorTypeCFUNC,
    MonitorTypePLOG;

    public static final SFClientMonitor$MonitorType[] VALUES;

    public String toString() {
        switch (this) {
            case MonitorTypeCFUNC: {
                return "cfunc";
            }
            case MonitorTypePLOG: {
                return "plog";
            }
        }
        return null;
    }

    public static SFClientMonitor$MonitorType fromString(String string) {
        for (int i2 = 0; i2 < VALUES.length; ++i2) {
            if (!VALUES[i2].toString().equals(string)) continue;
            return SFClientMonitor$MonitorType.values()[i2];
        }
        return null;
    }

    static {
        VALUES = SFClientMonitor$MonitorType.values();
    }
}


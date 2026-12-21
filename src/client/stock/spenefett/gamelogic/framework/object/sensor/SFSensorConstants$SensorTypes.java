// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.sensor;

public final class SFSensorConstants$SensorTypes
extends Enum {
    public static final /* enum */ SFSensorConstants$SensorTypes LIFE_SENSOR = new SFSensorConstants$SensorTypes("LIFE_SENSOR", 0);
    public static final /* enum */ SFSensorConstants$SensorTypes POSITION_SENSOR = new SFSensorConstants$SensorTypes("POSITION_SENSOR", 1);
    public static final /* enum */ SFSensorConstants$SensorTypes UNSPAWNABLE_SENSOR = new SFSensorConstants$SensorTypes("UNSPAWNABLE_SENSOR", 2);
    private static final /* synthetic */ SFSensorConstants$SensorTypes[] vpp;

    public static SFSensorConstants$SensorTypes[] values() {
        return (SFSensorConstants$SensorTypes[])vpp.clone();
    }

    public static SFSensorConstants$SensorTypes valueOf(String string) {
        return Enum.valueOf(SFSensorConstants$SensorTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSensorConstants$SensorTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static int getModeType(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        switch (sFSensorConstants$SensorTypes.ordinal()) {
            case 0: {
                return 3;
            }
        }
        return -1;
    }

    public static SFSensorConstants$SensorTypes getSensorType(int n) {
        if (n < 0 || n >= SFSensorConstants$SensorTypes.values().length) {
            return null;
        }
        return SFSensorConstants$SensorTypes.values()[n];
    }

    public static SFSensorConstants$SensorTypes getSensorType(String string) {
        if (string == null) {
            return null;
        }
        SFSensorConstants$SensorTypes[] sFSensorConstants$SensorTypesArray = SFSensorConstants$SensorTypes.values();
        int n = sFSensorConstants$SensorTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFSensorConstants$SensorTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFSensorConstants$SensorTypesArray[i];
        }
        return null;
    }

    private static /* synthetic */ SFSensorConstants$SensorTypes[] iiq() {
        return new SFSensorConstants$SensorTypes[]{LIFE_SENSOR, POSITION_SENSOR, UNSPAWNABLE_SENSOR};
    }

    static {
        vpp = SFSensorConstants$SensorTypes.iiq();
    }
}


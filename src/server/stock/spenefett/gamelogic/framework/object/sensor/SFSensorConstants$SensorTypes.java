// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.sensor;

public enum SFSensorConstants$SensorTypes {
    LIFE_SENSOR,
    POSITION_SENSOR,
    UNSPAWNABLE_SENSOR;


    public static int getModeType(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        switch (sFSensorConstants$SensorTypes) {
            case LIFE_SENSOR: {
                return 3;
            }
        }
        return -1;
    }

    public static SFSensorConstants$SensorTypes getSensorType(int n2) {
        if (n2 < 0 || n2 >= SFSensorConstants$SensorTypes.values().length) {
            return null;
        }
        return SFSensorConstants$SensorTypes.values()[n2];
    }

    public static SFSensorConstants$SensorTypes getSensorType(String string) {
        if (string == null) {
            return null;
        }
        SFSensorConstants$SensorTypes[] sFSensorConstants$SensorTypesArray = SFSensorConstants$SensorTypes.values();
        int n2 = sFSensorConstants$SensorTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSensorConstants$SensorTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSensorConstants$SensorTypesArray[i2];
        }
        return null;
    }
}


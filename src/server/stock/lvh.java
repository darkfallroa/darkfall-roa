// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;

public class lvh {
    public static cm LS(int n2) {
        SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes = SFSensorConstants$SensorTypes.getSensorType(n2);
        if (sFSensorConstants$SensorTypes == null) {
            return null;
        }
        return lvh.b(sFSensorConstants$SensorTypes);
    }

    public static cm b(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        switch (sFSensorConstants$SensorTypes) {
            case LIFE_SENSOR: {
                cry cry2 = new cry(sFSensorConstants$SensorTypes);
                cry2.bC(3);
                return cry2;
            }
            case POSITION_SENSOR: {
                bxx bxx2 = new bxx(sFSensorConstants$SensorTypes);
                return bxx2;
            }
            case UNSPAWNABLE_SENSOR: {
                dbk dbk2 = new dbk(sFSensorConstants$SensorTypes);
                return dbk2;
            }
        }
        return null;
    }
}


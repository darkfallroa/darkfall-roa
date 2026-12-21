// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;

public class dfp {
    public static dfo bvt(int n) {
        SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes = SFSensorConstants$SensorTypes.getSensorType(n);
        if (sFSensorConstants$SensorTypes == null) {
            return null;
        }
        return dfp.aab(sFSensorConstants$SensorTypes);
    }

    public static dfo aab(SFSensorConstants$SensorTypes sFSensorConstants$SensorTypes) {
        switch (sFSensorConstants$SensorTypes) {
            case LIFE_SENSOR: {
                dfn dfn2 = new dfn(sFSensorConstants$SensorTypes);
                dfn2.anu(3);
                return dfn2;
            }
            case POSITION_SENSOR: {
                dfm dfm2 = new dfm(sFSensorConstants$SensorTypes);
                return dfm2;
            }
            case UNSPAWNABLE_SENSOR: {
                dfr dfr2 = new dfr(sFSensorConstants$SensorTypes);
                return dfr2;
            }
        }
        return null;
    }
}


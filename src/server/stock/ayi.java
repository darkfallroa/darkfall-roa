// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;

class ayi {
    static final /* synthetic */ int[] bpF;

    static {
        bpF = new int[SFSensorConstants$SensorTypes.values().length];
        try {
            ayi.bpF[SFSensorConstants$SensorTypes.LIFE_SENSOR.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ayi.bpF[SFSensorConstants$SensorTypes.UNSPAWNABLE_SENSOR.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}


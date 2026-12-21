// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFGameTime$DayPeriods;

public final class SFAIConstants$SFAIVisionType
extends Enum {
    public static final /* enum */ SFAIConstants$SFAIVisionType NOCTURNAL = new SFAIConstants$SFAIVisionType("NOCTURNAL", 0);
    public static final /* enum */ SFAIConstants$SFAIVisionType MAGICVISION = new SFAIConstants$SFAIVisionType("MAGICVISION", 1);
    public static final /* enum */ SFAIConstants$SFAIVisionType DEFAULT = new SFAIConstants$SFAIVisionType("DEFAULT", 2);
    public static final /* enum */ SFAIConstants$SFAIVisionType LOW_LIGHT = new SFAIConstants$SFAIVisionType("LOW_LIGHT", 3);
    public static final List Values;
    private static final /* synthetic */ SFAIConstants$SFAIVisionType[] jas;

    public static SFAIConstants$SFAIVisionType[] values() {
        return (SFAIConstants$SFAIVisionType[])jas.clone();
    }

    public static SFAIConstants$SFAIVisionType valueOf(String string) {
        return Enum.valueOf(SFAIConstants$SFAIVisionType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIConstants$SFAIVisionType() {
        void var2_-1;
        void var1_-1;
    }

    public boolean isSpotted(float f, SFGameTime$DayPeriods sFGameTime$DayPeriods, float f2) {
        float f3 = 250.0f;
        float f4 = 50.0f;
        block0 : switch (this.ordinal()) {
            case 1: {
                switch (sFGameTime$DayPeriods) {
                    case MORNING: 
                    case DAY: {
                        break;
                    }
                    case EVENING: 
                    case NIGHT: {
                        f3 = (float)((double)f3 * 0.75);
                    }
                }
                break;
            }
            case 2: {
                switch (sFGameTime$DayPeriods) {
                    case MORNING: {
                        f3 = (float)((double)f3 * 0.8);
                        f4 = (float)((double)f4 * 0.5);
                        break;
                    }
                    case DAY: {
                        f4 = (float)((double)f4 * 0.5);
                        break;
                    }
                    case EVENING: {
                        f3 = (float)((double)f3 * 0.5);
                        f4 = (float)((double)f4 * 0.3);
                        break;
                    }
                    case NIGHT: {
                        f3 = (float)((double)f3 * 0.3);
                        f4 = (float)((double)f4 * 0.1);
                    }
                }
                break;
            }
            case 0: {
                switch (sFGameTime$DayPeriods) {
                    case MORNING: {
                        f3 = (float)((double)f3 * 0.5);
                        f4 = (float)((double)f4 * 0.3);
                        break;
                    }
                    case DAY: {
                        f3 = (float)((double)f3 * 0.3);
                        f4 = (float)((double)f4 * 0.1);
                        break;
                    }
                    case EVENING: {
                        f3 = (float)((double)f3 * 0.8);
                        f4 = (float)((double)f4 * 0.5);
                        break;
                    }
                    case NIGHT: {
                        f4 = (float)((double)f4 * 0.5);
                    }
                }
                break;
            }
            case 3: {
                switch (sFGameTime$DayPeriods) {
                    case MORNING: 
                    case DAY: {
                        f4 = (float)((double)f4 * 0.5);
                        break block0;
                    }
                    case EVENING: 
                    case NIGHT: {
                        f3 = (float)((double)f3 * 0.6);
                        f4 = (float)((double)f4 * 0.2);
                    }
                }
            }
        }
        if (f <= f4) {
            return true;
        }
        if (f >= f3) {
            return false;
        }
        double d = Math.sqrt((f - f4) / (f3 - f4));
        return !(SFAIConstants.dkv() * (double)f2 < d);
    }

    public static SFAIConstants$SFAIVisionType getValue(String string) {
        for (SFAIConstants$SFAIVisionType sFAIConstants$SFAIVisionType : Values) {
            if (!sFAIConstants$SFAIVisionType.toString().equalsIgnoreCase(string)) continue;
            return sFAIConstants$SFAIVisionType;
        }
        return DEFAULT;
    }

    private static /* synthetic */ SFAIConstants$SFAIVisionType[] dlc() {
        return new SFAIConstants$SFAIVisionType[]{NOCTURNAL, MAGICVISION, DEFAULT, LOW_LIGHT};
    }

    static {
        jas = SFAIConstants$SFAIVisionType.dlc();
        Values = Collections.unmodifiableList(Arrays.asList((SFAIConstants$SFAIVisionType[])SFAIConstants$SFAIVisionType.class.getEnumConstants()));
    }
}


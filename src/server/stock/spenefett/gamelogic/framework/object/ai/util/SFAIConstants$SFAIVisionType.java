// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.util.SFGameTime$DayPeriods;

public enum SFAIConstants$SFAIVisionType {
    NOCTURNAL,
    MAGICVISION,
    DEFAULT,
    LOW_LIGHT;

    public static final List Values;

    public boolean isSpotted(float f2, SFGameTime$DayPeriods sFGameTime$DayPeriods, float f3) {
        float f4 = 250.0f;
        float f5 = 50.0f;
        block0 : switch (this) {
            case MAGICVISION: {
                switch (sFGameTime$DayPeriods) {
                    case MORNING: 
                    case DAY: {
                        break;
                    }
                    case EVENING: 
                    case NIGHT: {
                        f4 = (float)((double)f4 * 0.75);
                    }
                }
                break;
            }
            case DEFAULT: {
                switch (sFGameTime$DayPeriods) {
                    case MORNING: {
                        f4 = (float)((double)f4 * 0.8);
                        f5 = (float)((double)f5 * 0.5);
                        break;
                    }
                    case DAY: {
                        f5 = (float)((double)f5 * 0.5);
                        break;
                    }
                    case EVENING: {
                        f4 = (float)((double)f4 * 0.5);
                        f5 = (float)((double)f5 * 0.3);
                        break;
                    }
                    case NIGHT: {
                        f4 = (float)((double)f4 * 0.3);
                        f5 = (float)((double)f5 * 0.1);
                    }
                }
                break;
            }
            case NOCTURNAL: {
                switch (sFGameTime$DayPeriods) {
                    case MORNING: {
                        f4 = (float)((double)f4 * 0.5);
                        f5 = (float)((double)f5 * 0.3);
                        break;
                    }
                    case DAY: {
                        f4 = (float)((double)f4 * 0.3);
                        f5 = (float)((double)f5 * 0.1);
                        break;
                    }
                    case EVENING: {
                        f4 = (float)((double)f4 * 0.8);
                        f5 = (float)((double)f5 * 0.5);
                        break;
                    }
                    case NIGHT: {
                        f5 = (float)((double)f5 * 0.5);
                    }
                }
                break;
            }
            case LOW_LIGHT: {
                switch (sFGameTime$DayPeriods) {
                    case MORNING: 
                    case DAY: {
                        f5 = (float)((double)f5 * 0.5);
                        break block0;
                    }
                    case EVENING: 
                    case NIGHT: {
                        f4 = (float)((double)f4 * 0.6);
                        f5 = (float)((double)f5 * 0.2);
                    }
                }
            }
        }
        if (f2 <= f5) {
            return true;
        }
        if (f2 >= f4) {
            return false;
        }
        double d2 = Math.sqrt((f2 - f5) / (f4 - f5));
        return !(hpf.btR() * (double)f3 < d2);
    }

    public static SFAIConstants$SFAIVisionType getValue(String string) {
        for (SFAIConstants$SFAIVisionType sFAIConstants$SFAIVisionType : Values) {
            if (!sFAIConstants$SFAIVisionType.toString().equalsIgnoreCase(string)) continue;
            return sFAIConstants$SFAIVisionType;
        }
        return DEFAULT;
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFAIConstants$SFAIVisionType.class.getEnumConstants()));
    }
}


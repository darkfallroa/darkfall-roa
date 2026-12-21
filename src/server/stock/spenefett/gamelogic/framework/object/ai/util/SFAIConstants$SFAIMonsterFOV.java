// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFAIConstants$SFAIMonsterFOV {
    FOV0(0.0),
    FOV180(1.5707963267948966),
    FOV270(2.356194490192345),
    FOV360(Math.PI),
    FOV90(0.7853981633974483);

    public static final List Values;
    private double foG;

    public static SFAIConstants$SFAIMonsterFOV getValue(int n2) {
        for (SFAIConstants$SFAIMonsterFOV sFAIConstants$SFAIMonsterFOV : Values) {
            if (!sFAIConstants$SFAIMonsterFOV.name().contains(Integer.toString(n2))) continue;
            return sFAIConstants$SFAIMonsterFOV;
        }
        return FOV180;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIConstants$SFAIMonsterFOV() {
        void var3_1;
        this.foG = var3_1;
    }

    public int getAngle() {
        switch (this) {
            case FOV180: {
                return 180;
            }
            case FOV270: {
                return 270;
            }
            case FOV360: {
                return 360;
            }
            case FOV90: {
                return 90;
            }
            case FOV0: {
                return 0;
            }
        }
        return -1;
    }

    public boolean isInFOV(float f2, float f3) {
        if (f2 < 3.0f) {
            return (double)f3 >= -this.foG && (double)f3 <= this.foG;
        }
        if (f2 > 250.0f) {
            return false;
        }
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        switch (this) {
            case FOV0: {
                return false;
            }
            case FOV180: {
                d2 = 30.0;
                d3 = 1.02;
                break;
            }
            case FOV270: {
                d2 = 10.0;
                d3 = 1.6;
                break;
            }
            case FOV360: {
                d2 = 3.0;
                d3 = 2.51;
                break;
            }
            case FOV90: {
                d2 = 300.0;
                d3 = 0.5;
            }
        }
        d4 = Math.atan(d2 / (double)f2) * d3;
        return (double)f3 >= -d4 && (double)f3 <= d4;
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFAIConstants$SFAIMonsterFOV.class.getEnumConstants()));
    }
}


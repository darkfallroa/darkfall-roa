// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFAIConstants$SFAIMonsterFOV
extends Enum {
    public static final /* enum */ SFAIConstants$SFAIMonsterFOV FOV0 = new SFAIConstants$SFAIMonsterFOV("FOV0", 0, 0.0);
    public static final /* enum */ SFAIConstants$SFAIMonsterFOV FOV180 = new SFAIConstants$SFAIMonsterFOV("FOV180", 1, 1.5707963267948966);
    public static final /* enum */ SFAIConstants$SFAIMonsterFOV FOV270 = new SFAIConstants$SFAIMonsterFOV("FOV270", 2, 2.356194490192345);
    public static final /* enum */ SFAIConstants$SFAIMonsterFOV FOV360 = new SFAIConstants$SFAIMonsterFOV("FOV360", 3, Math.PI);
    public static final /* enum */ SFAIConstants$SFAIMonsterFOV FOV90 = new SFAIConstants$SFAIMonsterFOV("FOV90", 4, 0.7853981633974483);
    public static final List Values;
    private double jaq;
    private static final /* synthetic */ SFAIConstants$SFAIMonsterFOV[] jar;

    public static SFAIConstants$SFAIMonsterFOV[] values() {
        return (SFAIConstants$SFAIMonsterFOV[])jar.clone();
    }

    public static SFAIConstants$SFAIMonsterFOV valueOf(String string) {
        return Enum.valueOf(SFAIConstants$SFAIMonsterFOV.class, string);
    }

    public static SFAIConstants$SFAIMonsterFOV getValue(int n) {
        for (SFAIConstants$SFAIMonsterFOV sFAIConstants$SFAIMonsterFOV : Values) {
            if (!sFAIConstants$SFAIMonsterFOV.name().contains(Integer.toString(n))) continue;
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
        void var2_-1;
        void var1_-1;
        this.jaq = var3_1;
    }

    public int getAngle() {
        switch (this.ordinal()) {
            case 1: {
                return 180;
            }
            case 2: {
                return 270;
            }
            case 3: {
                return 360;
            }
            case 4: {
                return 90;
            }
            case 0: {
                return 0;
            }
        }
        return -1;
    }

    public boolean isInFOV(float f, float f2) {
        if (f < 3.0f) {
            return (double)f2 >= -this.jaq && (double)f2 <= this.jaq;
        }
        if (f > 250.0f) {
            return false;
        }
        double d = 0.0;
        double d2 = 0.0;
        double d3 = 0.0;
        switch (this.ordinal()) {
            case 0: {
                return false;
            }
            case 1: {
                d = 30.0;
                d2 = 1.02;
                break;
            }
            case 2: {
                d = 10.0;
                d2 = 1.6;
                break;
            }
            case 3: {
                d = 3.0;
                d2 = 2.51;
                break;
            }
            case 4: {
                d = 300.0;
                d2 = 0.5;
            }
        }
        d3 = Math.atan(d / (double)f) * d2;
        return (double)f2 >= -d3 && (double)f2 <= d3;
    }

    private static /* synthetic */ SFAIConstants$SFAIMonsterFOV[] dlb() {
        return new SFAIConstants$SFAIMonsterFOV[]{FOV0, FOV180, FOV270, FOV360, FOV90};
    }

    static {
        jar = SFAIConstants$SFAIMonsterFOV.dlb();
        Values = Collections.unmodifiableList(Arrays.asList((SFAIConstants$SFAIMonsterFOV[])SFAIConstants$SFAIMonsterFOV.class.getEnumConstants()));
    }
}


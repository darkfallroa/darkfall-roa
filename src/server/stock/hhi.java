// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants$RadiusTypes;

public class hhi {
    public static final int hXJ = 5;
    public static final float hXK = 25.0f;
    public static final float hXL = 50.0f;
    public static final float hXM = 75.0f;
    public static final float hXN = 100.0f;
    public static final float hXO = 100.0f;
    public static final int hXP = 4;
    public static final float hXQ = 30.0f;
    private static final float[][] hXR = new float[][]{{0.5f, 0.5f, 0.5f, 0.5f, 1.0f}, {1.5f, 1.5f, 1.75f, 2.0f, 3.0f}, {3.0f, 4.0f, 5.0f, 6.0f, 8.0f}, {3.0f, 6.0f, 9.0f, 12.0f, 16.0f}};

    public static int hd(float f2) {
        if (f2 < 1.0f || f2 > 100.0f) {
            dkh.c(5, "SFSkillPowerConstants", "getPowerGroup() SkillLevel is invalid.");
            return -1;
        }
        if (f2 < 25.0f) {
            return 0;
        }
        if (f2 < 50.0f) {
            return 1;
        }
        if (f2 < 75.0f) {
            return 2;
        }
        if (f2 < 100.0f) {
            return 3;
        }
        return 4;
    }

    public static float a(SFSkillPowerConstants$RadiusTypes sFSkillPowerConstants$RadiusTypes, float f2) {
        if (sFSkillPowerConstants$RadiusTypes == null) {
            dkh.c(5, "SFSkillPowerConstants", "getRadius() RadiusType is null.");
            return 0.0f;
        }
        int n2 = hhi.hd(f2);
        if (n2 < 0) {
            dkh.c(5, "SFSkillPowerConstants", "getRadius() Power is invalid.");
            return 0.0f;
        }
        return hXR[sFSkillPowerConstants$RadiusTypes.ordinal()][n2];
    }

    public static float zj(int n2) {
        switch (n2) {
            case 1: {
                return 24.0f;
            }
            case 2: {
                return 49.0f;
            }
            case 3: {
                return 74.0f;
            }
            case 4: {
                return 99.0f;
            }
            case 5: {
                return 100.0f;
            }
        }
        dkh.c(5, "SFSkillPowerConstants", "getSkillLevel() Invalid powergroup provided: " + n2);
        return 0.0f;
    }

    public static boolean t(float f2, float f3) {
        int n2;
        int n3 = hhi.hd(f2);
        return n3 < (n2 = hhi.hd(f3));
    }

    public static boolean u(float f2, float f3) {
        float f4 = (float)Math.floor(f2);
        float f5 = (float)Math.floor(f3);
        float f6 = f5 - f4;
        return f6 >= 0.999995f;
    }

    public static boolean he(float f2) {
        return hhi.hd(f2) == 4;
    }

    private hhi() {
    }
}


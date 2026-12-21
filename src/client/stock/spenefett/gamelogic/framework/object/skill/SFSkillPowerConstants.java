// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants$RadiusTypes;

public class SFSkillPowerConstants {
    public static final int www = 5;
    public static final float wwx = 20.0f;
    public static final float wwy = 40.0f;
    public static final float wwz = 60.0f;
    public static final float wxa = 80.0f;
    public static final float wxb = 100.0f;
    public static final float wxc = 100.0f;
    public static final int wxd = 5;
    public static final float wxe = 30.0f;
    private static final float[][] wxf = new float[][]{{0.125f, 0.25f, 0.25f, 0.25f, 0.25f, 0.25f}, {0.25f, 0.5f, 0.5f, 0.5f, 0.5f, 0.55f}, {1.0f, 1.5f, 1.5f, 1.75f, 2.0f, 2.2f}, {3.0f, 3.5f, 4.0f, 4.25f, 4.5f, 5.0f}, {2.5f, 3.0f, 6.0f, 9.0f, 12.0f, 13.2f}, {5.0f, 8.0f, 11.0f, 14.0f, 17.0f, 20.0f}};

    public static int ala(float f) {
        if (f < 1.0f) {
            nhv.aav(5, "SFSkillPowerConstants", "getPowerGroup() SkillLevel is invalid.");
            return 0;
        }
        if (f > 100.0f) {
            float f2 = f;
            f = 100.0f;
            nhv.aav(5, "SFSkillPowerConstants", "getPowerGroup(): Defaulting to max level.  Old level: " + f2);
        }
        if (f < 20.0f) {
            return 0;
        }
        if (f < 40.0f) {
            return 1;
        }
        if (f < 60.0f) {
            return 2;
        }
        if (f < 80.0f) {
            return 3;
        }
        if (f < 100.0f) {
            return 4;
        }
        return 5;
    }

    public static float aaa(SFSkillPowerConstants$RadiusTypes sFSkillPowerConstants$RadiusTypes, float f) {
        if (sFSkillPowerConstants$RadiusTypes == null) {
            nhv.aav(5, "SFSkillPowerConstants", "getRadius() RadiusType is null.");
            return 0.0f;
        }
        int n = SFSkillPowerConstants.ala(f);
        if (n < 0) {
            nhv.aav(5, "SFSkillPowerConstants", "getRadius() Power is invalid.");
            return 0.0f;
        }
        return wxf[sFSkillPowerConstants$RadiusTypes.ordinal()][n];
    }

    public static float bxz(int n) {
        switch (n) {
            case 1: {
                return 19.0f;
            }
            case 2: {
                return 39.0f;
            }
            case 3: {
                return 59.0f;
            }
            case 4: {
                return 79.0f;
            }
            case 5: {
                return 100.0f;
            }
        }
        nhv.aav(5, "SFSkillPowerConstants", "getSkillLevel() Invalid powergroup provided: " + n);
        return 0.0f;
    }

    public static boolean aav(float f, float f2) {
        return Math.floor(f2) % 10.0 == 0.0 && Math.floor(f) % 10.0 != 0.0;
    }

    public static boolean aaw(float f, float f2) {
        int n;
        int n2 = SFSkillPowerConstants.ala(f);
        return n2 < (n = SFSkillPowerConstants.ala(f2));
    }

    public static boolean aax(float f, float f2) {
        float f3 = (float)Math.floor(f);
        float f4 = (float)Math.floor(f2);
        float f5 = f4 - f3;
        return f5 >= 0.999995f;
    }

    public static boolean alb(float f) {
        return SFSkillPowerConstants.ala(f) == 5;
    }

    private SFSkillPowerConstants() {
    }
}


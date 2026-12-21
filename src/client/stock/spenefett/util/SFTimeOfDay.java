// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFTimeOfDay$Phase;

public final class SFTimeOfDay {
    public static final float cykb = 5.0f;
    public static final float cykc = 7.0f;
    public static final float cykd = 17.0f;
    public static final float cyke = 19.0f;
    private static final int cykf = 3600;
    private static volatile int cykg = -1;

    private SFTimeOfDay() {
    }

    public static void fsh(int n) {
        cykg = n;
    }

    public static int yrt() {
        return cykg;
    }

    public static SFTimeOfDay$Phase bhh(float f) {
        if (f < 0.0f || f >= 24.0f) {
            return SFTimeOfDay$Phase.DAY;
        }
        if (f >= 5.0f && f < 7.0f) {
            return SFTimeOfDay$Phase.DAWN;
        }
        if (f >= 7.0f && f < 17.0f) {
            return SFTimeOfDay$Phase.DAY;
        }
        if (f >= 17.0f && f < 19.0f) {
            return SFTimeOfDay$Phase.DUSK;
        }
        return SFTimeOfDay$Phase.NIGHT;
    }

    public static SFTimeOfDay$Phase yru() {
        return SFTimeOfDay.fsi(cykg);
    }

    public static SFTimeOfDay$Phase fsi(int n) {
        return n < 0 ? null : SFTimeOfDay.bhh((float)n / 3600.0f);
    }

    public static SFTimeOfDay$Phase aaa(SFTimeOfDay$Phase sFTimeOfDay$Phase) {
        switch (sFTimeOfDay$Phase.ordinal()) {
            case 0: {
                return SFTimeOfDay$Phase.DAY;
            }
            case 1: {
                return SFTimeOfDay$Phase.DUSK;
            }
            case 2: {
                return SFTimeOfDay$Phase.NIGHT;
            }
        }
        return SFTimeOfDay$Phase.DAWN;
    }

    private static float aab(SFTimeOfDay$Phase sFTimeOfDay$Phase) {
        switch (sFTimeOfDay$Phase.ordinal()) {
            case 0: {
                return 5.0f;
            }
            case 1: {
                return 7.0f;
            }
            case 2: {
                return 17.0f;
            }
        }
        return 19.0f;
    }

    public static int yrv() {
        return SFTimeOfDay.fsj(cykg);
    }

    private static int fsj(int n) {
        if (n < 0) {
            return -1;
        }
        SFTimeOfDay$Phase sFTimeOfDay$Phase = SFTimeOfDay.bhh((float)n / 3600.0f);
        int n2 = Math.round(SFTimeOfDay.aab(SFTimeOfDay.aaa(sFTimeOfDay$Phase)) * 3600.0f);
        int n3 = n2 - n;
        if (n3 <= 0) {
            n3 += 86400;
        }
        return n3;
    }

    public static double yrw() {
        return SFTimeOfDay.fsk(cykg);
    }

    public static double fsk(int n) {
        int n2 = SFTimeOfDay.fsj(n);
        double d = SFDarkfallConfig.bpzt;
        if (n2 < 0 || d <= 0.0) {
            return -1.0;
        }
        return (double)n2 / d;
    }
}


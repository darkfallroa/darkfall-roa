// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.services;

import dfhost.quests.QuestPortalPlacement;
import dfhost.services.FallProbe;
import dfhost.services.Ground;
import dfhost.terrain.StaticWorld;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class DeployProbe {
    public static final float SEA_LEVEL = 214.84f;
    public static final float MOUNT_MAX = DeployProbe.prop("dfhost.deploy.mountMax", 18.0f);
    public static final float SHIP_MAX = DeployProbe.prop("dfhost.deploy.shipMax", 150.0f);
    public static final float MARGIN = DeployProbe.prop("dfhost.deploy.shipMargin", 4.0f);
    public static final String MSG_NOT_WATER = "Ships can only be launched in water - aim at the water.";
    public static final String MSG_SMALL = "Not enough open water here for this ship - aim at open water.";
    static long staticWaitMs = 0L;
    static final Map<String, Hull> HULLS = new HashMap<String, Hull>();

    private DeployProbe() {
    }

    static StaticWorld.Hit staticRay(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        if (staticWaitMs > 0L) {
            return Ground.staticRay(f, f2, f3, f4, f5, f6, f7, staticWaitMs);
        }
        return Ground.staticRay(f, f2, f3, f4, f5, f6, f7, new boolean[1]);
    }

    private static float prop(String string, float f) {
        try {
            return Float.parseFloat(System.getProperty(string, Float.toString(f)));
        }
        catch (Throwable throwable) {
            return f;
        }
    }

    private static void hull(String string, String string2, float f, float f2, float f3, float f4, float f5) {
        HULLS.put(string.toLowerCase(Locale.ROOT), new Hull(string2, f, f2, f3, f4, f5));
    }

    static Hull hullOf(String string) {
        Hull hull = string == null ? null : HULLS.get(string.toLowerCase(Locale.ROOT));
        return hull != null ? hull : new Hull("default", -6.0f, 6.0f, -20.0f, 20.0f, 3.0f);
    }

    public static float[] hullBox(String string) {
        Hull hull = DeployProbe.hullOf(string);
        return new float[]{hull.x0, hull.x1, hull.z0, hull.z1, hull.draft};
    }

    private static float firstSolid(float f, float f2, float f3, float f4, float f5, float f6, float f7, float[] fArray) {
        float f8 = Float.NaN;
        try {
            float f9 = Ground.terrainRay(f, f2, f3, f4, f5, f6, 0.05f, f7, false, null);
            if (!Float.isNaN(f9)) {
                f8 = f9;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            StaticWorld.Hit hit2 = DeployProbe.staticRay(f, f2, f3, f4, f5, f6, f7);
            if (hit2 != null && hit2.t >= 0.0f && (Float.isNaN(f8) || hit2.t < f8)) {
                f8 = hit2.t;
                if (fArray != null) {
                    fArray[0] = hit2.ny;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return f8;
    }

    private static float firstLiquid(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        try {
            return Ground.terrainRay(f, f2, f3, f4, f5, f6, 0.05f, f7, true, null);
        }
        catch (Throwable throwable) {
            return Float.NaN;
        }
    }

    private static boolean clear(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f4 - f;
        float f8 = f5 - f2;
        float f9 = f6 - f3;
        float f10 = (float)Math.sqrt(f7 * f7 + f8 * f8 + f9 * f9);
        if (f10 < 0.5f) {
            return true;
        }
        float f11 = DeployProbe.firstSolid(f, f2, f3, f7 /= f10, f8 /= f10, f9 /= f10, f10 - 0.3f, null);
        return Float.isNaN(f11);
    }

    private static float water(float f, float f2) {
        return Ground.liquidHeight(f, f2);
    }

    public static float[] npcPortal(float f, float f2, float f3, float f4, float f5, float f6, float f7, int n, float f8) {
        return QuestPortalPlacement.pick(f, f2, f3, f4, f5, f6, f7, n, f8, new QuestPortalPlacement.World(){

            @Override
            public float floor(float f, float f2, float f3) {
                int[] nArray = new int[2];
                float f4 = FallProbe.support(f, f2, f3, 0.5f, 2.0f, nArray);
                float f5 = DeployProbe.water(f, f3);
                return nArray[1] != 0 || !Float.isNaN(f5) && f5 - f4 > 0.3f ? Float.NaN : f4;
            }

            @Override
            public boolean clear(float f, float f2, float f3, float f4, float f5, float f6) {
                return DeployProbe.clear(f, f2 + 1.1f, f3, f4, f5 + 1.1f, f6) && Float.isNaN(DeployProbe.firstSolid(f4, f5 + 0.15f, f6, 0.0f, 1.0f, 0.0f, 2.8f, null));
            }
        });
    }

    public static Result mount(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        Result result = new Result();
        float f10 = DeployProbe.firstSolid(f, f2, f3, f4, f5, f6, f9, null);
        float f11 = DeployProbe.firstLiquid(f, f2, f3, f4, f5, f6, f9);
        float f12 = f9;
        String string = "max";
        if (!Float.isNaN(f10) && f10 < f12) {
            f12 = f10;
            string = "ground";
        }
        if (!Float.isNaN(f11) && f11 < f12) {
            f12 = f11;
            string = "water";
        }
        if (!"max".equals(string)) {
            f12 = Math.max(0.0f, f12 - 0.8f);
        }
        float f13 = f + f4 * f12 - f;
        float f14 = f3 + f6 * f12 - f3;
        float f15 = (float)Math.sqrt(f13 * f13 + f14 * f14);
        float f16 = f2 + f5 * f12;
        f15 = Math.max(2.5f, Math.min(f9, f15));
        int[] nArray = new int[2];
        for (float f17 = f15; f17 >= 2.499f; f17 -= 1.0f) {
            float f18;
            float f19 = f + f7 * f17;
            float f20 = f3 + f8 * f17;
            float f21 = f15 > 0.0f ? f17 / f15 : 1.0f;
            float f22 = Math.min(f2 + (f16 - f2) * f21, f2 + 1.0f);
            float f23 = FallProbe.support(f19, f22, f20, 0.5f, 60.0f, nArray);
            if (Float.isNaN(f23) || !Float.isNaN(f18 = DeployProbe.water(f19, f20)) && f18 - f23 > 1.4f || !DeployProbe.clear(f, f2, f3, f19, f23 + 1.2f, f20)) continue;
            result.ok = true;
            result.x = f19;
            result.y = f23 + 0.05f;
            result.z = f20;
            result.note = String.format(Locale.ROOT, "mount aim=%s t=%.1f -> h=%.1f (wanted %.1f) at (%.2f, %.2f, %.2f) src=%s", string, Float.valueOf(f12), Float.valueOf(f17), Float.valueOf(f15), Float.valueOf(result.x), Float.valueOf(result.y), Float.valueOf(result.z), FallProbe.sourceName(nArray[0]));
            return result;
        }
        result.note = String.format(Locale.ROOT, "mount aim=%s t=%.1f: no free spot in front, old position kept", string, Float.valueOf(f12));
        return result;
    }

    public static Result ship(String string, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10;
        String string2;
        float f11;
        float f12;
        Result result = new Result();
        float f13 = DeployProbe.firstSolid(f, f2, f3, f4, f5, f6, f9, null);
        float f14 = DeployProbe.firstLiquid(f, f2, f3, f4, f5, f6, f9);
        if (!Float.isNaN(f14) && (Float.isNaN(f13) || f14 <= f13 + 0.05f)) {
            f12 = f + f4 * f14;
            f11 = f3 + f6 * f14;
            string2 = "water";
            f10 = DeployProbe.water(f12, f11);
            if (Float.isNaN(f10)) {
                f10 = f2 + f5 * f14;
            }
        } else {
            if (!Float.isNaN(f13)) {
                result.refusal = MSG_NOT_WATER;
                result.note = String.format(Locale.ROOT, "ship %s refused: aim hits land/object at t=%.1f (%.1f, %.1f, %.1f)", string, Float.valueOf(f13), Float.valueOf(f + f4 * f13), Float.valueOf(f2 + f5 * f13), Float.valueOf(f3 + f6 * f13));
                return result;
            }
            f12 = f + f4 * f9;
            f11 = f3 + f6 * f9;
            string2 = "max";
            f10 = DeployProbe.water(f12, f11);
            float f15 = FallProbe.terrainTop(f12, f11);
            if (Float.isNaN(f10) || !Float.isNaN(f15) && f15 >= f10) {
                result.refusal = MSG_NOT_WATER;
                result.note = String.format(Locale.ROOT, "ship %s refused: no water under the aim end (%.1f, %.1f) liquid=%.2f terrain=%.2f", string, Float.valueOf(f12), Float.valueOf(f11), Float.valueOf(f10), Float.valueOf(f15));
                return result;
            }
        }
        Hull hull = DeployProbe.hullOf(string);
        String string3 = null;
        String string4 = null;
        float f16 = 0.0f;
        float f17 = Math.max(0.0f, -hull.z0 + MARGIN);
        while (true) {
            float f18;
            if (f16 > f17) {
                f16 = f17;
            }
            float f19 = f12 + f7 * f16;
            float f20 = f11 + f8 * f16;
            float f21 = f18 = f16 == 0.0f ? f10 : DeployProbe.water(f19, f20);
            if (Float.isNaN(f18)) {
                f18 = f10;
            }
            string3 = DeployProbe.footprint(hull, f19, f18, f20, f7, f8);
            if (string4 == null) {
                string4 = string3;
            }
            if (string3 == null) {
                f12 = f19;
                f11 = f20;
                f10 = f18;
                break;
            }
            if (f16 >= f17) break;
            f16 += 2.0f;
        }
        if (string3 != null) {
            string3 = string4;
            result.refusal = MSG_SMALL;
            result.note = String.format(Locale.ROOT, "ship %s (%s) refused at (%.2f, %.2f, %.2f) aim=%s: %s", string, hull.model, Float.valueOf(f12), Float.valueOf(f10), Float.valueOf(f11), string2, string3);
            return result;
        }
        result.ok = true;
        result.x = f12;
        result.y = f10;
        result.z = f11;
        result.note = String.format(Locale.ROOT, "ship %s (%s %.0fx%.0f m, draft %.1f) at (%.2f, %.2f, %.2f) aim=%s slid %.0f m", string, hull.model, Float.valueOf(hull.x1 - hull.x0), Float.valueOf(hull.z1 - hull.z0), Float.valueOf(hull.draft), Float.valueOf(f12), Float.valueOf(f10), Float.valueOf(f11), string2, Float.valueOf(f16));
        return result;
    }

    static String footprint(Hull hull, float f, float f2, float f3, float f4, float f5) {
        float f6 = f5;
        float f7 = -f4;
        float f8 = hull.x0 - MARGIN;
        float f9 = hull.x1 + MARGIN;
        float f10 = hull.z0 - MARGIN;
        float f11 = hull.z1 + MARGIN;
        int n = Math.max(2, (int)Math.ceil((f9 - f8) / 3.0f) + 1);
        int n2 = Math.max(2, (int)Math.ceil((f11 - f10) / 3.0f) + 1);
        float f12 = hull.draft + 0.5f;
        int n3 = 0;
        for (int i = 0; i < n; ++i) {
            float f13 = f8 + (f9 - f8) * (float)i / (float)(n - 1);
            for (int j = 0; j < n2; ++j) {
                float f14 = f10 + (f11 - f10) * (float)j / (float)(n2 - 1);
                float f15 = f + f6 * f13 + f4 * f14;
                float f16 = f3 + f7 * f13 + f5 * f14;
                ++n3;
                float f17 = DeployProbe.water(f15, f16);
                if (Float.isNaN(f17)) {
                    return DeployProbe.fmt("no water", f15, f16, f13, f14, f17, Float.NaN, n3);
                }
                if (Math.abs(f17 - 214.84f) > 1.0f) {
                    return DeployProbe.fmt("liquid not at sea level (pond / lake)", f15, f16, f13, f14, f17, Float.NaN, n3);
                }
                float f18 = FallProbe.terrainTop(f15, f16);
                if (!Float.isNaN(f18) && f18 > f17 - f12) {
                    return DeployProbe.fmt("too shallow (needs " + String.format(Locale.ROOT, "%.1f", Float.valueOf(f12)) + " m)", f15, f16, f13, f14, f17, f18, n3);
                }
                float f19 = f17 + 15.0f;
                try {
                    StaticWorld.Hit hit2 = DeployProbe.staticRay(f15, f19, f16, 0.0f, -1.0f, 0.0f, 15.0f + f12);
                    if (hit2 == null) continue;
                    return DeployProbe.fmt("static object " + hit2.object, f15, f16, f13, f14, f17, f18, n3);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        return null;
    }

    private static String fmt(String string, float f, float f2, float f3, float f4, float f5, float f6, int n) {
        return String.format(Locale.ROOT, "%s at (%.1f, %.1f) hull-local (%.1f, %.1f) liquid=%.2f floor=%.2f, sample %d", string, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5), Float.valueOf(f6), n);
    }

    public static float[] forward(float f, float f2, float f3, float f4) {
        float[] fArray;
        float f5;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 1.0f;
        float f9 = f * f + f2 * f2 + f3 * f3 + f4 * f4;
        if (f9 > 1.0E-6f) {
            f5 = (float)(1.0 / Math.sqrt(f9));
            f4 *= f5;
            float f10 = (f2 *= f5) * f8 - (f3 *= f5) * f7;
            float f11 = f3 * f6 - (f *= f5) * f8;
            float f12 = f * f7 - f2 * f6;
            float f13 = f2 * f12 - f3 * f11;
            float f14 = f3 * f10 - f * f12;
            float f15 = f * f11 - f2 * f10;
            f6 += 2.0f * (f4 * f10 + f13);
            f7 += 2.0f * (f4 * f11 + f14);
            f8 += 2.0f * (f4 * f12 + f15);
        }
        if ((f5 = (float)Math.sqrt(f6 * f6 + f7 * f7 + f8 * f8)) < 1.0E-6f) {
            float[] fArray2 = new float[3];
            fArray2[0] = 0.0f;
            fArray2[1] = 0.0f;
            fArray = fArray2;
            fArray2[2] = 1.0f;
        } else {
            float[] fArray3 = new float[3];
            fArray3[0] = f6 / f5;
            fArray3[1] = f7 / f5;
            fArray = fArray3;
            fArray3[2] = f8 / f5;
        }
        return fArray;
    }

    public static void main(String[] stringArray) {
        float f = Float.parseFloat(stringArray[0]);
        float f2 = Float.parseFloat(stringArray[1]);
        float f3 = Float.parseFloat(stringArray[2]);
        double d = Math.toRadians(Double.parseDouble(stringArray[3]));
        double d2 = Math.toRadians(Double.parseDouble(stringArray[4]));
        float f4 = (float)(Math.sin(d) * Math.cos(d2));
        float f5 = (float)(-Math.sin(d2));
        float f6 = (float)(Math.cos(d) * Math.cos(d2));
        float f7 = (float)Math.sin(d);
        float f8 = (float)Math.cos(d);
        Ground.world();
        staticWaitMs = 5000L;
        Result result = stringArray.length > 5 ? DeployProbe.ship(stringArray[5], f, f2, f3, f4, f5, f6, f7, f8, SHIP_MAX) : DeployProbe.mount(f, f2, f3, f4, f5, f6, f7, f8, MOUNT_MAX);
        System.out.println((result.ok ? "OK " : "REFUSED ") + result.note + (result.refusal != null ? " | " + result.refusal : ""));
    }

    static {
        DeployProbe.hull("r_Raft_01", "all_boat_playercontrolled_raft_01", -2.78f, 2.78f, -3.99f, 2.94f, 0.99f);
        DeployProbe.hull("r_Small Ship_01", "boat_playercontrolled_small_01", -1.94f, 1.92f, -7.13f, 6.75f, 1.64f);
        DeployProbe.hull("r_Ship_01", "all_boat_playercontrolled_03", -2.14f, 2.13f, -11.27f, 10.11f, 2.2f);
        DeployProbe.hull("r_Ship_02", "all_boat_playercontrolled_02", -4.11f, 4.1f, -12.77f, 11.64f, 2.83f);
        DeployProbe.hull("r_Ship_03", "all_boat_playercontrolled_04", -4.5f, 4.5f, -17.62f, 15.59f, 1.74f);
        DeployProbe.hull("r_Ship_04", "all_boat_playercontrolled_01", -4.26f, 4.26f, -16.74f, 16.92f, 2.92f);
        DeployProbe.hull("r_Ship_05", "all_boat_playercontrolled_raft_large_01", -9.37f, 9.4f, -41.25f, 24.79f, 4.52f);
        DeployProbe.hull("r_Ship_06", "all_boat_playercontrolled_raft_large_02", -14.81f, 15.3f, -30.23f, 24.01f, 4.49f);
        DeployProbe.hull("r_Ship_07", "all_boat_playercontrolled_raft_large_03", -12.41f, 12.69f, -29.52f, 27.48f, 4.89f);
        DeployProbe.hull("r_Medium Ship_01", "all_boat_playercontrolled_medium_junk_01", -5.43f, 5.43f, -21.22f, 20.32f, 3.06f);
        DeployProbe.hull("r_Warship_01", "all_boat_playercontrolled_medium_warship_02", -8.63f, 8.63f, -50.37f, 37.08f, 7.39f);
        DeployProbe.hull("r_Warship_02", "all_boat_playercontrolled_medium_warship_01", -7.68f, 7.79f, -41.07f, 38.42f, 7.76f);
        DeployProbe.hull("r_Warship_03", "all_boat_playercontrolled_medium_warship_03", -7.05f, 6.95f, -36.47f, 28.11f, 7.14f);
        DeployProbe.hull("r_Warship_04", "all_boat_playercontrolled_warship_01", -9.05f, 9.05f, -47.98f, 45.11f, 9.85f);
    }

    static final class Hull {
        final float x0;
        final float x1;
        final float z0;
        final float z1;
        final float draft;
        final String model;

        Hull(String string, float f, float f2, float f3, float f4, float f5) {
            this.model = string;
            this.x0 = f;
            this.x1 = f2;
            this.z0 = f3;
            this.z1 = f4;
            this.draft = f5;
        }
    }

    public static final class Result {
        public boolean ok;
        public float x;
        public float y;
        public float z;
        public String refusal;
        public String note;
    }
}


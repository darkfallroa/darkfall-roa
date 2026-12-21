// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public final class rkj {
    public static boolean Enabled = true;
    public static boolean cnjo = true;
    public static float cnjp = 3.0f;
    public static final float cnjq = 2.0f;
    public static final float cnjr = 30.0f;
    private static final String cnjs = "se_telegraph_outline";
    private static final String cnjt = "se_telegraph_fill";
    private static final String[] cnju = new String[]{"s_Wall of Fire", "s_Volcano", "s_Acid Rain", "s_Toxic Rain", "s_Ice Storm", "s_Thunderstorm", "s_Flames of Vengeance", "s_Death Fog"};
    private static int[] cnjv = null;
    private static final Set cnjw = Collections.synchronizedSet(new HashSet());
    private static final Map cnjx = Collections.synchronizedMap(new HashMap());
    private static final Map cnjy = Collections.synchronizedMap(new HashMap());
    private static final Map cnjz = Collections.synchronizedMap(new HashMap());
    private static final Map cnka = Collections.synchronizedMap(new HashMap());

    private rkj() {
    }

    public static float aaa(ekm ekm2, SFGUID sFGUID, fnj fnj2) {
        if (!Enabled || ekm2 == null || sFGUID == null || fnj2 == null) {
            return 0.0f;
        }
        if (!rkj.aaa(fnj2)) {
            return 0.0f;
        }
        if (fnj2.Position == null) {
            return rkj.aaa(fnj2, "no position");
        }
        if (fnj2.Radius < 2.0f) {
            return rkj.aaa(fnj2, "radius " + fnj2.Radius + " below MIN_RADIUS 2.0");
        }
        if (fnj2.Radius > 30.0f) {
            return rkj.aaa(fnj2, "radius " + fnj2.Radius + " above MAX_RADIUS 30.0");
        }
        if (!rkj.eym(fnj2.hjm)) {
            return rkj.aaa(fnj2, "skill is not allow-listed");
        }
        float f = cnjp;
        if (f <= 0.0f) {
            return rkj.aaa(fnj2, "lead is zero");
        }
        if (!rkj.aaa(ekm2, sFGUID, cnjs, fnj2.Position, fnj2.Radius, f)) {
            return rkj.aaa(fnj2, "outline effect could not be started");
        }
        rkj.aaa(ekm2, sFGUID, cnjt, fnj2.Position, fnj2.Radius, f);
        if (cnjo) {
            nhv.aav(2, "SFTelegraph", "telegraph: YES radius=" + fnj2.Radius + " lead=" + f + "s at " + String.valueOf(fnj2.Position));
        }
        return f;
    }

    public static boolean aaa(int n, boolean bl, SFGUID sFGUID) {
        if (!Enabled) {
            if (cnjo) {
                nhv.aav(2, "SFTelegraph", "telegraph: NO (the system is switched off)");
            }
            return false;
        }
        if (!rkj.eym(n)) {
            return false;
        }
        if (!bl && !rkj.bvf(sFGUID)) {
            if (cnjo) {
                nhv.aav(2, "SFTelegraph", "telegraph: NO (caster is not a monster and has not typed /telegraph_me)");
            }
            return false;
        }
        return true;
    }

    public static boolean bve(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (cnjw.remove(sFGUID)) {
            return false;
        }
        cnjw.add(sFGUID);
        return true;
    }

    private static boolean bvf(SFGUID sFGUID) {
        return sFGUID != null && !cnjw.isEmpty() && cnjw.contains(sFGUID);
    }

    public static void aac(SFGUID sFGUID, SFVector3 sFVector3, float f) {
        if (sFGUID == null || sFVector3 == null) {
            return;
        }
        cnjz.put(sFGUID, new SFVector3(sFVector3));
        cnka.put(sFGUID, Float.valueOf(f));
    }

    public static String aap(SFGUID sFGUID, SFVector3 sFVector3) {
        if (sFGUID == null || sFVector3 == null) {
            return "[Dev] No position.";
        }
        SFVector3 sFVector32 = (SFVector3)cnjz.get(sFGUID);
        Float f = (Float)cnka.get(sFGUID);
        if (sFVector32 == null || f == null) {
            return "[Dev] No telegraph_test centre yet - run /telegraph_test <radius> first.";
        }
        float f2 = sFVector3.x - sFVector32.x;
        float f3 = sFVector3.z - sFVector32.z;
        float f4 = (float)Math.sqrt(f2 * f2 + f3 * f3);
        float f5 = f.floatValue();
        String string = f5 > 0.0f ? String.format(" = %.2fx the commanded radius", Float.valueOf(f4 / f5)) : "";
        return String.format("[Dev] %.2f m from the centre; commanded radius was %.2f m%s", Float.valueOf(f4), Float.valueOf(f5), string);
    }

    public static boolean aaa(ekm ekm2, SFGUID sFGUID, SFVector3 sFVector3, float f, double d) {
        if (ekm2 == null || sFGUID == null || sFVector3 == null) {
            return false;
        }
        if (d <= 0.0) {
            return false;
        }
        if (f < 2.0f || f > 30.0f) {
            if (cnjo) {
                nhv.aav(2, "SFTelegraph", "telegraph: NO (cast radius " + f + " outside 2.0..30.0)");
            }
            return false;
        }
        if (!rkj.aaa(ekm2, sFGUID, cnjs, sFVector3, f, (float)d)) {
            return false;
        }
        rkj.aaa(ekm2, sFGUID, cnjt, sFVector3, f, (float)d);
        cnjy.put(sFGUID, Float.valueOf(f));
        cnjx.put(sFGUID, new SFVector3(sFVector3));
        if (cnjo) {
            nhv.aav(2, "SFTelegraph", "telegraph: YES (cast) radius=" + f + " cast=" + d + "s at " + String.valueOf(sFVector3));
        }
        return true;
    }

    public static void aaa(SFGUID sFGUID, float f, SFVector3 sFVector3, int n) {
        if (sFGUID == null || f <= 0.0f) {
            return;
        }
        Float f2 = (Float)cnjy.remove(sFGUID);
        SFVector3 sFVector32 = (SFVector3)cnjx.remove(sFGUID);
        if (f2 == null) {
            return;
        }
        float f3 = f2.floatValue();
        if (Math.abs(f3 - f) / f > 0.05f) {
            nhv.aav(5, "SFTelegraph", "telegraph MISMATCH (size): the marker drew " + f3 + " m but the hazard damages " + f + " m (" + f3 / f + "x) for skill type " + n);
        }
        if (sFVector32 != null && sFVector3 != null) {
            float f4 = sFVector3.x - sFVector32.x;
            float f5 = sFVector3.z - sFVector32.z;
            float f6 = (float)Math.sqrt(f4 * f4 + f5 * f5);
            if (f6 > 0.5f) {
                nhv.aav(5, "SFTelegraph", "telegraph MISMATCH (place): the marker promised " + String.valueOf(sFVector32) + " but the hazard landed " + f6 + " m away at " + String.valueOf(sFVector3) + " for skill type " + n);
            } else if (cnjo) {
                nhv.aav(2, "SFTelegraph", "telegraph: landed on the promise (" + f6 + " m drift) at " + String.valueOf(sFVector3));
            }
        }
    }

    private static float aaa(fnj fnj2, String string) {
        if (!cnjo) {
            return 0.0f;
        }
        String string2 = "?";
        String string3 = "?";
        try {
            if (SFGamelogicInfo.sbz() != null) {
                string2 = SFGamelogicInfo.sbz().dww(fnj2.hjm);
            }
            if (SFGamelogicInfo.sby() != null) {
                string3 = SFGamelogicInfo.sby().dww(fnj2.hjl);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        nhv.aav(2, "SFTelegraph", "telegraph: NO (" + string + ") skill='" + string2 + "' type=" + fnj2.hjm + " cause='" + string3 + "' radius=" + fnj2.Radius);
        return 0.0f;
    }

    public static boolean eyl(int n) {
        return rkj.eym(n);
    }

    private static boolean eym(int n) {
        int n2;
        if (n <= 0) {
            return false;
        }
        int[] nArray = cnjv;
        if (nArray == null) {
            if (SFGamelogicInfo.sbz() == null) {
                return false;
            }
            nArray = new int[cnju.length];
            n2 = 1;
            for (int i = 0; i < cnju.length; ++i) {
                nArray[i] = SFGamelogicInfo.sbz().arm(cnju[i]);
                if (nArray[i] > 0) continue;
                n2 = 0;
                nhv.aav(5, "SFTelegraph", "telegraph: skill '" + cnju[i] + "' does not resolve in the skill tree");
            }
            if (n2 != 0) {
                cnjv = nArray;
            }
        }
        for (n2 = 0; n2 < nArray.length; ++n2) {
            if (nArray[n2] <= 0 || nArray[n2] != n) continue;
            return true;
        }
        return false;
    }

    private static boolean aaa(fnj fnj2) {
        if (SFGamelogicInfo.sby() == null) {
            return false;
        }
        if (SFResourceConstants.ucn <= 0) {
            return false;
        }
        return SFGamelogicInfo.sby().adz(fnj2.hjl, SFResourceConstants.ucn);
    }

    private static boolean aaa(ekm ekm2, SFGUID sFGUID, String string, SFVector3 sFVector3, float f, float f2) {
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            nhv.aav(5, "SFTelegraph", "start() effect '" + string + "' is not in specialeffects.xml");
            return false;
        }
        gsk gsk2 = (gsk)ekm2.aap(13057, sFGUID, net.bpfx);
        if (gsk2 == null) {
            return false;
        }
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = net.bpgj;
        gsk2.TargetResourceType = SFResourceConstants.ulj;
        gsk2.TargetPosition = new SFVector3(sFVector3);
        gsk2.SourceObjectGUID = null;
        gsk2.SourcePosition = new SFVector3(sFVector3);
        gsk2.abu(1.0f);
        gsk2.setPowerRadius(f);
        gsk2.setDuration(f2);
        gsk2.ctm(58);
        ekm2.abd(gsk2);
        return true;
    }
}


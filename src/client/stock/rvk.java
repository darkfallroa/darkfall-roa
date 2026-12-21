// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public final class rvk {
    public static final double csdm = 1.0;
    private static final float csdn = (float)Math.PI;
    private static final float csdo = 0.001f;
    private static final float csdp = 0.999999f;
    private static final Map csdq = new HashMap();

    private rvk() {
    }

    public static boolean aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n, float f, float f2, float f3, double d, rvl rvl2) {
        rof rof2;
        if (rvl2.cozg == n && d < rvl2.csdr) {
            return rvl2.cpal;
        }
        rvl2.cozg = n;
        rvl2.csdr = d + 1.0;
        rvl2.cpal = false;
        rvl2.cldg = false;
        rvl2.cpak = 0;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        rof rof3 = rof2 = sFSlayerConfig == null || n <= 0 ? null : sFSlayerConfig.getTaskById(n);
        if (rof2 == null) {
            return false;
        }
        rod rod2 = sFSlayerConfig.getQuarryRoutes();
        rod2.aaa(rvl2.csdt, f, f2, f3);
        if (rvk.aaa(sFGuiManagerDarkfall, rof2, rod2, rvl2)) {
            return true;
        }
        rod2.aaa(rvl2.csdt, n);
        return rvk.aaa(rvl2, false);
    }

    public static boolean aab(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n, float f, float f2, float f3, double d, rvl rvl2) {
        String string;
        if (rvl2.csds == n && d < rvl2.csdr) {
            return rvl2.cpal;
        }
        rvl2.csds = n;
        rvl2.csdr = d + 1.0;
        rvl2.cpal = false;
        rvl2.cldg = false;
        rvl2.cpak = 0;
        if (!rvk.buk(n)) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        String string2 = string = sFListItemTree == null ? null : sFListItemTree.dww(n);
        if (string == null) {
            return false;
        }
        Set set2 = rvk.cou(string);
        rod rod2 = rvk.xxz();
        rod2.aaa(rvl2.csdt, f, f2, f3);
        return !set2.isEmpty() && rvk.aaa(sFGuiManagerDarkfall, sFListItemTree, set2, rod2, rvl2);
    }

    private static rod xxz() {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        return sFSlayerConfig == null ? rod.cpab : sFSlayerConfig.getQuarryRoutes();
    }

    public static String fna(int n) {
        if (n == 1) {
            return nfb.cyds.fjh() + "  -  ";
        }
        if (n == 2) {
            return nfb.cydt.fjh() + "  -  ";
        }
        return "";
    }

    private static boolean aaa(rvl rvl2, boolean bl) {
        if (!rvl2.csdt.cpal) {
            return false;
        }
        rvl2.aisz = rvl2.csdt.aisz;
        rvl2.Z = rvl2.csdt.Z;
        rvl2.cpak = rvl2.csdt.cpak;
        rvl2.cpal = true;
        rvl2.cldg = bl;
        return true;
    }

    public static boolean buk(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        return sFListItemTree != null && n > 0 && SFResourceConstants.ucn > 0 && sFListItemTree.adz(n, SFResourceConstants.ucn);
    }

    private static boolean aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, rof rof2, rod rod2, rvl rvl2) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String string : rof2.xis()) {
            hashSet.addAll(rvk.cou(string));
        }
        if (hashSet.isEmpty()) {
            return false;
        }
        return rvk.aaa(sFGuiManagerDarkfall, sFListItemTree, hashSet, rod2, rvl2);
    }

    private static boolean aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, SFListItemTree sFListItemTree, Set set2, rod rod2, rvl rvl2) {
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogj == null || SFResourceConstants.upg <= 0) {
            return false;
        }
        for (huc huc2 : sFGuiManagerDarkfall.aogj.olo()) {
            SFVector3 sFVector3;
            if (huc2 == null || huc2.aonn == null || !sFListItemTree.adz(huc2.aonn.Type, SFResourceConstants.upg) || !rvk.aaa(huc2, set2) || (sFVector3 = huc2.getWorldPosition()) == null) continue;
            rod2.aab(rvl2.csdt, sFVector3.x, sFVector3.y, sFVector3.z);
        }
        return rvk.aaa(rvl2, true);
    }

    private static boolean aaa(huc huc2, Set set2) {
        String string;
        nlg nlg2 = huc2.mnl();
        String string2 = string = nlg2 == null ? null : nlg2.fjh();
        if (string != null && set2.contains(string.trim().toLowerCase())) {
            return true;
        }
        String[] stringArray = huc2.mno();
        if (stringArray != null) {
            for (int i = 0; i < stringArray.length; ++i) {
                if (stringArray[i] == null || !set2.contains(stringArray[i].trim().toLowerCase())) continue;
                return true;
            }
        }
        return false;
    }

    private static Set cou(String string) {
        Set set2 = (Set)csdq.get(string);
        if (set2 != null) {
            return set2;
        }
        HashSet hashSet = new HashSet();
        try {
            ngx ngx2;
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            ngx ngx3 = ngx2 = sFListItemTree == null || string == null ? null : sFListItemTree.brf(string);
            if (ngx2 != null) {
                rvk.aaa(hashSet, ngx2);
                for (ngx ngx4 : sFListItemTree.aaa(ngx2, true, true)) {
                    rvk.aaa(hashSet, ngx4);
                }
            }
        }
        catch (RuntimeException runtimeException) {
            hashSet.clear();
        }
        csdq.put(string, hashSet);
        return hashSet;
    }

    private static void aaa(Set set2, ngx ngx2) {
        String string = SFResourceConstants.brt(ngx2.getType());
        if (string != null && string.trim().length() > 0) {
            set2.add(string.trim().toLowerCase());
        }
    }

    public static float abh(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        nir nir2 = SFClientStateInfo.kaj().kan();
        if (nir2 != null) {
            return rvk.bgm(rvk.aaq(nir2.x, nir2.y, nir2.z, nir2.btms));
        }
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return Float.NaN;
        }
        SFVector3 sFVector3 = sFGuiManagerDarkfall.aofz.obc();
        return sFVector3 == null ? Float.NaN : sFVector3.y;
    }

    static float bgm(float f) {
        float f2 = f - (float)Math.PI;
        if (f2 < (float)(-Math.PI)) {
            f2 += (float)Math.PI * 2;
        }
        return f2;
    }

    static float aaq(float f, float f2, float f3, float f4) {
        float f5 = -2.0f * (f2 * f3 - f4 * f);
        if (f5 >= 0.999999f || f5 <= -0.999999f) {
            float f6 = 2.0f * (float)Math.atan2(f2, f4);
            if (f6 > (float)Math.PI) {
                f6 -= (float)Math.PI * 2;
            } else if (f6 < (float)(-Math.PI)) {
                f6 += (float)Math.PI * 2;
            }
            return f6;
        }
        return (float)Math.atan2(2.0f * (f3 * f + f4 * f2), f4 * f4 - f * f - f2 * f2 + f3 * f3);
    }

    public static float abu(float f, float f2, float f3) {
        float f4 = (float)Math.atan2(f, f2) - f3 + (float)Math.PI;
        if (nfu.abs(f4, 0.0f)) {
            f4 = 0.001f;
        }
        return f4;
    }
}


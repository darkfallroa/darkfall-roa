// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class dus {
    private static final Map zkl = ner.rzk();

    public static void aab(String string, SFVector3 sFVector3) {
        zkl.put(string, sFVector3);
    }

    public static String[] afz(SFVector3 sFVector3) {
        if (zkl.isEmpty()) {
            return null;
        }
        String string = null;
        double d = Double.MAX_VALUE;
        SFVector3 sFVector32 = null;
        for (Map.Entry entry : zkl.entrySet()) {
            SFVector3 sFVector33 = (SFVector3)entry.getValue();
            double d2 = sFVector3.x - sFVector33.x;
            double d3 = sFVector3.z - sFVector33.z;
            double d4 = d2 * d2 + d3 * d3;
            if (!(d4 < d)) continue;
            d = d4;
            string = (String)entry.getKey();
            sFVector32 = sFVector33;
        }
        if (string == null) {
            return null;
        }
        String string2 = dus.aan(sFVector3, sFVector32);
        return new String[]{string, string2};
    }

    private static String aan(SFVector3 sFVector3, SFVector3 sFVector32) {
        String string;
        double d;
        double d2 = sFVector3.x - sFVector32.x;
        double d3 = sFVector3.z - sFVector32.z;
        double d4 = Math.abs(d2);
        boolean bl = d4 > (d = Math.abs(d3));
        double d5 = bl ? d / (d4 + 0.001) : d4 / (d + 0.001);
        boolean bl2 = d5 > 0.4;
        String string2 = d3 > 0.0 ? "north" : "south";
        String string3 = string = d2 > 0.0 ? "east" : "west";
        if (!bl2) {
            return bl ? string : string2;
        }
        return string2 + string;
    }

    public static String aga(SFVector3 sFVector3) {
        double d;
        int n;
        float f;
        float f2;
        float f3;
        if (sFVector3 == null) {
            return "unknown";
        }
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        int n2 = ngk2.qdc();
        float f4 = SFDarkfallConfig.bpki.x + (float)n2 * SFDarkfallConfig.bpkg.x;
        float f5 = (sFVector3.x - f4) / SFDarkfallConfig.bpkg.x;
        float f6 = f5 - 0.5f;
        double d2 = Math.atan2(f6, f3 = (f2 = (sFVector3.z - (f = SFDarkfallConfig.bpki.z + (float)(SFDarkfallConfig.bpkf.H - 1 - (n = ngk2.qdd())) * SFDarkfallConfig.bpkg.z)) / SFDarkfallConfig.bpkg.z) - 0.5f);
        if (d2 >= -(d = 0.39269908169872414) && d2 < d) {
            return "north";
        }
        if (d2 >= d && d2 < 3.0 * d) {
            return "northeast";
        }
        if (d2 >= 3.0 * d && d2 < 5.0 * d) {
            return "east";
        }
        if (d2 >= 5.0 * d && d2 < 7.0 * d) {
            return "southeast";
        }
        if (d2 >= 7.0 * d || d2 < -7.0 * d) {
            return "south";
        }
        if (d2 >= -7.0 * d && d2 < -5.0 * d) {
            return "southwest";
        }
        if (d2 >= -5.0 * d && d2 < -3.0 * d) {
            return "west";
        }
        return "northwest";
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public final class quf {
    private static final String cisy = "SFPetHeightMaps";
    public static final float cisz = -3.4028235E38f;
    private static final Map alkl = new qug(5, 0.75f, true);
    private static final Set cita = new HashSet();
    private static double citb = 0.0;
    private static int citc = 0;
    private static final float[] cjor = new float[]{1.0f, 2.0f};
    private static final float[] cjos = new float[]{1.0f, 0.7071f, 0.0f, -0.7071f, -1.0f, -0.7071f, 0.0f, 0.7071f};
    private static final float[] cjot = new float[]{0.0f, 0.7071f, 1.0f, 0.7071f, 0.0f, -0.7071f, -1.0f, -0.7071f};

    private quf() {
    }

    public static float aah(SFVector3 sFVector3, double d) {
        bfw bfw2 = quf.aai(sFVector3, d);
        return bfw2 == null ? -3.4028235E38f : bfw2.acl(sFVector3);
    }

    public static float aaj(SFVector3 sFVector3, double d) {
        bfw bfw2 = quf.aai(sFVector3, d);
        if (bfw2 == null) {
            return -3.4028235E38f;
        }
        float f = bfw2.acl(sFVector3);
        if (f != -3.4028235E38f) {
            return f;
        }
        float f2 = -3.4028235E38f;
        for (float f3 : cjor) {
            for (int i = 0; i < 8; ++i) {
                float f4 = bfw2.aai(sFVector3.x + f3 * cjos[i], sFVector3.z + f3 * cjot[i]);
                if (!(f4 > f2)) continue;
                f2 = f4;
            }
        }
        return f2;
    }

    public static bfw aai(SFVector3 sFVector3, double d) {
        return null;
    }

    private static bfw aad(String string, double d) {
        String string2 = "tnm_" + string;
        String string3 = SFDarkfallConfig.bprh + "pathgraphs/" + string2 + "_hmp";
        if (!new File(string3).isFile()) {
            cita.add(string);
            if (citc < 10) {
                nhv.aav(3, cisy, "no heightmap for tile " + string + " (" + string3 + "); pets there stay on the fall-through rescue" + (++citc == 10 ? " (further missing tiles will not be logged)" : ""));
            }
            return null;
        }
        if (d < citb) {
            return null;
        }
        citb = d + 1.0;
        bfw bfw2 = new bfw(string2);
        if (!bfw2.dme()) {
            cita.add(string);
            nhv.aav(5, cisy, "heightmap " + string2 + " exists but did not load; treating tile " + string + " as unmapped.");
            return null;
        }
        alkl.put(string, bfw2);
        nhv.aav(3, cisy, "loaded heightmap for tile " + string + " (" + alkl.size() + "/4 cached)");
        return bfw2;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class dhd {
    public static final float vvi = -0.05f;
    public static final float vvj = -0.1f;
    public static final float vvk = 1.0f;
    public static final float vvl = -0.05f;
    public static final float vvm = 0.4f;
    public static final float vvn = -0.05f;
    public static final float vvo = 1.1f;
    public static final float vvp = 1.4f;
    public static final float vvq = -0.1f;
    public static final float vvr = 0.75f;
    public static final float vvs = 20.0f;
    public static final float vvt = 10.0f;
    public static final float vvu = -0.05f;
    public static final float vvv = 4.0f;
    public static final float vvw = 2.0f;
    public static final float vvx = 10.0f;
    public static final float vvy = -0.05f;
    public static final float vvz = 3.0f;
    public static final float vwa = 0.2f;
    public static final float vwb = -0.05f;
    public static final float vwc = 0.1f;
    public static final float vwd = 1.5f;
    public static final float vwe = -0.05f;
    public static final float vwf = -0.1f;
    public static final float vwg = -0.5f;
    public static final int vwh = 250;
    private static final SFSkillExtension$ExtensionType[][] clpp = new SFSkillExtension$ExtensionType[][]{{SFSkillExtension$ExtensionType.INDESTRUCTIBLE, SFSkillExtension$ExtensionType.MAGE_HUNTER}};

    public static SFSkillExtension$ExtensionType aam(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (sFSkillExtension$ExtensionType == null) {
            return null;
        }
        int n = clpp.length;
        for (int i = 0; i < n; ++i) {
            if (clpp[i][0] == sFSkillExtension$ExtensionType) {
                return clpp[i][1];
            }
            if (clpp[i][1] != sFSkillExtension$ExtensionType) continue;
            return clpp[i][0];
        }
        return null;
    }

    private dhd() {
    }
}


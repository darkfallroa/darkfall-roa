// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class chn {
    private static SFVector3 apq = null;
    private static Map pcu = null;
    private static chm pcv = null;
    private static chn pcw = new chn();

    private chn() {
        apq = new SFVector3();
        pcu = ner.rzk();
        pcv = new chm();
    }

    public static SFVector3 getCameraPosition() {
        return apq;
    }

    public static void adn(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            nhv.aav(5, "SFTargetingInfo", "setCameraPosition() Position is null.");
            return;
        }
        apq = sFVector3;
    }

    public static nir aus(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFTargetingInfo", "getPlayerViewDirection() PlayerGUID is null.");
            return null;
        }
        return (nir)pcu.get(sFGUID);
    }

    public static void aaa(SFGUID sFGUID, nir nir2) {
        if (sFGUID == null) {
            nhv.aav(5, "SFTargetingInfo", "setPlayerViewDirection() PlayerGUID is null.");
            return;
        }
        if (nir2 == null) {
            nhv.aav(5, "SFTargetingInfo", "setPlayerViewDirection() ViewDirection is null.");
            return;
        }
        pcu.put(sFGUID, nir2);
    }

    public static chm fxa() {
        return pcv;
    }
}


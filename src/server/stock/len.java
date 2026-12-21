// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class len {
    private static SFVector3 ajg = null;
    private static Map kWi = null;
    private static ere kWj = null;
    private static len kWk = new len();

    private len() {
        ajg = new SFVector3();
        kWi = kvs.cgz();
        kWj = new ere();
    }

    public static SFVector3 getCameraPosition() {
        return ajg;
    }

    public static void bp(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            dkh.c(5, "SFTargetingInfo", "setCameraPosition() Position is null.");
            return;
        }
        ajg = sFVector3;
    }

    public static jei mB(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFTargetingInfo", "getPlayerViewDirection() PlayerGUID is null.");
            return null;
        }
        return (jei)kWi.get(sFGUID);
    }

    public static void c(SFGUID sFGUID, jei jei2) {
        if (sFGUID == null) {
            dkh.c(5, "SFTargetingInfo", "setPlayerViewDirection() PlayerGUID is null.");
            return;
        }
        if (jei2 == null) {
            dkh.c(5, "SFTargetingInfo", "setPlayerViewDirection() ViewDirection is null.");
            return;
        }
        kWi.put(sFGUID, jei2);
    }

    public static ere ckH() {
        return kWj;
    }
}


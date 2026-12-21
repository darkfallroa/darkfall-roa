// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class qtb {
    private qtb() {
    }

    public static void aaa(ekm ekm2, SFGUID sFGUID, SFGUID sFGUID2, int n, String string, String string2, boolean bl) {
        if (ekm2 == null || sFGUID2 == null) {
            return;
        }
        String string3 = qtb.ene(n) + sFGUID2.getNodeID() + sFGUID2.getObjectSpaceGUID() + sFGUID2.getObjectGUID();
        gwr gwr2 = (gwr)ekm2.aap(11075, sFGUID, net.bpcm);
        gwr2.ajzu = bl;
        gwr2.ajzv = new SFGUID[]{sFGUID2};
        gwr2.ajzw = new String[]{string != null ? string : ""};
        gwr2.ajzx = new String[]{string3};
        gwr2.ajzy = new String[]{string2 != null ? string2 : ""};
        gwr2.Type = n;
        ekm2.abd(gwr2);
    }

    public static void aaa(ekm ekm2, SFGUID sFGUID, SFVector3 sFVector3) {
        if (ekm2 == null || sFGUID == null || sFVector3 == null) {
            return;
        }
        gvt gvt2 = (gvt)ekm2.aap(11077, sFGUID, net.bpcm);
        gvt2.Position = sFVector3;
        ekm2.abd(gvt2);
    }

    private static String ene(int n) {
        switch (n) {
            case 4: {
                return "MOUNT";
            }
            case 5: {
                return "SHIP";
            }
            case 7: {
                return "WARHULK";
            }
            case 6: {
                return "VENDOR";
            }
            case 3: {
                return "CITY";
            }
        }
        return "OBJ";
    }
}


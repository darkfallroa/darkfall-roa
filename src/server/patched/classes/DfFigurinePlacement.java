// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.services.DeployProbe;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.util.SFVector3;

public final class DfFigurinePlacement {
    static final boolean ON = !"false".equalsIgnoreCase(System.getProperty("dfhost.deploy", "true"));
    static int mounts;
    static int ships;
    static int refused;
    static int kept;
    static int failed;
    private static boolean noToken;

    private DfFigurinePlacement() {
    }

    static Spot place(boolean bl, int n, SFVector3 sFVector3, jei jei2, SFVector3 sFVector32, Object object) {
        Spot spot = new Spot();
        spot.pos = sFVector3;
        spot.rot = jei2;
        if (!ON || sFVector3 == null) {
            return spot;
        }
        try {
            float f = jei2 == null ? 0.0f : jei2.x;
            float f2 = jei2 == null ? 0.0f : jei2.y;
            float f3 = jei2 == null ? 0.0f : jei2.z;
            float f4 = jei2 == null ? 1.0f : jei2.jxk;
            float[] fArray = DeployProbe.forward(f, f2, f3, f4);
            float f5 = (float)Math.sqrt(fArray[0] * fArray[0] + fArray[2] * fArray[2]);
            float f6 = f5 > 1.0E-4f ? fArray[0] / f5 : 0.0f;
            float f7 = f5 > 1.0E-4f ? fArray[2] / f5 : 1.0f;
            float f8 = (float)Math.atan2(f6, f7);
            spot.rot = new jei(0.0f, (float)Math.sin(f8 / 2.0f), 0.0f, (float)Math.cos(f8 / 2.0f));
            float f9 = sFVector3.x;
            float f10 = sFVector3.y;
            float f11 = sFVector3.z;
            if (sFVector32 != null) {
                float f12 = f9 - sFVector32.x;
                float f13 = f11 - sFVector32.z;
                float f14 = f10 - sFVector32.y;
                if (f12 * f12 + f13 * f13 > 16.0f || f14 < -1.0f || f14 > 4.0f) {
                    f9 = sFVector32.x;
                    f10 = sFVector32.y + 1.7f;
                    f11 = sFVector32.z;
                }
            }
            String string = hsj.bvJ().getName(n);
            DeployProbe.Result result = bl ? DeployProbe.ship(string, f9, f10, f11, fArray[0], fArray[1], fArray[2], f6, f7, DeployProbe.SHIP_MAX) : DeployProbe.mount(f9, f10, f11, fArray[0], fArray[1], fArray[2], f6, f7, DeployProbe.MOUNT_MAX);
            dkh.c((int)4, (String)"DfFigurinePlacement", (String)("[deploy] " + string + " eye=(" + f9 + ", " + f10 + ", " + f11 + "): " + (result.ok ? "OK " : (result.refusal != null ? "REFUSED " : "KEPT ")) + result.note));
            if (result.ok) {
                spot.pos = new SFVector3(result.x, result.y, result.z);
                if (bl) {
                    ++ships;
                } else {
                    ++mounts;
                }
                return spot;
            }
            if (result.refusal != null) {
                ++refused;
                DfFigurinePlacement.say(object, result.refusal);
                return null;
            }
            ++kept;
            return spot;
        }
        catch (Throwable throwable) {
            ++failed;
            dkh.c((int)5, (String)"DfFigurinePlacement", (String)("[deploy] placement failed, old position used: " + throwable));
            return spot;
        }
    }

    static ayz testerToken(yr yr2, int n, ayz ayz2) {
        if ("roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            if ((ayz2 = DfRoa64Items.onUse(yr2, ayz2)) == null) {
                return null;
            }
            if ((ayz2 = DfLootBoxes.onUse(yr2, ayz2)) == null) {
                return null;
            }
            if ((ayz2 = DfPortalGem.onUse(yr2, ayz2)) == null) {
                return null;
            }
        }
        if (noToken) {
            return ayz2;
        }
        try {
            return DfTesterToken.onUse(yr2, n, ayz2);
        }
        catch (LinkageError linkageError) {
            noToken = true;
            dkh.c((int)4, (String)"DfFigurinePlacement", (String)("no tester token on this server (" + linkageError + ")"));
            return ayz2;
        }
    }

    static void say(Object object, String string) {
        try {
            if (!(object instanceof beo)) {
                return;
            }
            jis jis2 = ((beo)((Object)object)).Kw();
            if (jis2 != null) {
                jis2.g(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns(string)});
            }
        }
        catch (Throwable throwable) {
            dkh.c((int)5, (String)"DfFigurinePlacement", (String)("say: " + throwable));
        }
    }

    public static String report() {
        return "figurine placement: mounts=" + mounts + " ships=" + ships + " refused=" + refused + " kept=" + kept + " failed=" + failed;
    }

    static final class Spot {
        SFVector3 pos;
        jei rot;

        Spot() {
        }
    }
}


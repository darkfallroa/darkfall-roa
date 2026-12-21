// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class dzo {
    private static final int SYSTEM = -1;

    public static void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, kfz kfz2, exv exv2, SFGUID sFGUID, int n2, String ... stringArray) {
        if (kfz2 == null) {
            return;
        }
        if (kfz2.yc() == null) {
            return;
        }
        heu heu2 = (heu)exv2.a(2305, sFGUID, kfz2.yc());
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKN = n2;
        heu2.aKO = dzo.p(stringArray);
        exv2.w(heu2);
    }

    public static void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, Collection collection, exv exv2, SFGUID sFGUID, int n2, String ... stringArray) {
        heu heu2 = (heu)exv2.a(2305, sFGUID, null);
        heu2.a(sFChatConstants$ChatNotificationType);
        switch (sFChatConstants$ChatNotificationType) {
            case NOTIFICATION_AI_ONSCREEN_LARGE: 
            case NOTIFICATION_AI_ONSCREEN_SMALL: 
            case NOTIFICATION_AI_TALK_SYSTEM: {
                heu2.aKN = -1;
                break;
            }
            default: {
                heu2.aKN = n2;
            }
        }
        heu2.aKO = dzo.p(stringArray);
        dzo.a(heu2, collection, exv2);
    }

    private static hbe[] p(String[] stringArray) {
        hbe[] hbeArray = new lns[stringArray.length];
        for (int i2 = 0; i2 < hbeArray.length; ++i2) {
            hbeArray[i2] = new lns(stringArray[i2] == null ? "" : stringArray[i2]);
        }
        return hbeArray;
    }

    private static void a(heu heu2, Collection collection, exv exv2) {
        for (kfz kfz2 : collection) {
            heu heu3 = (heu)heu2.clone();
            heu3.hD(kfz2.yc());
            exv2.w(heu3);
        }
    }

    private dzo() {
    }

    public static String pE(int n2) {
        if (n2 == -1) {
            return null;
        }
        String string = hsj.bvJ().getName(n2);
        if (string != null) {
            return string.toLowerCase();
        }
        return null;
    }

    public static String pF(int n2) {
        if (n2 == -1) {
            return null;
        }
        String string = hsj.bvJ().getName(hsj.bvJ().ph(n2));
        if (string != null) {
            return string.toLowerCase();
        }
        return null;
    }
}


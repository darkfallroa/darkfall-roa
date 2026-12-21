// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public final class rju {
    private rju() {
    }

    public static void aaa(ekm ekm2, SFGUID sFGUID, SFGUID sFGUID2, int n, String string) {
        if (ekm2 == null || sFGUID2 == null || n <= 0) {
            return;
        }
        euj euj2 = (euj)ekm2.aap(2305, sFGUID, sFGUID2);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_FACTION_WAR_SCORE);
        euj2.agbe = new nlg[]{new nls(n), new nmc(string)};
        ekm2.abd(euj2);
    }
}


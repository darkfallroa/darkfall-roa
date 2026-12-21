// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.manager;

import java.util.Collection;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class SFAIChatManager {
    private static final int ikr = -1;

    public static void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFAIMonsterTarget sFAIMonsterTarget, ekm ekm2, SFGUID sFGUID, int n, String ... stringArray) {
        if (sFAIMonsterTarget == null) {
            return;
        }
        if (sFAIMonsterTarget.boo() == null) {
            return;
        }
        euj euj2 = (euj)ekm2.aap(2305, sFGUID, sFAIMonsterTarget.boo());
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.jth = n;
        euj2.agbe = SFAIChatManager.aae(stringArray);
        ekm2.abd(euj2);
    }

    public static void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, Collection collection, ekm ekm2, SFGUID sFGUID, int n, String ... stringArray) {
        euj euj2 = (euj)ekm2.aap(2305, sFGUID, null);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        switch (sFChatConstants$ChatNotificationType) {
            case NOTIFICATION_AI_ONSCREEN_LARGE: {
                euj2.jth = sFChatConstants$ChatNotificationType.ordinal();
                break;
            }
            case NOTIFICATION_AI_ONSCREEN_SMALL: 
            case NOTIFICATION_AI_TALK_SYSTEM: 
            case NOTIFICATION_AI_BEGIN_CHAMPION_STAGE: {
                euj2.jth = -1;
                break;
            }
            default: {
                euj2.jth = n;
            }
        }
        euj2.agbe = SFAIChatManager.aae(stringArray);
        SFAIChatManager.aaa(euj2, collection, ekm2);
    }

    private static nlg[] aae(String[] stringArray) {
        nlg[] nlgArray = new nly[stringArray.length];
        for (int i = 0; i < nlgArray.length; ++i) {
            nlgArray[i] = new nly(stringArray[i] == null ? "" : stringArray[i]);
        }
        return nlgArray;
    }

    private static void aaa(euj euj2, Collection collection, ekm ekm2) {
        for (SFAIMonsterTarget sFAIMonsterTarget : collection) {
            euj euj3 = (euj)euj2.clone();
            euj3.bfa(sFAIMonsterTarget.boo());
            ekm2.abd(euj3);
        }
    }

    private SFAIChatManager() {
    }

    public static String arq(int n) {
        if (n == -1) {
            return null;
        }
        String string = SFGamelogicInfo.sby().dww(n);
        if (string != null) {
            return string.toLowerCase();
        }
        return null;
    }

    public static String arr(int n) {
        if (n == -1) {
            return null;
        }
        String string = SFGamelogicInfo.sby().dww(SFGamelogicInfo.sby().dxi(n));
        if (string != null) {
            return string.toLowerCase();
        }
        return null;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cav
extends cgf {
    private final String nzj = "\n";

    public void aad(SFGUID sFGUID, String string, String string2) {
        nmc nmc2 = string != null && !string.isEmpty() ? new nmc(string + ":") : new nmc("");
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_PUT_OBJECTS_IN_BACKPACK, nmc2, new nmc(string2));
    }

    public void arf(SFGUID sFGUID) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_MAX_ACTIVE_QUESTS_NUMBER_REACHED, new nls(15));
    }

    public void abj(SFGUID sFGUID, int n) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_MEDITATION_REWARD, new nls(n));
    }

    public void aaa(SFGUID sFGUID, int[] nArray, int[] nArray2, boolean[] blArray) {
        if (nArray == null || nArray.length == 0 || nArray2 == null || nArray2.length == 0 || nArray2.length != nArray.length || blArray == null || blArray.length != nArray.length) {
            return;
        }
        for (int i = 0; i < nArray.length; ++i) {
            String string = SFGamelogicInfo.sby().dww(nArray[i]);
            if (string != null) {
                int n = nArray2[i];
                nlg nlg2 = SFResourceConstants.brs(nArray[i]);
                if (nlg2 != null) {
                    boolean bl = blArray[i];
                    nls nls2 = new nls(n);
                    if (!bl) {
                        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD, nlg2, nls2);
                        continue;
                    }
                    this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD_BONUS, nlg2, nls2);
                    continue;
                }
                nhv.aav(5, "SFQuestReporter", "reportSubQuestRewardGained() ResourceType " + nArray[i] + " is invalid.");
                continue;
            }
            nhv.aav(5, "SFQuestReporter", "reportSubQuestRewardGained() ResourceType " + nArray[i] + " is invalid.");
        }
    }

    public void aaa(cbk cbk2, SFGUID sFGUID, String string) {
        if (cbk2.fjj()) {
            return;
        }
        this.aab(sFGUID, string, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_STARTS);
        this.aaa(sFGUID, cbk2, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_STARTS);
    }

    public void aaa(cbk cbk2, SFGUID sFGUID) {
        if (cbk2.fjj()) {
            return;
        }
        this.aaa(sFGUID, cbk2, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_ENDS);
    }

    public void aao(SFGUID sFGUID, String string) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_GENERIC_COMPLEX_QUEST_COMPLETED, new nmc(string));
    }

    public void aap(SFGUID sFGUID, String string) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUESTS_UNLOCKED, new nmc(string));
    }

    public void aab(cbk cbk2, SFGUID sFGUID) {
        if (cbk2.fjj()) {
            return;
        }
        this.aaa(sFGUID, cbk2, SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_SUB_QUEST_STARTS);
    }

    public void aab(cbk cbk2, SFGUID sFGUID, String string) {
        if (cbk2.fjj()) {
            return;
        }
        this.aab(sFGUID, string, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SUB_QUEST_ENDS);
        this.aaa(sFGUID, cbk2, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SUB_QUEST_ENDS);
    }

    private void aab(SFGUID sFGUID, String string, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        if (string == null) {
            return;
        }
        if (string.isEmpty()) {
            return;
        }
        nmc nmc2 = new nmc(string);
        if (nmc2 == null) {
            return;
        }
        if (((nlg)nmc2).fjh().isEmpty()) {
            return;
        }
        nmc nmc3 = new nmc("");
        this.aah(sFGUID, sFChatConstants$ChatNotificationType, nmc2, nmc3);
    }

    public void aaa(SFGUID sFGUID, cae cae2, boolean bl) {
        nmc nmc2 = new nmc(cae2.fhc());
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_TIME_LIMIT_QUEST_FAILED, nmc2);
        if (bl && cae2.fgv() > 1) {
            this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_HAS_TO_START_FROM_THE_BEGINNING, nmc2);
        }
    }

    public void aaa(cae cae2, SFGUID sFGUID, int n) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_QUEST_ENDED, new nmc(cae2.fhc()), new nls(n));
    }

    public void aab(cae cae2, SFGUID sFGUID, int n) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_NO_REWARD, new nmc(cae2.fhc()), new nls(n));
    }

    public void aaa(int n, SFGUID sFGUID, int n2, int n3) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_QUEST_TARGET_KILLED, SFResourceConstants.brs(n), new nls(n2), new nls(n3));
    }

    public void aaa(cae cae2, int n, SFGUID sFGUID, int n2) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_ANOTHER_QUEST_TARGET_KILLED, SFResourceConstants.brs(n), new nmc(cae2.fhc()), new nls(n2));
    }

    public void arg(SFGUID sFGUID) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE, new nlg[0]);
    }

    public void arh(SFGUID sFGUID) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_QUEST_ALREADY_ACTIVE, new nlg[0]);
    }

    public void ari(SFGUID sFGUID) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_HAS_ALREADY_TIME_LIMIT_QUEST, new nlg[0]);
    }

    public void arj(SFGUID sFGUID) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS, new nlg[0]);
    }

    public void ark(SFGUID sFGUID) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS, new nlg[0]);
    }

    public void arl(SFGUID sFGUID) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_DOES_NOT_MEET_REQUIREMENTS, new nlg[0]);
    }

    public void arm(SFGUID sFGUID) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_HAS_ALREADY_TRAINING_QUEST, new nlg[0]);
    }

    public void arn(SFGUID sFGUID) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_HAS_SOLVED_TRAINING_QUEST_FROM_OTHER_TILE, new nlg[0]);
    }

    public void aac(SFGUID sFGUID, long l) {
        StringBuffer stringBuffer = new StringBuffer();
        int n = (int)(l / 3600000L);
        long l2 = l - (long)n * 3600000L;
        int n2 = (int)(l2 / 60000L);
        int n3 = (int)((l - (long)n2 * 60000L - (long)n * 3600000L) / 1000L);
        if (n < 10) {
            stringBuffer.append("0" + n);
        } else {
            stringBuffer.append(n);
        }
        stringBuffer.append(":");
        if (n2 < 10) {
            stringBuffer.append("0" + n2);
        } else {
            stringBuffer.append(n2);
        }
        stringBuffer.append(":");
        if (n3 < 10) {
            stringBuffer.append("0" + n3);
        } else {
            stringBuffer.append(n3);
        }
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_QUEST_TIME_WINDOW_STILL_ACTIVE, new nly(stringBuffer.toString()));
    }

    public void aro(SFGUID sFGUID) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_ALREADY_GETTING_A_QUEST, new nlg[0]);
    }

    public void aab(SFGUID sFGUID, cae cae2, boolean bl) {
        nmc nmc2 = new nmc(cae2.fhc());
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SURVIVAL_QUEST_FAILED, nmc2);
        if (bl && cae2.fgv() > 1) {
            this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_HAS_TO_START_FROM_THE_BEGINNING, nmc2);
        }
    }

    public void aab(cae cae2, SFGUID sFGUID, boolean bl) {
        nmc nmc2 = new nmc(cae2.fhc());
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_CANCELED, nmc2);
        if (bl && cae2.fgv() > 1) {
            this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_HAS_TO_START_FROM_THE_BEGINNING, nmc2);
        }
    }

    public void aab(int n, int n2, int n3, SFGUID sFGUID) {
        if (n3 > 0 && n3 == SFResourceConstants.conx) {
            this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_EMPTY, cav.aau("quest_progress_guard_break", n, n2));
            return;
        }
        nlg nlg2 = SFResourceConstants.brs(n3);
        if (nlg2 == null) {
            nlg2 = new nly("Name");
        }
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_TARGET_KILLED, new nls(n), new nls(n2), nlg2);
    }

    private static nlg aau(String string, int n, int n2) {
        if (!SFSimpleQuestDefinitionNew.hasAuthoredLine(string)) {
            return null;
        }
        String string2 = string.replace("#", "%1");
        nlg[] nlgArray = new nlg[]{new nls(n), new nls(n2)};
        return new nmd(string2, nlgArray);
    }

    public void aaa(int n, int n2, int n3, int n4, SFGUID sFGUID, int n5) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = SFGamelogicInfo.sec().cgd(n5);
        if (sFSimpleQuestDefinitionNew != null && SFSimpleQuestDefinitionNew.hasAuthoredLine(sFSimpleQuestDefinitionNew.UseSkillMessage)) {
            nlg nlg2 = cav.aau(sFSimpleQuestDefinitionNew.UseSkillMessage, n, n2);
            this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_EMPTY, nlg2);
        } else {
            String string = SFGamelogicInfo.sbz().dww(n4);
            if (string == null) {
                string = "Unknown Skill";
            }
            this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_USED_SKILL_ON_TARGETS, new nmc(string), new nls(n), SFResourceConstants.brs(n3));
        }
    }

    public void aab(int n, int n2, String string, SFGUID sFGUID, String string2) {
        nlg nlg2;
        if (n > n2) {
            n = n2;
        }
        if ((nlg2 = cav.aau(string2, n, n2)) != null) {
            this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_EMPTY, nlg2);
            return;
        }
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_OBJECT_GATHERED, new nls(n), new nls(n2), new nmc(string));
    }

    public void aaa(int n, int n2, String string, SFGUID sFGUID, String string2) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_OBJECT_LOST, new nls(n), new nls(n2), new nmc(string), new nmc(string2));
    }

    public void aab(int n, int n2, String string, SFGUID sFGUID) {
        if (n > n2) {
            n = n2;
        }
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_OBJECT_CREATED, new nls(n), new nls(n2), new nmc(string));
    }

    public void aac(cbk cbk2, SFGUID sFGUID) {
        if (cbk2.fjj()) {
            return;
        }
        this.aaa(sFGUID, cbk2, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_FINISHED_TEXT);
    }

    public void aaa(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID) {
        this.aah(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_NO_VALID, sFComplexQuestDefinitionNew.getNameUtterance());
    }

    private void aaa(SFGUID sFGUID, cbk cbk2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        eui eui2 = (eui)this.MessageDelegator.aap(2313, this.getGUID(), sFGUID);
        eui2.aaf(sFChatConstants$ChatNotificationType);
        eui2.agbn = cbk2;
        eui2.jth = sFChatConstants$ChatNotificationType.ordinal();
        this.MessageDelegator.abd(eui2);
    }

    private void aah(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        euj2.jth = sFChatConstants$ChatNotificationType.ordinal();
        this.MessageDelegator.abd(euj2);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }
}


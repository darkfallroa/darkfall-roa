// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jli
extends esw {
    private final String jJK = "\n";

    public void f(SFGUID sFGUID, String string, String string2) {
        fsj fsj2 = string != null && !string.isEmpty() ? new fsj(string + ":") : new fsj("");
        fsj fsj3 = new fsj(string2);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_PUT_OBJECTS_IN_BACKPACK, fsj2, fsj3);
    }

    public void lb(SFGUID sFGUID) {
        vv vv2 = new vv(15);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_MAX_ACTIVE_QUESTS_NUMBER_REACHED, vv2);
    }

    public void a(SFGUID sFGUID, int[] nArray, int[] nArray2, boolean[] blArray) {
        if (nArray == null || nArray.length == 0 || nArray2 == null || nArray2.length == 0 || nArray2.length != nArray.length || blArray == null || blArray.length != nArray.length) {
            return;
        }
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            String string = hsj.bvJ().getName(nArray[i2]);
            if (string != null) {
                String string2 = lft.Jn(nArray[i2]);
                if (string2 != null) {
                    int n2 = nArray2[i2];
                    boolean bl2 = blArray[i2];
                    lns lns2 = new lns(string2);
                    vv vv2 = new vv(n2);
                    if (!bl2) {
                        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD, lns2, vv2);
                        continue;
                    }
                    this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_REWARD_BONUS, lns2, vv2);
                    continue;
                }
                dkh.c(5, "SFQuestReporter", "reportSubQuestRewardGained() ResourceType " + nArray[i2] + " is invalid.");
                continue;
            }
            dkh.c(5, "SFQuestReporter", "reportSubQuestRewardGained() ResourceType " + nArray[i2] + " is invalid.");
        }
    }

    public void a(String string, SFGUID sFGUID, String string2) {
        if (string == null || string.trim().equals("")) {
            return;
        }
        fsj fsj2 = new fsj(string2 + ":");
        fsj fsj3 = new fsj("");
        String[] stringArray = string.split("\n");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].trim().equals("")) continue;
            fsj fsj4 = new fsj(stringArray[i2]);
            if (i2 == 0) {
                this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_STARTS, fsj2, fsj4);
                continue;
            }
            this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_STARTS, fsj3, fsj4);
        }
    }

    public void f(String string, SFGUID sFGUID) {
        if (string == null || string.trim().equals("")) {
            return;
        }
        String[] stringArray = string.split("\n");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].trim().equals("")) continue;
            fsj fsj2 = new fsj(stringArray[i2]);
            this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUEST_ENDS, fsj2);
        }
    }

    public void l(SFGUID sFGUID, String string) {
        fsj fsj2 = new fsj(string);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_GENERIC_COMPLEX_QUEST_COMPLETED, fsj2);
    }

    public void m(SFGUID sFGUID, String string) {
        fsj fsj2 = new fsj(string);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_COMPLEX_QUESTS_UNLOCKED, fsj2);
    }

    public void g(String string, SFGUID sFGUID) {
        if (string == null || string.trim().equals("")) {
            return;
        }
        String[] stringArray = string.split("\n");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].trim().equals("")) continue;
            fsj fsj2 = new fsj(stringArray[i2]);
            this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_SUB_QUEST_STARTS, fsj2);
        }
    }

    public void b(String string, SFGUID sFGUID, String string2) {
        if (string == null || string.trim().equals("")) {
            return;
        }
        fsj fsj2 = string2 != null && !string2.isEmpty() ? new fsj(string2 + ":") : new fsj("");
        String[] stringArray = string.split("\n");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].trim().equals("")) continue;
            fsj fsj3 = new fsj(stringArray[i2]);
            this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SUB_QUEST_ENDS, fsj3, fsj2);
        }
    }

    public void a(SFGUID sFGUID, fkx fkx2, boolean bl2) {
        fsj fsj2 = new fsj(fkx2.aQG());
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_TIME_LIMIT_QUEST_FAILED, fsj2);
        if (bl2 && fkx2.aQz() > 1) {
            this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_HAS_TO_START_FROM_THE_BEGINNING, fsj2);
        }
    }

    public void a(fkx fkx2, SFGUID sFGUID, int n2) {
        fsj fsj2 = new fsj(fkx2.aQG());
        vv vv2 = new vv(n2);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_QUEST_ENDED, fsj2, vv2);
    }

    public void b(fkx fkx2, SFGUID sFGUID, int n2) {
        fsj fsj2 = new fsj(fkx2.aQG());
        vv vv2 = new vv(n2);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_NO_REWARD, fsj2, vv2);
    }

    public void c(int n2, SFGUID sFGUID, int n3, int n4) {
        fsj fsj2 = new fsj(lft.Jn(n2));
        vv vv2 = new vv(n3);
        vv vv3 = new vv(n4);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_QUEST_TARGET_KILLED, fsj2, vv2, vv3);
    }

    public void a(fkx fkx2, int n2, SFGUID sFGUID, int n3) {
        fsj fsj2 = new fsj(fkx2.aQG());
        fsj fsj3 = new fsj(lft.Jn(n2));
        vv vv2 = new vv(n3);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_HIGHSCORE_ANOTHER_QUEST_TARGET_KILLED, fsj3, fsj2, vv2);
    }

    public void lc(SFGUID sFGUID) {
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE, new hbe[0]);
    }

    public void ld(SFGUID sFGUID) {
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_QUEST_ALREADY_ACTIVE, new hbe[0]);
    }

    public void le(SFGUID sFGUID) {
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_HAS_ALREADY_TIME_LIMIT_QUEST, new hbe[0]);
    }

    public void lf(SFGUID sFGUID) {
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS, new hbe[0]);
    }

    public void lg(SFGUID sFGUID) {
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS, new hbe[0]);
    }

    public void lh(SFGUID sFGUID) {
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_DOES_NOT_MEET_REQUIREMENTS, new hbe[0]);
    }

    public void li(SFGUID sFGUID) {
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_HAS_ALREADY_TRAINING_QUEST, new hbe[0]);
    }

    public void lj(SFGUID sFGUID) {
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_HAS_SOLVED_TRAINING_QUEST_FROM_OTHER_TILE, new hbe[0]);
    }

    public void b(SFGUID sFGUID, long l2) {
        StringBuffer stringBuffer = new StringBuffer();
        int n2 = (int)(l2 / 3600000L);
        long l3 = l2 - (long)n2 * 3600000L;
        int n3 = (int)(l3 / 60000L);
        int n4 = (int)((l2 - (long)n3 * 60000L - (long)n2 * 3600000L) / 1000L);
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
        stringBuffer.append(":");
        if (n4 < 10) {
            stringBuffer.append("0" + n4);
        } else {
            stringBuffer.append(n4);
        }
        lns lns2 = new lns(stringBuffer.toString());
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_QUEST_TIME_WINDOW_STILL_ACTIVE, lns2);
    }

    public void lk(SFGUID sFGUID) {
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SOURCE_PLAYER_ALREADY_GETTING_A_QUEST, new hbe[0]);
    }

    public void b(SFGUID sFGUID, fkx fkx2, boolean bl2) {
        fsj fsj2 = new fsj(fkx2.aQG());
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_SURVIVAL_QUEST_FAILED, fsj2);
        if (bl2 && fkx2.aQz() > 1) {
            this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_HAS_TO_START_FROM_THE_BEGINNING, fsj2);
        }
    }

    public void a(fkx fkx2, SFGUID sFGUID, boolean bl2) {
        fsj fsj2 = new fsj(fkx2.aQG());
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_CANCELED, fsj2);
        if (bl2 && fkx2.aQz() > 1) {
            this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_HAS_TO_START_FROM_THE_BEGINNING, fsj2);
        }
    }

    public void a(int n2, int n3, int n4, SFGUID sFGUID) {
        vv vv2 = new vv(n2);
        vv vv3 = new vv(n3);
        fsj fsj2 = new fsj(lft.Jn(n4));
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_TARGET_KILLED, vv2, vv3, fsj2);
    }

    public void a(int n2, int n3, int n4, SFGUID sFGUID, int n5) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = hsj.bwE().qm(n5);
        if (sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.UseSkillMessage != null && !sFSimpleQuestDefinitionNew.UseSkillMessage.trim().equals("")) {
            lns lns2 = new lns(sFSimpleQuestDefinitionNew.UseSkillMessage.replace("#", String.valueOf(n2)));
            this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_EMPTY, lns2);
        } else {
            String string = hsj.bvK().getName(n4);
            string = string == null ? "Unknown Skill" : string.replace("s_", "");
            vv vv2 = new vv(n2);
            fsj fsj2 = new fsj(lft.Jn(n3));
            fsj fsj3 = new fsj(string);
            this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_USED_SKILL_ON_TARGETS, fsj3, vv2, fsj2);
        }
    }

    public void a(int n2, int n3, String string, SFGUID sFGUID) {
        if (n2 > n3) {
            n2 = n3;
        }
        vv vv2 = new vv(n2);
        vv vv3 = new vv(n3);
        fsj fsj2 = new fsj(string);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_OBJECT_GATHERED, vv2, vv3, fsj2);
    }

    public void a(int n2, int n3, String string, SFGUID sFGUID, String string2) {
        vv vv2 = new vv(n2);
        vv vv3 = new vv(n3);
        fsj fsj2 = new fsj(string);
        fsj fsj3 = new fsj(string2);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_OBJECT_LOST, vv2, vv3, fsj2, fsj3);
    }

    public void b(int n2, int n3, String string, SFGUID sFGUID) {
        if (n2 > n3) {
            n2 = n3;
        }
        vv vv2 = new vv(n2);
        vv vv3 = new vv(n3);
        fsj fsj2 = new fsj(string);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_OBJECT_CREATED, vv2, vv3, fsj2);
    }

    public void h(String string, SFGUID sFGUID) {
        if (string == null || string.trim().equals("")) {
            return;
        }
        String[] stringArray = string.split("\n");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].trim().equals("")) continue;
            fsj fsj2 = new fsj(stringArray[i2]);
            this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_FINISHED_TEXT, fsj2);
        }
    }

    public void a(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID) {
        fsj fsj2 = new fsj(sFComplexQuestDefinitionNew.Name);
        this.f(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_NO_VALID, fsj2);
    }

    private void f(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        heu2.aKN = sFChatConstants$ChatNotificationType.ordinal();
        this.MessageDelegator.w(heu2);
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


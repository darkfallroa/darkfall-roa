// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cat
extends cgf {
    public cae aaa(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID, SFGUID sFGUID2, boolean bl) {
        ArrayList arrayList = ner.rzj();
        List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
        for (int i = 0; i < list.size(); ++i) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)list.get(i);
            caj caj2 = this.aab(sFSimpleQuestDefinitionNew);
            assert (caj2 != null);
            caj2.bah(i);
            arrayList.add(caj2);
        }
        cae cae2 = new cae();
        cae2.aqm(this.MessageDelegator.kbu());
        cae2.azt(0);
        cae2.ajx(bl);
        cae2.acb(arrayList);
        cae2.aqo(sFGUID);
        cae2.aqn(sFGUID2);
        cae2.alh(sFComplexQuestDefinitionNew.Name);
        cae2.azv(sFComplexQuestDefinitionNew.GloryPointsReward);
        cae2.azw(sFComplexQuestDefinitionNew.RumourLevelReward);
        cae2.ajv(sFComplexQuestDefinitionNew.RestartIfCancelled);
        cae2.ajw(sFComplexQuestDefinitionNew.RestartIfFailed);
        cae2.aaa(sFComplexQuestDefinitionNew.HighScoreRecording, sFComplexQuestDefinitionNew.getSimpleQuestDefinitions());
        return cae2;
    }

    private caj aab(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        caj caj2 = null;
        switch (sFSimpleQuestDefinitionNew.Type) {
            case TALK_QUEST: {
                cak cak2 = new cak();
                caj2 = cak2;
                break;
            }
            case DELIVERY_QUEST: {
                cag cag2 = new cag();
                cag2.aab(sFSimpleQuestDefinitionNew.TargetedResources);
                caj2 = cag2;
                break;
            }
            case KILL_QUEST: {
                cai cai2 = new cai();
                cai2.aad(sFSimpleQuestDefinitionNew.TargetedResources);
                cai2.setChainQuest(sFSimpleQuestDefinitionNew.isChainQuest());
                caj2 = cai2;
                break;
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                cal cal2 = new cal();
                cal2.bai(sFSimpleQuestDefinitionNew.getSkillResourceType());
                cal2.baj(sFSimpleQuestDefinitionNew.getSkillTarget());
                cal2.setChainQuest(sFSimpleQuestDefinitionNew.isChainQuest());
                caj2 = cal2;
                break;
            }
            case GATHER_QUEST: {
                cah cah2 = new cah();
                cah2.aac(sFSimpleQuestDefinitionNew.TargetedResources);
                cah2.setChainQuest(sFSimpleQuestDefinitionNew.isChainQuest());
                caj2 = cah2;
                break;
            }
            case CREATE_OBJECT_QUEST: {
                caf caf2 = new caf();
                caf2.aaa(sFSimpleQuestDefinitionNew.TargetedResources);
                caf2.setChainQuest(sFSimpleQuestDefinitionNew.isChainQuest());
                caj2 = caf2;
                break;
            }
            default: {
                assert (false);
                return null;
            }
        }
        caj2.akd(false);
        caj2.ake(sFSimpleQuestDefinitionNew.SurvivalMode);
        caj2.alh(sFSimpleQuestDefinitionNew.Name);
        if (sFSimpleQuestDefinitionNew.NonAliveTarget) {
            caj2.akg(true);
            int n = SFGamelogicInfo.sby().arm(sFSimpleQuestDefinitionNew.QuestEndNpcName);
            if (n == -1) {
                assert (false);
                return null;
            }
            caj2.aqq(new SFGUID(0, 0, n));
        }
        return caj2;
    }

    public boolean aaa(cae cae2, cbc cbc2, int n) {
        assert (cae2 != null);
        SFGUID sFGUID = cbc2.fip();
        caj caj2 = cae2.azu(n);
        if (caj2 == null) {
            assert (false) : "SFQuestDefinitionConverter convertToQuest() Could not get the quest in question. Number: " + n + "NumSubQuests: " + cae2.fgv();
            return false;
        }
        assert (caj2.fhy() == n);
        assert (SFQuestDefinition$QuestTypes.isValidOrdinal(caj2.fhk()));
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = SFQuestDefinition$QuestTypes.getValueByOrdinal(caj2.fhk());
        switch (sFQuestDefinition$QuestTypes) {
            case CREATE_OBJECT_QUEST: {
                if (caj2 instanceof caf) break;
                return false;
            }
            case DELIVERY_QUEST: {
                if (caj2 instanceof cag) break;
                return false;
            }
            case GATHER_QUEST: {
                if (caj2 instanceof cah) break;
                return false;
            }
            case KILL_QUEST: {
                if (caj2 instanceof cai) break;
                return false;
            }
            case TALK_QUEST: {
                if (caj2 instanceof cak) break;
                return false;
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                if (caj2 instanceof cal) break;
                return false;
            }
            default: {
                assert (false) : "Unhandled Quest Type [" + sFQuestDefinition$QuestTypes.name() + "]";
                return false;
            }
        }
        if (!caj2.fic()) {
            caj2.aqq(sFGUID);
        }
        return true;
    }
}


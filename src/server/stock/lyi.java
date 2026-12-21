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

public class lyi
extends esw {
    public fkx a(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID, SFGUID sFGUID2, boolean bl2) {
        ArrayList arrayList = kvs.cgy();
        List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)list.get(i2);
            kss kss2 = this.l(sFSimpleQuestDefinitionNew);
            assert (kss2 != null);
            kss2.Ib(i2);
            arrayList.add(kss2);
        }
        fkx fkx2 = new fkx();
        fkx2.gX(this.MessageDelegator.DT());
        fkx2.tF(0);
        fkx2.iP(bl2);
        fkx2.ar(arrayList);
        fkx2.gZ(sFGUID);
        fkx2.gY(sFGUID2);
        fkx2.fm(sFComplexQuestDefinitionNew.Name);
        fkx2.tH(sFComplexQuestDefinitionNew.GloryPointsReward);
        fkx2.tI(sFComplexQuestDefinitionNew.RumourLevelReward);
        fkx2.iN(sFComplexQuestDefinitionNew.RestartIfCancelled);
        fkx2.iO(sFComplexQuestDefinitionNew.RestartIfFailed);
        fkx2.a(sFComplexQuestDefinitionNew.HighScoreRecording, sFComplexQuestDefinitionNew.getSimpleQuestDefinitions());
        return fkx2;
    }

    private kss l(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        kss kss2 = null;
        switch (sFSimpleQuestDefinitionNew.Type) {
            case TALK_QUEST: {
                bjz bjz2 = new bjz();
                kss2 = bjz2;
                break;
            }
            case DELIVERY_QUEST: {
                jlw jlw2 = new jlw();
                jlw2.c(sFSimpleQuestDefinitionNew.TargetedResources);
                kss2 = jlw2;
                break;
            }
            case KILL_QUEST: {
                ift ift2 = new ift();
                ift2.b(sFSimpleQuestDefinitionNew.TargetedResources);
                ift2.setChainQuest(sFSimpleQuestDefinitionNew.isChainQuest());
                kss2 = ift2;
                break;
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                fvy fvy2 = new fvy();
                fvy2.aR(sFSimpleQuestDefinitionNew.getSkillResourceType());
                fvy2.aS(sFSimpleQuestDefinitionNew.getSkillTarget());
                fvy2.setChainQuest(sFSimpleQuestDefinitionNew.isChainQuest());
                kss2 = fvy2;
                break;
            }
            case GATHER_QUEST: {
                fac fac2 = new fac();
                fac2.a(sFSimpleQuestDefinitionNew.TargetedResources);
                kss2 = fac2;
                break;
            }
            case CREATE_OBJECT_QUEST: {
                ldc ldc2 = new ldc();
                ldc2.e(sFSimpleQuestDefinitionNew.TargetedResources);
                kss2 = ldc2;
                break;
            }
            default: {
                assert (false);
                return null;
            }
        }
        kss2.oe(false);
        kss2.gl(sFSimpleQuestDefinitionNew.SurvivalMode);
        kss2.fm(sFSimpleQuestDefinitionNew.Name);
        if (sFSimpleQuestDefinitionNew.NonAliveTarget) {
            kss2.og(true);
            int n2 = hsj.bvJ().getType(sFSimpleQuestDefinitionNew.QuestEndNpcName);
            if (n2 == -1) {
                assert (false);
                return null;
            }
            kss2.jT(new SFGUID(0, 0, n2));
        }
        return kss2;
    }

    public boolean a(fkx fkx2, ktx ktx2, int n2) {
        assert (fkx2 != null);
        SFGUID sFGUID = ktx2.bAt();
        kss kss2 = fkx2.tG(n2);
        if (kss2 == null) {
            assert (false) : "SFQuestDefinitionConverter convertToQuest() Could not get the quest in question. Number: " + n2 + "NumSubQuests: " + fkx2.aQz();
            return false;
        }
        assert (kss2.cfU() == n2);
        assert (SFQuestDefinition$QuestTypes.isValidOrdinal(kss2.IF()));
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = SFQuestDefinition$QuestTypes.getValueByOrdinal(kss2.IF());
        switch (sFQuestDefinition$QuestTypes) {
            case CREATE_OBJECT_QUEST: {
                if (kss2 instanceof ldc) break;
                return false;
            }
            case DELIVERY_QUEST: {
                if (kss2 instanceof jlw) break;
                return false;
            }
            case GATHER_QUEST: {
                if (kss2 instanceof fac) break;
                return false;
            }
            case KILL_QUEST: {
                if (kss2 instanceof ift) break;
                return false;
            }
            case TALK_QUEST: {
                if (kss2 instanceof bjz) break;
                return false;
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                if (kss2 instanceof fvy) break;
                return false;
            }
            default: {
                assert (false) : "Unhandled Quest Type [" + sFQuestDefinition$QuestTypes.name() + "]";
                return false;
            }
        }
        if (!kss2.cfX()) {
            kss2.jT(sFGUID);
        }
        return true;
    }
}


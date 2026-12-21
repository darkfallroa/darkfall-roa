// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cax
extends cgf {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    public void aaa(String string, SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, SFVector3 sFVector32, SFGUID sFGUID3) {
        int n = SFSpecialEffectConstants.ago(string);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfx);
        gsk2.setSpecialEffectType(n);
        gsk2.setSourceObjectGUID(sFGUID);
        gsk2.setTargetObjectGUID(sFGUID2);
        gsk2.adm(sFVector3);
        gsk2.adl(sFVector32);
        gsk2.ctm(3);
        this.MessageDelegator.abd(gsk2);
    }

    public void aab(String string, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
    }

    public void aaa(SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID3) {
        int n = SFSpecialEffectConstants.ago(sFComplexQuestDefinitionNew.QuestStartSourceSpecialEffect);
        if (n > 0) {
            this.aaa(n, sFGUID, sFVector3, sFGUID2);
        }
        if ((n = SFSpecialEffectConstants.ago(sFComplexQuestDefinitionNew.QuestStartTargetSpecialEffect)) > 0) {
            this.aaa(n, sFGUID, sFVector3, sFGUID2);
        }
        if ((n = SFSpecialEffectConstants.ago(sFComplexQuestDefinitionNew.QuestStartClientSpecialEffect)) > 0) {
            this.aab(n, sFGUID, sFVector3, sFGUID3);
        }
    }

    public void aab(SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID3) {
        int n = SFSpecialEffectConstants.ago(sFComplexQuestDefinitionNew.QuestEndSourceSpecialEffect);
        if (n > 0) {
            this.aaa(n, sFGUID, sFVector3, sFGUID2);
        }
        if ((n = SFSpecialEffectConstants.ago(sFComplexQuestDefinitionNew.QuestEndTargetSpecialEffect)) > 0) {
            this.aaa(n, sFGUID, sFVector3, sFGUID2);
        }
        if ((n = SFSpecialEffectConstants.ago(sFComplexQuestDefinitionNew.QuestEndClientSpecialEffect)) > 0) {
            this.aab(n, sFGUID, sFVector3, sFGUID3);
        }
    }

    public void aaa(SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n, SFGUID sFGUID3) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n);
        assert (sFSimpleQuestDefinitionNew != null);
        int n2 = SFSpecialEffectConstants.ago(sFSimpleQuestDefinitionNew.QuestStartSourceSpecialEffect);
        if (n2 > 0) {
            this.aaa(n2, sFGUID, sFVector3, sFGUID2);
        }
        if ((n2 = SFSpecialEffectConstants.ago(sFSimpleQuestDefinitionNew.QuestStartTargetSpecialEffect)) > 0) {
            this.aaa(n2, sFGUID, sFVector3, sFGUID2);
        }
        if ((n2 = SFSpecialEffectConstants.ago(sFSimpleQuestDefinitionNew.QuestStartClientSpecialEffect)) > 0) {
            this.aab(n2, sFGUID, sFVector3, sFGUID3);
        }
    }

    public void aab(SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n, SFGUID sFGUID3) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n);
        assert (sFSimpleQuestDefinitionNew != null);
        int n2 = SFSpecialEffectConstants.ago(sFSimpleQuestDefinitionNew.QuestEndSourceSpecialEffect);
        if (n2 > 0) {
            this.aaa(n2, sFGUID, sFVector3, sFGUID2);
        }
        if ((n2 = SFSpecialEffectConstants.ago(sFSimpleQuestDefinitionNew.QuestEndTargetSpecialEffect)) > 0) {
            this.aaa(n2, sFGUID, sFVector3, sFGUID2);
        }
        if ((n2 = SFSpecialEffectConstants.ago(sFSimpleQuestDefinitionNew.QuestEndClientSpecialEffect)) > 0) {
            this.aab(n2, sFGUID, sFVector3, sFGUID3);
        }
    }

    private void aaa(int n, SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2) {
        if (sFVector3 == null) {
            nhv.aav(5, "SFQuestSpecialEffectApplier", "startSFX() No character position for effect type " + n + "; skipping rather than risking the client.");
            return;
        }
        SFGUID sFGUID3 = sFGUID2 != null ? sFGUID2 : sFGUID;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfx);
        gsk2.setSpecialEffectType(n);
        gsk2.setSourceObjectGUID(sFGUID3);
        gsk2.setTargetObjectGUID(sFGUID);
        gsk2.adm(sFVector3);
        gsk2.adl(sFVector3);
        gsk2.ctm(1);
        this.MessageDelegator.abd(gsk2);
    }

    private void aab(int n, SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2) {
        if (sFVector3 == null || sFGUID2 == null) {
            nhv.aav(5, "SFQuestSpecialEffectApplier", "startClientSFX() No character position or client GUID for effect type " + n + "; skipping.");
            return;
        }
        SFGUID sFGUID3 = this.MessageDelegator.azx(net.bowl);
        SFSpecialEffectConfig sFSpecialEffectConfig = new SFSpecialEffectConfig();
        sFSpecialEffectConfig.ConfigType = 3;
        sFSpecialEffectConfig.SpecialEffectType = n;
        sFSpecialEffectConfig.StartTime = this.MessageDelegator.fcs().TotalTime;
        sFSpecialEffectConfig.SourceObjectGUID = sFGUID;
        sFSpecialEffectConfig.SourcePosition = sFVector3;
        sFSpecialEffectConfig.TargetObjectGUID = sFGUID;
        sFSpecialEffectConfig.TargetPosition = sFVector3;
        SFGUID sFGUID4 = net.aal(net.bpfw, sFGUID2.getNodeID(), sFGUID2.getObjectSpaceGUID());
        gsl gsl2 = (gsl)this.MessageDelegator.aap(13062, this.getGUID(), sFGUID4);
        gsl2.ajth = sFSpecialEffectConfig;
        gsl2.hjp = net.aal(sFGUID3, sFGUID2.getNodeID(), sFGUID.getObjectSpaceGUID());
        this.MessageDelegator.abd(gsl2);
    }
}


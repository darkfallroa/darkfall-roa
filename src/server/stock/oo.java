// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class oo
extends esw {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    public void a(String string, SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, SFVector3 sFVector32, SFGUID sFGUID3) {
        int n2 = lut.Q(string);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZc);
        gmp2.setSpecialEffectType(n2);
        gmp2.setSourceObjectGUID(sFGUID);
        gmp2.setTargetObjectGUID(sFGUID2);
        gmp2.setTargetPosition(sFVector3);
        gmp2.setSourcePosition(sFVector32);
        gmp2.wC(3);
        this.MessageDelegator.w(gmp2);
    }

    public void a(String string, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
    }

    public void a(SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID3) {
        int n2 = lut.Q(sFComplexQuestDefinitionNew.QuestStartSourceSpecialEffect);
        if (n2 > 0) {
            this.a(n2, sFGUID, sFVector3, sFGUID2);
        }
        if ((n2 = lut.Q(sFComplexQuestDefinitionNew.QuestStartTargetSpecialEffect)) > 0) {
            this.a(n2, sFGUID, sFVector3, sFGUID2);
        }
        if ((n2 = lut.Q(sFComplexQuestDefinitionNew.QuestStartClientSpecialEffect)) > 0) {
            this.b(n2, sFGUID, sFVector3, sFGUID3);
        }
    }

    public void b(SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID3) {
        int n2 = lut.Q(sFComplexQuestDefinitionNew.QuestEndSourceSpecialEffect);
        if (n2 > 0) {
            this.a(n2, sFGUID, sFVector3, sFGUID2);
        }
        if ((n2 = lut.Q(sFComplexQuestDefinitionNew.QuestEndTargetSpecialEffect)) > 0) {
            this.a(n2, sFGUID, sFVector3, sFGUID2);
        }
        if ((n2 = lut.Q(sFComplexQuestDefinitionNew.QuestEndClientSpecialEffect)) > 0) {
            this.b(n2, sFGUID, sFVector3, sFGUID3);
        }
    }

    public void a(SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n2, SFGUID sFGUID3) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
        assert (sFSimpleQuestDefinitionNew != null);
        int n3 = lut.Q(sFSimpleQuestDefinitionNew.QuestStartSourceSpecialEffect);
        if (n3 > 0) {
            this.a(n3, sFGUID, sFVector3, sFGUID2);
        }
        if ((n3 = lut.Q(sFSimpleQuestDefinitionNew.QuestStartTargetSpecialEffect)) > 0) {
            this.a(n3, sFGUID, sFVector3, sFGUID2);
        }
        if ((n3 = lut.Q(sFSimpleQuestDefinitionNew.QuestStartClientSpecialEffect)) > 0) {
            this.b(n3, sFGUID, sFVector3, sFGUID3);
        }
    }

    public void b(SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n2, SFGUID sFGUID3) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
        assert (sFSimpleQuestDefinitionNew != null);
        int n3 = lut.Q(sFSimpleQuestDefinitionNew.QuestEndSourceSpecialEffect);
        if (n3 > 0) {
            this.a(n3, sFGUID, sFVector3, sFGUID2);
        }
        if ((n3 = lut.Q(sFSimpleQuestDefinitionNew.QuestEndTargetSpecialEffect)) > 0) {
            this.a(n3, sFGUID, sFVector3, sFGUID2);
        }
        if ((n3 = lut.Q(sFSimpleQuestDefinitionNew.QuestEndClientSpecialEffect)) > 0) {
            this.b(n3, sFGUID, sFVector3, sFGUID3);
        }
    }

    private void a(int n2, SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2) {
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZc);
        gmp2.setSpecialEffectType(n2);
        gmp2.setSourceObjectGUID(sFGUID2);
        gmp2.setTargetObjectGUID(sFGUID);
        gmp2.setTargetPosition(sFVector3);
        gmp2.setSourcePosition(sFVector3);
        gmp2.wC(1);
        this.MessageDelegator.w(gmp2);
    }

    private void b(int n2, SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2) {
        SFGUID sFGUID3 = this.MessageDelegator.bk(bvd.cUU);
        SFSpecialEffectConfig sFSpecialEffectConfig = new SFSpecialEffectConfig();
        sFSpecialEffectConfig.ConfigType = 3;
        sFSpecialEffectConfig.SpecialEffectType = n2;
        sFSpecialEffectConfig.StartTime = this.MessageDelegator.yx().TotalTime;
        sFSpecialEffectConfig.SourceObjectGUID = sFGUID;
        sFSpecialEffectConfig.SourcePosition = sFVector3;
        sFSpecialEffectConfig.TargetObjectGUID = sFGUID;
        sFSpecialEffectConfig.TargetPosition = sFVector3;
        SFGUID sFGUID4 = bvd.i(bvd.cZc, sFGUID2.getNodeID());
        ccc ccc2 = (ccc)this.MessageDelegator.a(13062, this.getGUID(), sFGUID4);
        ccc2.dxf = sFSpecialEffectConfig;
        ccc2.kl = bvd.f(sFGUID3, sFGUID2.getNodeID(), sFGUID.getObjectSpaceGUID());
        this.MessageDelegator.w(ccc2);
    }
}


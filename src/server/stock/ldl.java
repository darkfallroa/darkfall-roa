// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ldl
extends fgx {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 9219: {
                this.a((aw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void Ne() {
        assert (!this.iGL);
        assert (this.loN.TargetObjectGUID != null);
        assert (this.loN.brV != null);
        assert (this.loN.brW != null);
        SFGUID sFGUID = this.loN.TargetObjectGUID;
        buk buk2 = this.HM.bWI().eR().e(sFGUID);
        if (buk2 == null) {
            dkh.c(5, "SFUseItemSkill", "doAction() Could not find item " + sFGUID);
            return;
        }
        if (this.HM.bWI().bbf() && ResourceTree.isDescendant(buk2.br(), lft.lcN)) {
            this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_PREVENTS_SPAWNING);
            return;
        }
        this.ckA();
    }

    private void a(aw aw2) {
        assert (!this.iGL);
        assert (this.loO == null);
        if (aw2.bt <= 0) {
            return;
        }
        if (aw2.bt != this.getFunctionType()) {
            dkh.c(5, "SFUseItemSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            dkh.c(5, "SFUseItemSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + Oz.getName(aw2.bt) + "'");
            dkh.c(5, "SFUseItemSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + Oz.getName(this.getFunctionType()) + "'");
            return;
        }
        if (aw2.bs) {
            this.b(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.aOL();
        } else {
            this.cnZ();
        }
    }

    private void ckA() {
        ghu ghu2 = (ghu)this.MessageDelegator.a(9239, this.GUID, this.MessageDelegator.getGUID());
        ghu2.bt = this.getFunctionType();
        ghu2.aYS = 40;
        ghu2.TargetObjectGUID = ghu2.SourceObjectGUID = this.HM.bWI().getGUID();
        ghu2.IW = ghu2.SourceObjectGUID;
        ghu2.NG = this.HM.bWI().br();
        ghu2.IY = this.SkillType;
        ghu2.hoB = this.loN.TargetObjectGUID;
        ghu2.aCl = this.HM.bWI().bu().getPosition();
        ghu2.TargetPosition = this.loN.brV;
        ghu2.hoC = this.loN.brW;
        this.MessageDelegator.w(ghu2);
    }
}


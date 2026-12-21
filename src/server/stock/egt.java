// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;

public class egt
extends gyl {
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
    protected void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        assert (!this.iGL);
        assert (this.loN.TargetObjectGUID != null);
        assert (this.loO == null);
        this.aCE();
    }

    private void a(aw aw2) {
        if (aw2.bt <= 0) {
            dkh.c(5, "SFReviveSkill", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (aw2.bt != this.getFunctionType()) {
            dkh.c(5, "SFReviveSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            dkh.c(5, "SFReviveSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + Oz.getName(aw2.bt) + "'");
            dkh.c(5, "SFReviveSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + Oz.getName(this.getFunctionType()) + "'");
            return;
        }
        if (aw2.bs) {
            this.aOK();
            this.aOL();
            this.b(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
        } else {
            this.cnZ();
        }
    }

    private void aCE() {
        assert (this.loN != null);
        jfa jfa2 = (jfa)this.MessageDelegator.a(9247, this.GUID, this.MessageDelegator.getGUID());
        jfa2.aYS = 8;
        jfa2.bt = this.getFunctionType();
        jfa2.SourceObjectGUID = this.HM.bWI().getGUID();
        jfa2.TargetObjectGUID = this.loN.TargetObjectGUID;
        jfa2.IW = this.HM.bWI().getGUID();
        jfa2.NG = this.HM.bWI().br();
        jfa2.IY = this.SkillType;
        jfa2.SkillLevel = this.cdw();
        this.MessageDelegator.w(jfa2);
    }
}


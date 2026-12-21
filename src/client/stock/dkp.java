// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;

public class dkp
extends SFDurationSkillServer {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.FIRST_TIME && sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            assert (!this.vwm);
            assert (this.vul.TargetObjectGUID != null);
            assert (this.vum == null);
            this.iww();
        }
    }

    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFReviveSkill", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (fnl2.hig != this.ilv()) {
            nhv.aav(5, "SFReviveSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            nhv.aav(5, "SFReviveSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + nht.dww(fnl2.hig) + "'");
            nhv.aav(5, "SFReviveSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + nht.dww(this.ilv()) + "'");
            return;
        }
        if (fnl2.ahuc) {
            this.iui();
            this.iuk();
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
        } else {
            this.imi();
        }
    }

    private void iww() {
        assert (this.vul != null);
        foi foi2 = (foi)this.MessageDelegator.aap(9247, this.GUID, this.MessageDelegator.getGUID());
        foi2.ahvp = 8;
        foi2.hig = this.ilv();
        foi2.SourceObjectGUID = this.rcs.isy().getGUID();
        foi2.TargetObjectGUID = this.vul.TargetObjectGUID;
        foi2.hjk = this.rcs.isy().getGUID();
        foi2.hjl = this.rcs.isy().getResourceType();
        foi2.hjm = this.SkillType;
        foi2.SkillLevel = this.ioo();
        this.MessageDelegator.abd(foi2);
    }
}


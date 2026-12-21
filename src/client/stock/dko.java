// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dko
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
        int n;
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        cdi cdi2 = (cdi)this.rcs.isy().hag().fgb().ary(this.vul.TargetObjectGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFResearchSkill", "doPerform() inventory item is null");
            this.imi();
            return;
        }
        int n2 = n = rnn.fdv(cdi2.getResourceType()) ? cdi2.adj(10384) : this.vul.xep;
        if (n <= 0) {
            nhv.aav(5, "SFResearchSkill", "doPerform() not a researched skill: " + n);
            this.imi();
            return;
        }
        float f = 0.1f;
        this.aah(this.vul.TargetObjectGUID, n, f);
    }

    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFResearchSkill", "handleFunctionCompleteResultMessage() functionType is invalide.");
            return;
        }
        if (fnl2.hig != this.ilv()) {
            nhv.aav(5, "SFResearchSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            nhv.aav(5, "SFResearchSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + nht.dww(fnl2.hig) + "'");
            nhv.aav(5, "SFResearchSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + nht.dww(this.ilv()) + "'");
            return;
        }
        if (fnl2.ahuc) {
            this.iuk();
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
        } else {
            this.imi();
        }
    }

    private void aah(SFGUID sFGUID, int n, float f) {
        fog fog2 = (fog)this.MessageDelegator.aap(9253, this.GUID, this.MessageDelegator.getGUID());
        fog2.ahvp = 8;
        fog2.hig = this.ilv();
        fog2.TargetObjectGUID = fog2.SourceObjectGUID = this.rcs.isy().getGUID();
        fog2.hjk = fog2.SourceObjectGUID;
        fog2.hjl = this.rcs.isy().getResourceType();
        fog2.hjm = this.SkillType;
        fog2.wxh = n;
        fog2.ahwb = f;
        fog2.ahwd = sFGUID;
        this.MessageDelegator.abd(fog2);
    }
}


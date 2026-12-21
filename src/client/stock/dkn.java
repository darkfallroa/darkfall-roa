// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dkn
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
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        assert (!this.vwm);
        assert (this.vul.TargetObjectGUID != null);
        assert (this.vum == null);
        cdi cdi2 = (cdi)this.rcs.isy().hag().fgb().ary(this.vul.TargetObjectGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFReadSkill", "doPerform() Could not find item " + String.valueOf(this.vul.TargetObjectGUID));
            return;
        }
        int n = cdi2.adj(10384);
        if (n <= 0 && !qzr.acs(cdi2)) {
            nhv.aav(5, "SFReadSkill", "doPerform() Manual skilltype is invalid for " + String.valueOf(cdi2));
            return;
        }
        this.ach(cdi2.getGUID(), n);
    }

    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFReadSkill", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (fnl2.hig != this.ilv()) {
            nhv.aav(5, "SFReadSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            nhv.aav(5, "SFReadSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + nht.dww(fnl2.hig) + "'");
            nhv.aav(5, "SFReadSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + nht.dww(this.ilv()) + "'");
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

    private void ach(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        assert (n >= 0);
        fof fof2 = (fof)this.MessageDelegator.aap(9246, this.GUID, this.MessageDelegator.getGUID());
        fof2.ahvp = 8;
        fof2.hig = this.ilv();
        fof2.TargetObjectGUID = fof2.SourceObjectGUID = this.rcs.isy().getGUID();
        fof2.hjk = fof2.SourceObjectGUID;
        fof2.hjl = this.rcs.isy().getResourceType();
        fof2.hjm = this.SkillType;
        fof2.ahvz = sFGUID;
        fof2.ahwa = n;
        this.MessageDelegator.abd(fof2);
    }
}


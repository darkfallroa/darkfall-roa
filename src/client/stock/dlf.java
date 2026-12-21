// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dlf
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
        cdi cdi2 = (cdi)this.rcs.isy().hag().fgb().ary(this.vul.TargetObjectGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFOpenPackageSkill", "doPerform() Could not find item " + String.valueOf(this.vul.TargetObjectGUID));
            return;
        }
        int n = cdi2.getResourceType();
        if (n <= 0) {
            nhv.aav(5, "SFOpenPackageSkill", "doPerform() stuff stuff stuff");
            return;
        }
        this.acj(cdi2.getGUID(), n);
    }

    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFOpenPackageSkill", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (fnl2.hig != this.ilv()) {
            nhv.aav(5, "SFOpenPackageSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            nhv.aav(5, "SFOpenPackageSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + nht.dww(fnl2.hig) + "'");
            nhv.aav(5, "SFOpenPackageSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + nht.dww(this.ilv()) + "'");
            return;
        }
        if (fnl2.ahuc) {
            this.iuk();
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
        } else {
            this.imi();
        }
    }

    private void acj(SFGUID sFGUID, int n) {
        foc foc2 = (foc)this.MessageDelegator.aap(9252, this.GUID, this.MessageDelegator.getGUID());
        foc2.ahvp = 8;
        foc2.hig = this.ilv();
        foc2.TargetObjectGUID = foc2.SourceObjectGUID = this.rcs.isy().getGUID();
        foc2.hjk = foc2.SourceObjectGUID;
        foc2.hjl = this.rcs.isy().getResourceType();
        foc2.hjm = this.SkillType;
        foc2.ahvt = sFGUID;
        foc2.ahvs = n;
        this.MessageDelegator.abd(foc2);
    }
}


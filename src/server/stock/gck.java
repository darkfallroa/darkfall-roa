// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gck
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
        buk buk2 = (buk)this.HM.bWI().eR().rK().fo(this.loN.TargetObjectGUID);
        if (buk2 == null) {
            dkh.c(5, "SFReadSkill", "doPerform() Could not find item " + this.loN.TargetObjectGUID);
            return;
        }
        int n2 = buk2.jv(10384);
        if (n2 <= 0) {
            dkh.c(5, "SFReadSkill", "doPerform() Manual skilltype is invalid for " + buk2);
            return;
        }
        this.x(buk2.getGUID(), n2);
    }

    private void a(aw aw2) {
        if (aw2.bt <= 0) {
            dkh.c(5, "SFReadSkill", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (aw2.bt != this.getFunctionType()) {
            dkh.c(5, "SFReadSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            dkh.c(5, "SFReadSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + Oz.getName(aw2.bt) + "'");
            dkh.c(5, "SFReadSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + Oz.getName(this.getFunctionType()) + "'");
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

    private void x(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        gfz gfz2 = (gfz)this.MessageDelegator.a(9246, this.GUID, this.MessageDelegator.getGUID());
        gfz2.aYS = 8;
        gfz2.bt = this.getFunctionType();
        gfz2.TargetObjectGUID = gfz2.SourceObjectGUID = this.HM.bWI().getGUID();
        gfz2.IW = gfz2.SourceObjectGUID;
        gfz2.NG = this.HM.bWI().br();
        gfz2.IY = this.SkillType;
        gfz2.hjw = sFGUID;
        gfz2.hjx = n2;
        this.MessageDelegator.w(gfz2);
    }
}


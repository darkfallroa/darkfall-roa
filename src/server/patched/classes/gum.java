// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class gum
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
    protected void ZO() {
    }

    @Override
    protected void ZP() {
        assert (this.iGL);
        assert (this.loO != null);
        this.g(this.loO);
    }

    private void a(aw aw2) {
        assert (this.iGL);
        assert (this.loO != null);
        if (aw2.bt <= 0) {
            dkh.c((int)5, (String)"SFSkinningSkill", (String)"handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (aw2.bt != this.getFunctionType()) {
            dkh.c((int)5, (String)"SFSkinningSkill", (String)"handleFunctionCompletionResultMessage() FunctionType are different.");
            dkh.c((int)5, (String)"SFSkinningSkill", (String)("handleFunctionCompletionResultMessage() Message.FunctionType='" + Oz.getName(aw2.bt) + "'"));
            dkh.c((int)5, (String)"SFSkinningSkill", (String)("handleFunctionCompletionResultMessage() Skill.FunctionType='" + Oz.getName(this.getFunctionType()) + "'"));
            return;
        }
        bib bib2 = this.HM.lw(this.GUID);
        if (bib2 == null) {
            dkh.c((int)5, (String)"SFSkinningSkill", (String)("handleFunctionCompletionResultMessage() ParentSkill of skill '" + this.getName() + "' was not found."));
            return;
        }
        if (aw2.bs) {
            this.atU().bl((kor)bib2);
            bib bib3 = bib2;
            DfExperience.gather((kor)bib3);
            bib3.aOL();
            bib2.a(SFSkillConstants.SkillPartTypes.SKILLPART_FUNCTION_COMPLETED, this.loO);
        } else {
            bib2.cnZ();
        }
    }

    private void g(oe oe2) {
        assert (oe2 != null);
        kor kor2 = this.HM.jm(oe2.IY);
        if (kor2 == null) {
            dkh.c((int)5, (String)"SFSkinningSkill", (String)("sendFunctionSkinningMessage() ContainerSkill '" + Xl.getName(oe2.IY) + "' was not found."));
            assert (false);
            return;
        }
        float f = djw.c(kor2, 1544);
        if (f <= 0.0f || f > 1.000005f) {
            dkh.c((int)5, (String)"SFSkinningSkill", (String)("sendFunctionSkinningMessage() ProbabilityBase is invalid: " + f));
            f = izc.r((float)f, (float)0.0f, (float)1.0f);
        }
        gxr gxr2 = (gxr)this.MessageDelegator.a(9236, this.GUID, this.MessageDelegator.getGUID());
        gxr2.aYS = 8;
        gxr2.bt = this.getFunctionType();
        gxr2.SourceObjectGUID = oe2.IW;
        gxr2.TargetObjectGUID = oe2.TargetObjectGUID;
        gxr2.IW = oe2.IW;
        gxr2.NG = this.HM.bWI().br();
        gxr2.IY = oe2.IY;
        gxr2.hML = f;
        this.MessageDelegator.y((SFMessageBase)gxr2);
    }
}


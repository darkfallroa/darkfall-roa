// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class dlk
extends djq {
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
    public void imn() {
    }

    @Override
    public void imr() {
        assert (this.vwm);
        assert (this.vum != null);
        this.aai(this.vum);
    }

    private void aaa(fnl fnl2) {
        assert (this.vwm);
        assert (this.vum != null);
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFSkinningSkill", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (fnl2.hig != this.ilv()) {
            nhv.aav(5, "SFSkinningSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            nhv.aav(5, "SFSkinningSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + nht.dww(fnl2.hig) + "'");
            nhv.aav(5, "SFSkinningSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + nht.dww(this.ilv()) + "'");
            return;
        }
        djy djy2 = this.rcs.baz(this.GUID);
        if (djy2 == null) {
            nhv.aav(5, "SFSkinningSkill", "handleFunctionCompletionResultMessage() ParentSkill of skill '" + this.ioq() + "' was not found.");
            return;
        }
        if (fnl2.ahuc) {
            this.imh().afa(djy2);
            djy2.iuk();
            djy2.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED, this.vum);
        } else {
            djy2.imi();
        }
    }

    private void aai(dnq dnq2) {
        assert (dnq2 != null);
        dhf dhf2 = this.rcs.bzj(dnq2.hjm);
        if (dhf2 == null) {
            nhv.aav(5, "SFSkinningSkill", "sendFunctionSkinningMessage() ContainerSkill '" + kps.dww(dnq2.hjm) + "' was not found.");
            assert (false);
            return;
        }
        float f = dhk.aad(dhf2, 1544);
        if (f <= 0.0f || f > 1.000005f) {
            nhv.aav(5, "SFSkinningSkill", "sendFunctionSkinningMessage() ProbabilityBase is invalid: " + f);
            f = nhd.aax(f, 0.0f, 1.0f);
        }
        fol fol2 = (fol)this.MessageDelegator.aap(9236, this.GUID, this.MessageDelegator.getGUID());
        fol2.ahvp = 8;
        fol2.hig = this.ilv();
        fol2.SourceObjectGUID = dnq2.hjk;
        fol2.TargetObjectGUID = dnq2.TargetObjectGUID;
        fol2.hjk = dnq2.hjk;
        fol2.hjl = this.rcs.isy().getResourceType();
        fol2.hjm = dnq2.hjm;
        fol2.ahwi = f;
        this.MessageDelegator.abg(fol2);
    }
}


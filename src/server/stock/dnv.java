// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dnv
extends fgx {
    private buk exc = null;
    private ajo ahZ = null;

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
        SFGUID sFGUID = this.loN.TargetObjectGUID;
        this.exc = this.HM.bWI().atB().e(this.loN.TargetObjectGUID);
        if (this.exc == null) {
            dkh.c(5, "SFConsumeSkill", "doAction() Could not find item " + this.loN.TargetObjectGUID);
            this.cnZ();
            return;
        }
        this.ahZ = this.HM.bWI().eR().rK().ccX().iA(this.loN.TargetObjectGUID);
        if (this.ahZ == null) {
            this.cnZ();
            return;
        }
        this.m(this.loN.TargetObjectGUID, this.exc.br());
    }

    @Override
    protected void ce() {
        super.ce();
        if (this.ahZ != null) {
            this.HM.bWI().eR().rK().ccX().a(this.exc.getGUID(), this.ahZ);
        }
        this.exc = null;
        this.ahZ = null;
    }

    private efr[] arD() {
        efr[] efrArray = new efr[]{(efr)this.HM.bWI().aup().jt(160).FF(), (efr)this.HM.bWI().aup().jt(176).FF(), (efr)this.HM.bWI().aup().jt(192).FF(), (efr)this.HM.bWI().aup().jt(208).FF(), (efr)this.HM.bWI().aup().jt(224).FF(), (efr)this.HM.bWI().aup().jt(240).FF()};
        return efrArray;
    }

    private void a(aw aw2) {
        assert (!this.iGL);
        if (aw2.bt <= 0) {
            dkh.c(5, "SFConsumeSkill", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (aw2.bt != this.getFunctionType()) {
            dkh.c(5, "SFConsumeSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            dkh.c(5, "SFConsumeSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + Oz.getName(aw2.bt) + "'");
            dkh.c(5, "SFConsumeSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + Oz.getName(this.getFunctionType()) + "'");
            return;
        }
        if (aw2.bs) {
            if (this.HM == null || this.HM.bWI() == null || this.HM.bWI().eR() == null || this.exc == null) {
                dkh.c(5, "SFConsumeSkill", "handleFunctionCompletionResultMessage() NULL check here.");
                this.cnZ();
            } else {
                this.b(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
                this.aOL();
                ((gxu)this.HM.bWI().eR().rK()).a(this.exc.getGUID(), this.ahZ, 1);
            }
        } else {
            this.cnZ();
        }
    }

    private void m(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        jya jya2 = (jya)this.MessageDelegator.a(9225, this.GUID, this.MessageDelegator.getGUID());
        jya2.bt = this.getFunctionType();
        jya2.aYS = 8;
        jya2.SourceObjectGUID = this.HM.bWI().getGUID();
        jya2.TargetObjectGUID = sFGUID;
        jya2.IW = jya2.SourceObjectGUID;
        jya2.NG = this.HM.bWI().br();
        jya2.IY = this.gQ();
        jya2.hQ = this.hQ;
        if (this.SkillType == arc.aQD) {
            jya2.jUk = lgv.a((beo)this.HM.bWI(), n2);
        }
        if (ResourceTree.isDescendant(this.exc.br(), lft.lam)) {
            jya2.jUl = this.arD();
        }
        this.MessageDelegator.w(jya2);
    }
}


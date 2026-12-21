// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;

public class kcn
extends gyl {
    private boolean hON = false;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1028: {
                this.a((djh)sFMessageBase);
                break;
            }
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
    protected boolean a(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && this.hON) {
            return true;
        }
        return super.a(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    protected void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        boolean bl2;
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            return;
        }
        assert (!this.iGL);
        assert (this.loN.TargetObjectGUID != null);
        assert (this.loO == null);
        assert (!this.hON);
        jis jis2 = this.HM.bWI().Kw();
        if (jis2 == null) {
            this.jZ();
            return;
        }
        if (jis2.bRc()) {
            this.jZ();
            return;
        }
        jis2.nd(true);
        keb keb2 = this.HM.bWI().iH().LI();
        if (keb2.Xa() || keb2.bXY()) {
            if (!this.cvW()) {
                jis2.nd(false);
            }
            this.jZ();
            return;
        }
        if (this.loN.IU == null) {
            dkh.c(5, "SFUseObjectSkill", "doPerform() TargetMeshObjectGUID is null.");
            jis2.nd(false);
            this.jZ();
            return;
        }
        if (knm.kCh) {
            this.loN.TargetObjectGUID = this.HM.bWI().getGUID();
            this.loN.IU = this.HM.bWI().bu().getGUID();
            this.loN.TargetResourceType = this.HM.bWI().br();
        }
        if ((bl2 = this.HM.bWI().bbf()) && lft.JR(this.loN.TargetResourceType)) {
            ((beo)this.HM.bWI()).a(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_PREVENTS_ATTACHING_AND_MOUNTING, (hbe[])null);
            jis2.nd(false);
            this.jZ();
            return;
        }
        if (this.loN.TargetObjectGUID.equals(bvd.cVR)) {
            this.bXa();
            this.jZ();
        } else {
            djh djh2 = (djh)this.MessageDelegator.a(1028, this.GUID, this.loN.IU);
            djh2.jse = true;
            djh2.bu = this.hQ;
            this.MessageDelegator.w(djh2);
            this.hON = true;
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        if (!this.hON) {
            return;
        }
        this.hON = false;
        this.HM.bWI().Kw().nd(false);
        this.jZ();
    }

    @Override
    protected void ce() {
        super.ce();
        this.hON = false;
    }

    private void a(aw aw2) {
        if (aw2.bt <= 0) {
            return;
        }
        if (aw2.bs) {
            this.b(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.aOL();
        } else {
            this.HM.bWI().Kw().nd(false);
            this.cnZ();
        }
    }

    private void a(djh djh2) {
        if (!this.hON) {
            return;
        }
        if (djh2.bu != this.hQ) {
            return;
        }
        this.hON = false;
        if (djh2.Position != null) {
            if (this.a(this.loN.TargetResourceType, this.loN.brV, djh2.Position)) {
                this.bXa();
            } else {
                this.HM.bWI().Kw().nd(false);
            }
        }
        this.jZ();
    }

    private void bXa() {
        assert (this.loN.TargetObjectGUID != null);
        assert (this.loN.IU != null);
        assert (this.loN.TargetResourceType > 0);
        assert (this.loN.hS);
        lco lco2 = (lco)this.MessageDelegator.a(9240, this.GUID, this.MessageDelegator.getGUID());
        lco2.aYS = 8;
        lco2.bt = this.getFunctionType();
        lco2.SourceObjectGUID = this.HM.bWI().getGUID();
        lco2.TargetObjectGUID = this.loN.TargetObjectGUID;
        lco2.IW = lco2.SourceObjectGUID;
        lco2.NG = this.HM.bWI().br();
        lco2.IY = this.SkillType;
        lco2.TargetPosition = this.loN.brV;
        lco2.IU = this.loN.IU;
        lco2.ano = this.atU().uD();
        if (this.loN.TargetObjectGUID.equals(bvd.cVR)) {
            lco2.TargetObjectGUID = bvd.cZl;
            lco2.TargetResourceType = this.loN.TargetResourceType;
        }
        this.MessageDelegator.w(lco2);
    }

    private boolean cvW() {
        assert (this.loN.TargetObjectGUID != null);
        assert (this.loN.hS);
        if (this.loN.TargetObjectGUID.equals(bvd.cVR)) {
            dkh.c(5, "SFUseObjectSkill", "startUseFunctionForExternalObject() TargetObjectGUID=" + this.loN.TargetObjectGUID);
            return false;
        }
        lco lco2 = (lco)this.MessageDelegator.a(9240, this.GUID, this.MessageDelegator.getGUID());
        lco2.aYS = 8;
        lco2.bt = this.getFunctionType();
        lco2.SourceObjectGUID = this.HM.bWI().getGUID();
        lco2.TargetObjectGUID = this.loN.TargetObjectGUID;
        lco2.IW = lco2.SourceObjectGUID;
        lco2.NG = this.HM.bWI().br();
        lco2.IY = this.SkillType;
        lco2.TargetPosition = this.loN.brV;
        this.MessageDelegator.w(lco2);
        return true;
    }
}


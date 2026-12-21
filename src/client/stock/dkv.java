// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;

public class dkv
extends SFDurationSkillServer {
    private boolean xic = false;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1028: {
                this.aaa((gde)sFMessageBase);
                break;
            }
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
    public boolean aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && this.xic) {
            return true;
        }
        return super.aab(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        boolean bl;
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            return;
        }
        assert (!this.vwm);
        assert (this.vul.TargetObjectGUID != null);
        assert (this.vum == null);
        assert (!this.xic);
        aiq aiq2 = this.rcs.isy().bes();
        if (aiq2 == null) {
            this.inh();
            return;
        }
        if (aiq2.ayi()) {
            this.inh();
            return;
        }
        aiq2.ada(true);
        cnw cnw2 = this.rcs.isy().hah().goy();
        if (cnw2.dpb() || cnw2.goe()) {
            if (!this.iwy()) {
                aiq2.ada(false);
            }
            this.inh();
            return;
        }
        if (this.vul.njt == null) {
            nhv.aav(5, "SFUseObjectSkill", "doPerform() TargetMeshObjectGUID is null.");
            aiq2.ada(false);
            this.inh();
            return;
        }
        if (ddt.txx) {
            this.vul.TargetObjectGUID = this.rcs.isy().getGUID();
            this.vul.njt = this.rcs.isy().gdz().getGUID();
            this.vul.TargetResourceType = this.rcs.isy().getResourceType();
        }
        if ((bl = this.rcs.isy().gwg()) && SFResourceConstants.bti(this.vul.TargetResourceType)) {
            ((cux)this.rcs.isy()).aad(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_PREVENTS_ATTACHING_AND_MOUNTING, (nlg[])null);
            aiq2.ada(false);
            this.inh();
            return;
        }
        if (this.vul.TargetObjectGUID.equals(net.boys)) {
            this.iwx();
            this.inh();
        } else {
            gde gde2 = (gde)this.MessageDelegator.aap(1028, this.GUID, this.vul.njt);
            gde2.acom = true;
            gde2.nhn = this.hjo;
            this.MessageDelegator.abd(gde2);
            this.xic = true;
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        if (!this.xic) {
            return;
        }
        this.xic = false;
        this.rcs.isy().bes().ada(false);
        this.inh();
    }

    @Override
    public void imm() {
        super.imm();
        this.xic = false;
    }

    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            return;
        }
        if (fnl2.ahuc) {
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.iuk();
        } else {
            this.rcs.isy().bes().ada(false);
            this.imi();
        }
    }

    private void aaa(gde gde2) {
        if (!this.xic) {
            return;
        }
        if (gde2.nhn != this.hjo) {
            return;
        }
        this.xic = false;
        if (gde2.Position != null) {
            if (this.aaa(this.vul.TargetResourceType, this.vul.nev, gde2.Position)) {
                this.iwx();
            } else {
                this.rcs.isy().bes().ada(false);
            }
        }
        this.inh();
    }

    private void iwx() {
        assert (this.vul.TargetObjectGUID != null);
        assert (this.vul.njt != null);
        assert (this.vul.TargetResourceType > 0);
        assert (this.vul.xoo);
        fow fow2 = (fow)this.MessageDelegator.aap(9240, this.GUID, this.MessageDelegator.getGUID());
        fow2.ahvp = 8;
        fow2.hig = this.ilv();
        fow2.SourceObjectGUID = this.rcs.isy().getGUID();
        fow2.TargetObjectGUID = this.vul.TargetObjectGUID;
        fow2.hjk = fow2.SourceObjectGUID;
        fow2.hjl = this.rcs.isy().getResourceType();
        fow2.hjm = this.SkillType;
        fow2.xoi = this.vul.xoi;
        fow2.TargetPosition = this.vul.nev;
        fow2.njt = this.vul.njt;
        fow2.dcl = this.imh().axt();
        fow2.ahwp = this.rcs.isy().gwg();
        fow2.ahwq = this.rcs.isy().ayu() < 2;
        fow2.lgd = this.rcs.isy().ayu();
        fow2.CauseObjectLawful = this.iwz();
        fow2.CauseObjectAlignmentSuspicious = this.rcs.isy().bes().ayv();
        fow2.CauseObjectRaceAlliance = this.rcs.isy().bes().bbc().ordinal();
        fow2.CauseObjectDuelData = this.rcs.isy().bes().bbf();
        afo afo2 = this.rcs.isy().gvx();
        if (afo2 != null) {
            fow2.afnz = afo2.adj(9843);
        }
        if (this.vul.TargetObjectGUID.equals(net.boys)) {
            fow2.TargetObjectGUID = net.bpgj;
            fow2.TargetResourceType = this.vul.TargetResourceType;
        }
        this.MessageDelegator.abd(fow2);
    }

    private boolean iwy() {
        assert (this.vul.TargetObjectGUID != null);
        assert (this.vul.xoo);
        if (this.vul.TargetObjectGUID.equals(net.boys)) {
            nhv.aav(5, "SFUseObjectSkill", "startUseFunctionForExternalObject() TargetObjectGUID=" + String.valueOf(this.vul.TargetObjectGUID));
            return false;
        }
        fow fow2 = (fow)this.MessageDelegator.aap(9240, this.GUID, this.MessageDelegator.getGUID());
        fow2.ahvp = 8;
        fow2.hig = this.ilv();
        fow2.SourceObjectGUID = this.rcs.isy().getGUID();
        fow2.TargetObjectGUID = this.vul.TargetObjectGUID;
        fow2.hjk = fow2.SourceObjectGUID;
        fow2.hjl = this.rcs.isy().getResourceType();
        fow2.hjm = this.SkillType;
        fow2.TargetPosition = this.vul.nev;
        afo afo2 = this.rcs.isy().gvx();
        if (afo2 != null) {
            fow2.afnz = afo2.adj(9843);
        }
        this.MessageDelegator.abd(fow2);
        return true;
    }

    private boolean iwz() {
        aiq aiq2 = this.rcs.isy().bes();
        if (aiq2 == null) {
            return false;
        }
        return aiq2.isLawful();
    }
}


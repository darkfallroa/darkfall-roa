// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dlj
extends djq {
    private boolean xlf = false;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            default: 
        }
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public boolean aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && this.xlf) {
            return true;
        }
        return super.aab(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    public void imm() {
        super.imm();
        this.xlf = false;
    }

    @Override
    public void imp() {
        if (this.vul.njt == null) {
            nhv.aav(5, "SFScanResourceSkill", "doAction() TargetMeshObjectGUID is null.");
            return;
        }
        if (this.vul.TargetResourceType <= 0) {
            return;
        }
        this.ack(this.vul.njt, this.vul.TargetResourceType);
    }

    private void ack(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        assert (n >= 0);
        gof gof2 = (gof)this.MessageDelegator.aap(6168, this.GUID, net.bpgr);
        gof2.ajg = sFGUID;
        gof2.ResourceType = n;
        this.MessageDelegator.abd(gof2);
        this.xlf = true;
    }

    private void aac(gog gog2) {
        assert (this.xlf);
        this.xlf = false;
        SFGUID sFGUID = this.imh().ity();
        gog2.bfa(sFGUID);
        gog2.aal(this.GUID);
        this.MessageDelegator.abd(gog2);
    }
}


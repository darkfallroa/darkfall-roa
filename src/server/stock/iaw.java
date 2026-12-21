// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class iaw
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
        assert (!this.hON);
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            assert (!this.iGL);
            assert (this.loN.TargetObjectGUID != null);
            assert (this.loO == null);
        } else if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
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
        if (djh2.Position != null && this.a(this.loN.TargetResourceType, this.HM.bWI().bu().getPosition(), djh2.Position)) {
            this.jC(this.loN.TargetObjectGUID);
        }
        this.jZ();
    }

    private void jC(SFGUID sFGUID) {
        assert (sFGUID != null);
        fzp fzp2 = (fzp)this.MessageDelegator.a(9238, this.GUID, this.MessageDelegator.getGUID());
        fzp2.aYS = 8;
        fzp2.bt = this.getFunctionType();
        fzp2.SourceObjectGUID = this.HM.bWI().getGUID();
        fzp2.TargetObjectGUID = sFGUID;
        fzp2.IW = fzp2.SourceObjectGUID;
        fzp2.NG = this.HM.bWI().br();
        fzp2.IY = this.SkillType;
        fzp2.glf = this.HM.bWI().br();
        fzp2.aCl = this.HM.bWI().bu().getPosition();
        fzp2.aNO = this.HM.bWI().eR().rK().getGUID();
        this.MessageDelegator.w(fzp2);
    }
}


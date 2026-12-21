// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gyz
extends gyl {
    private boolean hON = false;
    private boolean fO = false;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1028: {
                this.a((djh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected final boolean a(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && this.hON) {
            this.fO = true;
            return true;
        }
        return super.a(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    protected final void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.FIRST_TIME && sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            if (this.loN.TargetObjectGUID == null) {
                dkh.c(5, "SFRepairingSkill", "doPerform() TargetObjectGUID is null.");
                this.jZ();
                return;
            }
            fx fx2 = this.bmm();
            if (fx2 == null) {
                dkh.c(5, "SFRepairingSkill", "doPerform() No constraint found in skill '" + this.getName() + "'");
                this.jZ();
                return;
            }
            djh djh2 = (djh)this.MessageDelegator.a(1028, this.GUID, this.loN.TargetObjectGUID);
            djh2.mP(true);
            djh2.bu = this.hQ;
            this.MessageDelegator.w(djh2);
            this.hON = true;
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        this.hON = false;
        if (this.fO) {
            this.jZ();
        }
    }

    @Override
    protected final void ce() {
        super.ce();
        this.hON = false;
        this.fO = false;
    }

    private void a(djh djh2) {
        if (djh2.bu != this.hQ) {
            dkh.c(5, "SFRepairingSkill", "handleObjectPositionInfoMessage() Invalid messagetag provided: " + djh2.bu);
            dkh.c(5, "SFRepairingSkill", "handleObjectPositionInfoMessage() SessionID=" + this.hQ);
            return;
        }
        assert (this.hON);
        this.hON = false;
        boolean bl2 = true;
        if (djh2.Position == null) {
            dkh.c(5, "SFRepairingSkill", "handleObjectPositionInfoMessage() Position is null.");
            bl2 = false;
        } else if (!this.b(this.loN.TargetResourceType, this.HM.bWI().bu().getPosition(), djh2.Position)) {
            bl2 = false;
        }
        fx fx2 = this.bmm();
        if (fx2 == null) {
            dkh.c(5, "SFRepairingSkill", "handleObjectPositionInfoMessage() No constraint found in skill '" + this.getName() + "'");
            bl2 = false;
        }
        if (!bl2) {
            this.blR();
            return;
        }
        gxu gxu2 = (gxu)this.HM.bWI().eR().rK();
        gxu2.c(fx2.Sa());
        SFGUID sFGUID = this.aON();
        if (sFGUID == null) {
            dkh.c(5, "SFRepairingSkill", "handleObjectPositionInfoMessage() ToolItemGUID is null.");
            return;
        }
        boolean bl3 = this.atU().a(sFGUID, this);
        if (!bl3) {
            float f2 = this.HG(1542);
            this.g(this.loN.TargetObjectGUID, f2);
        }
        if (this.fO) {
            this.jZ();
        }
    }

    private float yk(int n2) {
        assert (n2 > 0);
        ecf ecf2 = (ecf)hsj.bwG().get(n2);
        if (ecf2 == null) {
            return 26.0f;
        }
        return ecf2.fea;
    }

    private fx bmm() {
        if (this.dMO == null) {
            dkh.c(5, "SFRepairingSkill", "getResourceQuantityConstraint() No constraints added to skill '" + this.getName() + "'");
            return null;
        }
        int n2 = this.dMO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            fx fx2;
            if (!(this.dMO[i2] instanceof fx) || (fx2 = (fx)this.dMO[i2]).br() != lft.laF) continue;
            return fx2;
        }
        return null;
    }

    private void g(SFGUID sFGUID, float f2) {
        assert (sFGUID != null);
        assert (f2 > 0.0f);
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = this.getFunctionType();
        gsx2.SourceObjectGUID = this.HM.bWI().getGUID();
        gsx2.TargetObjectGUID = sFGUID;
        gsx2.IW = gsx2.SourceObjectGUID;
        gsx2.NG = this.HM.bWI().br();
        gsx2.IY = this.SkillType;
        gsx2.IZ = 0.0f;
        gsx2.Magnitude = f2;
        gsx2.Duration = 0.0;
        gsx2.hFe = 0.0f;
        gsx2.a(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
        gsx2.hQ = this.hQ;
        gsx2.EffectType = mk.un;
        gsx2.dva = 0;
        gsx2.dvb = 1;
        gsx2.EffectDuration = -3.0;
        gsx2.SourcePosition = null;
        this.MessageDelegator.x(gsx2);
    }

    private boolean b(int n2, SFVector3 sFVector3, SFVector3 sFVector32) {
        float f2;
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        float f3 = sFVector3.distanceLength(sFVector32);
        return f3 <= (f2 = this.yk(n2));
    }
}


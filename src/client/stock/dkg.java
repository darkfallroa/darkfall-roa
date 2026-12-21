// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dkg
extends SFDurationSkillServer {
    private boolean xic = false;
    private boolean xid = false;
    private boolean xie = false;
    private boolean xia = false;
    private SFVector3 coro = null;
    private boolean xif = false;
    private SFGUID xig = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1028: {
                this.aaa((gde)sFMessageBase);
                break;
            }
            case 5634: {
                this.aaa((gdr)sFMessageBase);
                break;
            }
            case 3083: {
                this.aaa((eqi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final boolean aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && (this.xic || this.xid || this.xie)) {
            this.xia = true;
            return true;
        }
        return super.aab(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    public final void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            if (SFResourceConstants.bqp(this.vul.TargetResourceType)) {
                this.iwk();
            } else if (this.vul.TargetObjectGUID != null && dkg.cau(this.vul.TargetResourceType)) {
                this.iwm();
            }
        } else if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            if (this.vul.TargetObjectGUID == null) {
                nhv.aav(5, "SFRepairingSkill", "doPerform() TargetObjectGUID is null.");
                this.inh();
                return;
            }
            ayp ayp2 = this.iwo();
            if (ayp2 == null) {
                nhv.aav(5, "SFRepairingSkill", "doPerform() No constraint found in skill '" + this.ioq() + "'");
                this.inh();
                return;
            }
            gde gde2 = (gde)this.MessageDelegator.aap(1028, this.GUID, this.vul.TargetObjectGUID);
            gde2.avf(true);
            gde2.nhn = this.hjo;
            this.MessageDelegator.abd(gde2);
            this.xic = true;
        }
    }

    private void iwk() {
        gdq gdq2 = (gdq)this.MessageDelegator.aap(5633, this.GUID, this.vul.TargetObjectGUID);
        gdq2.blt(this.hjo);
        gdq2.aiwd = 2;
        gdq2.nok = new int[]{11136};
        this.MessageDelegator.abd(gdq2);
    }

    private void aaa(gdr gdr2) {
        if (gdr2.hqo() != this.hjo) {
            return;
        }
        afm[] afmArray = gdr2.caq;
        if (afmArray == null) {
            nhv.acy("handleObjectInfoAttributeResponse", "handleObjectInfoAttributeResponse() Attributes array is null.");
            return;
        }
        afm afm2 = afmArray[0];
        if (afm2.getType() != 11136) {
            nhv.acy("handleObjectInfoAttributeResponse", "handleObjectInfoAttributeResponse() Received wrong attribute type: " + afm2.getType());
            return;
        }
        if (this.rcs.isy().bes() == null) {
            nhv.acy("handleObjectInfoAttributeResponse", "handleObjectInfoAttributeResponse() Null PSO ");
            return;
        }
        aiq aiq2 = this.rcs.isy().bes();
        int n = ((afx)afm2).aop();
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(n);
        if (!SFDarkfallAlignmentRules.aab(sFRaceAlliance, aiq2.bbc(), aiq2.isLawful(), aiq2.ayv())) {
            this.rcs.isy().bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_CANNOT_REPAIR_THIS_FACTION_STRUCTURE);
            this.ius();
            return;
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        this.xic = false;
        this.xid = false;
        this.xie = false;
        this.iwn();
        if (this.xia) {
            this.inh();
        }
    }

    @Override
    public final void imm() {
        super.imm();
        this.iwn();
        this.xic = false;
        this.xid = false;
        this.xie = false;
        this.xia = false;
    }

    private void aaa(gde gde2) {
        Object object;
        if (gde2.nhn != this.hjo) {
            nhv.aav(5, "SFRepairingSkill", "handleObjectPositionInfoMessage() Invalid messagetag provided: " + gde2.nhn);
            nhv.aav(5, "SFRepairingSkill", "handleObjectPositionInfoMessage() SessionID=" + this.hjo);
            return;
        }
        assert (this.xic);
        this.xic = false;
        boolean bl = true;
        if (this.vul.TargetResourceType == SFResourceConstants.vey) {
            nhv.aav(5, "SFRepairingSkill", "handleObjectPositionInfoMessage() Cant repair VCP!");
            object = net.acu(net.bpdb, this.rcs.isy().hbg().axt());
            this.aag((SFGUID)object, SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_CANNOT_REPAIR, new nlg[0]);
            bl = false;
        } else if (gde2.Position == null) {
            nhv.aav(5, "SFRepairingSkill", "handleObjectPositionInfoMessage() Position is null.");
            bl = false;
        } else if (!this.aab(this.vul.TargetResourceType, this.rcs.isy().gdz().gav(), gde2.Position)) {
            bl = false;
        }
        object = this.iwo();
        if (object == null) {
            nhv.aav(5, "SFRepairingSkill", "handleObjectPositionInfoMessage() No constraint found in skill '" + this.ioq() + "'");
            bl = false;
        }
        if (!bl) {
            this.ius();
            return;
        }
        if (dkg.cau(this.vul.TargetResourceType)) {
            this.iwl();
            return;
        }
        this.coro = gde2.Position;
        this.aaa((ayp)object);
    }

    private void iwl() {
        eqh eqh2 = (eqh)this.MessageDelegator.aap(3082, this.GUID, this.vul.TargetObjectGUID);
        eqh2.afub = this.rcs.isy().getGUID();
        eqh2.nhn = this.hjo;
        eqh2.afuc = false;
        eqh2.avf(true);
        this.MessageDelegator.abd(eqh2);
        this.xig = this.vul.TargetObjectGUID;
        this.xid = true;
    }

    private void iwm() {
        eqh eqh2 = (eqh)this.MessageDelegator.aap(3082, this.GUID, this.vul.TargetObjectGUID);
        eqh2.afub = this.rcs.isy().getGUID();
        eqh2.nhn = this.hjo;
        eqh2.afuc = true;
        eqh2.avf(true);
        this.MessageDelegator.abd(eqh2);
        this.xig = this.vul.TargetObjectGUID;
        this.xie = true;
    }

    private void iwn() {
        if (!this.xif || this.xig == null) {
            this.xig = null;
            this.xif = false;
            return;
        }
        eqh eqh2 = (eqh)this.MessageDelegator.aap(3082, this.GUID, this.xig);
        eqh2.afub = this.rcs.isy().getGUID();
        eqh2.nhn = this.hjo;
        eqh2.afud = true;
        eqh2.avf(true);
        this.MessageDelegator.abd(eqh2);
        this.xif = false;
        this.xig = null;
    }

    private void aaa(eqi eqi2) {
        if (eqi2.nhn != this.hjo) {
            nhv.aav(5, "SFRepairingSkill", "handleRepairAuthorizationResponseMessage() Invalid messagetag: " + eqi2.nhn);
            return;
        }
        boolean bl = this.xie;
        this.xie = false;
        this.xid = false;
        if (!eqi2.afue) {
            SFGUID sFGUID = net.acu(net.bpdb, this.rcs.isy().hbg().axt());
            this.aag(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_SHIP_REPAIR_LIMIT_REACHED, new nly(Integer.toString(eqi2.afug)));
            this.ius();
            return;
        }
        this.xif = true;
        if (bl) {
            return;
        }
        ayp ayp2 = this.iwo();
        if (ayp2 == null) {
            nhv.aav(5, "SFRepairingSkill", "handleRepairAuthorizationResponseMessage() No constraint found in skill '" + this.ioq() + "'");
            this.ius();
            return;
        }
        this.aaa(ayp2);
    }

    private void aaa(ayp ayp2) {
        cec cec2 = (cec)this.rcs.isy().hag().fgb();
        cec2.aac(ayp2.cgi());
        SFGUID sFGUID = this.ium();
        if (sFGUID == null) {
            nhv.aav(5, "SFRepairingSkill", "performRepairWork() ToolItemGUID is null.");
            return;
        }
        boolean bl = this.imh().aab(sFGUID, this);
        if (!bl) {
            float f = this.bwi(1542);
            this.aam(this.vul.TargetObjectGUID, f);
            if (SFResourceConstants.bqp(this.vul.TargetResourceType) && this.rcs.isy().bes() != null) {
                this.rcs.isy().bes().adi(this.coro);
            }
        }
        if (this.xia) {
            this.inh();
        }
    }

    private static boolean cau(int n) {
        if (n <= 0) {
            return false;
        }
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.uub);
    }

    private void aag(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFGUID != null);
        assert (sFChatConstants$ChatNotificationType != null);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private float cav(int n) {
        assert (n > 0);
        dmn dmn2 = (dmn)SFGamelogicInfo.seg().get(n);
        if (dmn2 == null) {
            return 26.0f;
        }
        return dmn2.xou;
    }

    private ayp iwo() {
        if (this.vui == null) {
            nhv.aav(5, "SFRepairingSkill", "getResourceQuantityConstraint() No constraints added to skill '" + this.ioq() + "'");
            return null;
        }
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            ayp ayp2;
            if (!(this.vui[i] instanceof ayp) || (ayp2 = (ayp)this.vui[i]).cgd() != SFResourceConstants.uln) continue;
            return ayp2;
        }
        return null;
    }

    private void aam(SFGUID sFGUID, float f) {
        assert (sFGUID != null);
        assert (f > 0.0f);
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = this.ilv();
        fnp2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnp2.TargetObjectGUID = sFGUID;
        fnp2.hjk = fnp2.SourceObjectGUID;
        fnp2.hjl = this.rcs.isy().getResourceType();
        fnp2.hjm = this.SkillType;
        fnp2.xsw = 0.0f;
        fnp2.Magnitude = f;
        fnp2.Duration = 0.0;
        fnp2.ahui = 0.0f;
        fnp2.aaa(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
        fnp2.hjo = this.hjo;
        fnp2.EffectType = bsb.mqa;
        fnp2.hji = 0;
        fnp2.xku = 1;
        fnp2.EffectDuration = -3.0;
        fnp2.SourcePosition = null;
        this.MessageDelegator.abf(fnp2);
    }

    private boolean aab(int n, SFVector3 sFVector3, SFVector3 sFVector32) {
        float f;
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        float f2 = sFVector3.distanceLength(sFVector32);
        return f2 <= (f = this.cav(n));
    }
}


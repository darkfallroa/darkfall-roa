// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ClientParamTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants;
import spenefett.gamelogic.framework.object.skill.client.duration.movement.SFMovementDurationSkill;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dhs
extends SFActiveSkill {
    private static final double wyx = 3.01;
    private SFSkillConstants$ClientParamTypes wyy = null;
    private dnt wyz = null;
    private static double wza = 0.0;

    public final SFSkillConstants$ClientParamTypes iqw() {
        return this.wyy;
    }

    public final void aaa(SFSkillConstants$ClientParamTypes clientParamTypes) {
        this.wyy = clientParamTypes;
    }

    public final dnt iqx() {
        return this.wyz;
    }

    public final void aaa(dnt dnt2) {
        this.wyz = dnt2;
        if (this.wyz != null) {
            dns[] dnsArray = this.wyz.xth;
            int n = dnsArray.length;
            for (int i = 0; i < n; ++i) {
                if (!(dnsArray[i] instanceof dnr) || !(((dnr)dnsArray[i]).jba() instanceof dme)) continue;
                ((dme)((dnr)dnsArray[i]).jba()).afb(this);
            }
        }
    }

    @Override
    public final boolean inb() {
        assert (this.ilr() != null);
        switch (this.ilr()) {
            case PERFORMING: 
            case POST_ATTACK: {
                return true;
            }
        }
        return false;
    }

    public final azc iqy() {
        if (this.vui != null) {
            int n = this.vui.length;
            for (int i = 0; i < n; ++i) {
                if (this.vui[i].cej() != SFConstraintConstants$ConstraintTypes.TARGETING_CONSTRAINT) continue;
                return (azc)this.vui[i];
            }
        }
        return null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11033: {
                gze gze2 = (gze)sFMessageBase;
                asq[] asqArray = gze2.ajzz;
                this.aac(asqArray);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void aaa(grj grj2) {
        assert (this.Initialized);
        assert (this.ilr() != SFActiveSkill$SkillStates.IDLE);
        if (grj2 != null && grj2.ajry) {
            if (grj2.aej().getObjectSpaceGUID() != this.GUID.getObjectSpaceGUID() || grj2.aej().getObjectGUID() != this.GUID.getObjectGUID()) {
                nhv.aav(5, "SFClientSkill", "stopSkill() Message is not from serverskill.");
                nhv.aav(5, "SFClientSkill", "stopSkill() GUID=" + String.valueOf(this.GUID) + " Message.FromGUID=" + String.valueOf(grj2.aej()));
                return;
            }
            if (grj2.vuo) {
                this.vuo = true;
            }
            this.xfs();
            this.inc();
        } else if (this.ilr() == SFActiveSkill$SkillStates.PERFORMING && this.inq()) {
            if (this.iqz()) {
                super.aaa(grj2);
            } else {
                this.irb();
                this.vun = true;
            }
        } else {
            super.aaa(grj2);
        }
    }

    @Override
    public final boolean aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.IDLE) {
            return false;
        }
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING) {
            if (this.iqz()) {
                return false;
            }
            if (this.SkillType == SFSkillConstants.vyc) {
                return false;
            }
            if (this.inq()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void aqr(boolean bl) {
        super.aqr(bl);
        dne dne2 = (dne)this.vuj;
        if (bl && dne2.xqm) {
            this.irb();
        }
    }

    @Override
    public final void inl() {
        super.inl();
        if (this.wyz != null) {
            this.img().itv().cak(this.SkillType);
        }
    }

    @Override
    public final void inm() {
        super.inm();
        if (this.wyz != null) {
            this.img().itv().cak(this.SkillType);
        }
        this.irb();
    }

    @Override
    public final boolean imo() {
        if (this.wyz != null) {
            int n = this.wyz.xth.length;
            for (int i = 0; i < n; ++i) {
                if (!(this.wyz.xth[i] instanceof dnv)) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dhs dhs2 = (dhs)dhf2;
        dhs2.aaa(this.wyy);
        if (this.wyz != null) {
            dhs2.aaa(this.wyz.jbg());
        }
    }

    @Override
    public final void inx() {
        this.irb();
    }

    @Override
    public void aad(grh grh2) {
        super.aad(grh2);
        grh grh3 = null;
        if (grh2 == null) {
            grh3 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.img().itt());
            grh3.SkillType = this.SkillType;
            grh3.hjo = this.hjo;
        } else {
            grh3 = (grh)grh2.clone();
            grh3.aal(this.GUID);
            grh3.bfa(this.img().itt());
            grh3.hjo = this.hjo;
            if (SFGamelogicInfo.sbz().adz(grh2.SkillType, SFSkillConstants.wdm)) {
                grh3.xep = grh2.xep;
            }
        }
        grh3.ajru = SFDarkfallConfig.bpjk;
        switch (this.wyy) {
            case NO_PARAMS: {
                break;
            }
            case GUN_POSITIONAL_INFO: {
                assert (this.SkillType == SFSkillConstants.wgx || this.SkillType == SFSkillConstants.wgy);
                cuc cuc2 = (cuc)this.rcs.isy().hap();
                if (!cuc2.hdr() && !cuc2.hds()) {
                    nhv.aav(5, "SFClientSkill", "handleSkillStarted() SkillOwner is not controlling a gun or a guntank.");
                    return;
                }
                assert (cuc2.dtp() != null);
                grh3.ConfigType |= 0x20;
                grh3.dbh = this.MessageDelegator.fcs().TotalTime;
                if (cuc2.dtp() instanceof cyk) {
                    cyk cyk2 = (cyk)cuc2.dtp();
                    grh3.Position = cyk2.hub();
                    grh3.Rotation = cyk2.xbq();
                    break;
                }
                if (cuc2.dtp() instanceof cym) {
                    cym cym2 = (cym)cuc2.dtp();
                    if (cym2.hsg() == null) break;
                    grh3.Position = cym2.hsg().hub();
                    grh3.Rotation = cym2.hsg().xbq();
                    break;
                }
                assert (false);
                break;
            }
            case TARGETING_CONSTRAINT_DATA: {
                assert (!this.aad(SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING));
                assert (!this.aad(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK));
                azc azc2 = this.iqy();
                if (azc2 == null) {
                    nhv.aav(5, "SFClientSkill", "handleSkillStarted() Could not find a targetingconstraint in skill '" + this.ioq() + "'");
                    return;
                }
                chd chd2 = azc2.chb();
                grh3.ConfigType |= 0xC;
                grh3.TargetObjectGUID = chd2.dop();
                grh3.njt = chd2.cwn();
                grh3.TargetResourceType = chd2.getResourceType();
                grh3.TargetPosition = chd2.getPosition();
                break;
            }
            case VIEW_DATA: {
                if (this.aad(SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING) || this.aad(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK)) break;
                SFVector3 sFVector3 = this.rcs.bzy(this.SkillType);
                assert (sFVector3 != null);
                nir nir2 = chn.aus(this.rcs.isy().getGUID());
                if (nir2 == null) {
                    nhv.aav(5, "SFClientSkill", "handleSkillStarted() CameraRotation is not set. Skill='" + this.ioq() + "'");
                    nhv.aav(5, "SFClientSkill", "handleSkillStarted() GUID=" + String.valueOf(this.rcs.isy().getGUID()));
                    nhv.aav(5, "SFClientSkill", "handleSkillStarted() Resource='" + this.rcs.isy().gwa() + "'");
                    assert (false);
                    nir2 = new nir();
                }
                grh3.ConfigType |= 0x20;
                grh3.Position = sFVector3;
                grh3.Rotation = nir2;
                grh3.dbh = this.MessageDelegator.fcs().TotalTime;
                break;
            }
            default: {
                nhv.aav(5, "SFClientSkill", "handleSkillStarted() Invalid clientparamtype provided: " + String.valueOf((Object)this.wyy));
                return;
            }
        }
        this.MessageDelegator.abc(grh3);
    }

    @Override
    public void inf() {
        cnx cnx2;
        if (this.iqz()) {
            this.irb();
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wap) && (cnx2 = this.rcs.isy().hah()).goy().goe()) {
            cnx2.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STRAIGHTENED);
        }
    }

    @Override
    public final void aab(grl grl2) {
        grl grl3 = (grl)grl2.clone();
        grl3.aal(this.GUID);
        grl3.bfa(this.img().itt());
        grl3.hjo = this.hjo;
        this.MessageDelegator.abc(grl3);
    }

    @Override
    public void aaa(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.IDLE) {
            return;
        }
        if (sFActiveSkill$SkillStates2 == SFActiveSkill$SkillStates.PRE_ATTACK || sFActiveSkill$SkillStates2 == SFActiveSkill$SkillStates.PERFORMING) {
            this.aac(sFActiveSkill$SkillStates2);
        } else if (sFActiveSkill$SkillStates2 == SFActiveSkill$SkillStates.POST_ATTACK && this.ino() && this.iqz()) {
            this.aac(sFActiveSkill$SkillStates2);
        }
    }

    protected final boolean iqz() {
        if (this instanceof SFMovementDurationSkill) {
            return true;
        }
        return this instanceof dic;
    }

    @Override
    public void imm() {
        super.imm();
        if (this.wyz != null && this.img().itv().iuf()) {
            this.img().itv().cak(this.SkillType);
        }
    }

    private boolean ira() {
        if (this.MessageDelegator.fcs().TotalTime > wza + 3.01) {
            wza = this.MessageDelegator.fcs().TotalTime;
            return true;
        }
        return false;
    }

    private void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 1: {
                float f = this.cce();
                float f2 = ((ask)asq2).cxp;
                this.aku(f2);
                if (!this.Initialized || this.rcs == null) break;
                this.rcs.aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
                ((djd)this.rcs).aez(this);
                nmc nmc2 = new nmc(this.getSkillName());
                njq njq2 = (njq)SFGamelogicInfo.sbz().dxj(this.SkillType);
                if (!njq2.mjr()) break;
                if (SFGamelogicInfo.sbz().adz(this.SkillType, SFSkillConstants.wdc)) {
                    if (!dhs.acu(f, f2)) break;
                    this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_CRAFTING_TIER_UP, nmc2);
                    this.aaa(f2, 25, false);
                    break;
                }
                if (SFSkillPowerConstants.alb(f2) && !SFSkillPowerConstants.alb(f)) {
                    this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_POWERGROUP_MAX, nmc2);
                    this.aaa(f2, 20, true);
                    break;
                }
                if (!SFSkillPowerConstants.aaw(f, f2)) break;
                this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_POWERGROUP_UP, nmc2);
                this.aaa(f2, 20, false);
                break;
            }
            default: {
                nhv.aav(5, "SFClientSkill", "handlePropertyUpdate() Invalid PropertyID provided: " + asq2.dhv);
                return;
            }
        }
    }

    private void aaa(float f, int n, boolean bl) {
        int n2 = n > 0 ? (int)(f / (float)n) * n : Math.round(f);
        String string = new nmc(this.getSkillName()).fjh();
        ruy.crvz.aab(this.SkillType, string, n2, bl);
    }

    private static boolean acu(float f, float f2) {
        if (f2 <= f) {
            return false;
        }
        int n = (int)(f2 / 25.0f);
        int n2 = (int)(f / 25.0f);
        return n > n2;
    }

    private void aac(asq[] asqArray) {
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            if (asqArray[i] != null) {
                this.aaa(asqArray[i]);
                continue;
            }
            nhv.aav(5, "SFClientSkill", "handleSubscriptionEvent() GUID=" + String.valueOf(this.GUID) + " PropertyUpdate " + i + " is null.");
            assert (false);
        }
    }

    private void aac(SFActiveSkill$SkillStates sFActiveSkill$SkillStates) {
        switch (sFActiveSkill$SkillStates) {
            case PERFORMING: 
            case POST_ATTACK: 
            case PRE_ATTACK: {
                break;
            }
            default: {
                nhv.aav(5, "SFClientSkill", "sendSkillStateChangeMessage() Message sent while in unhandled state: " + String.valueOf((Object)sFActiveSkill$SkillStates));
                assert (false);
                break;
            }
        }
        gri gri2 = (gri)this.MessageDelegator.aap(4620, this.GUID, this.img().itt());
        gri2.SkillType = this.SkillType;
        gri2.hjo = this.hjo;
        gri2.ajrx = sFActiveSkill$SkillStates.ordinal();
        if (this.wyy == SFSkillConstants$ClientParamTypes.VIEW_DATA && sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING) {
            SFVector3 sFVector3 = null;
            nir nir2 = null;
            if (this.rcs.isy().hah().goy().goe()) {
                cub cub2 = (cub)((Object)this.rcs.isy().hap());
                assert (cub2.dtp() != null);
                sFVector3 = cub2.dtp().gdz().gav();
                assert (sFVector3 != null);
                sFVector3.add(new SFVector3(0.0f, 0.5f, 0.0f));
                nir2 = this.rcs.isy().gdz().gax();
                assert (nir2 != null);
            } else {
                sFVector3 = this.rcs.bzy(this.SkillType);
                nir2 = chn.aus(this.rcs.isy().getGUID());
                assert (nir2 != null);
            }
            gri2.xoo = true;
            gri2.Position = sFVector3;
            gri2.Rotation = nir2;
            gri2.dbh = this.MessageDelegator.fcs().TotalTime;
        }
        this.MessageDelegator.abc(gri2);
    }

    private void irb() {
        grj grj2 = (grj)this.MessageDelegator.aap(4618, this.GUID, this.img().itt());
        grj2.SkillType = this.SkillType;
        grj2.hjo = this.hjo;
        grj2.ajrz = true;
        grj2.ajry = false;
        this.MessageDelegator.abc(grj2);
    }

    private void atg(int n) {
        assert (n > 0);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setTargetObjectGUID(this.rcs.isy().gdz().getGUID());
        gsk2.adm(this.rcs.isy().gdz().gav());
        this.MessageDelegator.abc(gsk2);
    }
}


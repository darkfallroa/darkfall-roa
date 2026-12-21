// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class djd
extends diz {
    private SFGUID xdq = null;
    private diu xdr = null;
    private djj xds = null;
    private djn xdt = null;

    public djd(css css2) {
        super(css2);
    }

    public SFGUID itt() {
        return this.xdq;
    }

    public void bbd(SFGUID sFGUID) {
        this.xdq = sFGUID;
    }

    public djj itu() {
        return this.xds;
    }

    public djn itv() {
        return this.xdt;
    }

    public boolean ass(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillManagerClient", "canSkillBeStarted() SkillType is invalid.");
            return false;
        }
        SFActiveSkill sFActiveSkill = this.bzi(n);
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFSkillManagerClient", "canSkillBeStarted() Skill '" + kps.dww(n) + "' was not found.");
            return false;
        }
        if (!sFActiveSkill.isEnabled()) {
            return false;
        }
        if (this.bzo(n)) {
            return false;
        }
        return sFActiveSkill.imy();
    }

    public boolean ast(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillManagerClient", "canSkillBeStopped() SkillType is invalid.");
            return false;
        }
        SFActiveSkill sFActiveSkill = this.bzi(n);
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFSkillManagerClient", "canSkillBeStopped() Skill '" + kps.dww(n) + "' was not found.");
            return false;
        }
        if (!sFActiveSkill.iml()) {
            return false;
        }
        return sFActiveSkill.imz();
    }

    public boolean asu(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillManagerClient", "canSkillBeUpdated() SkillType is invalid.");
            return false;
        }
        SFActiveSkill sFActiveSkill = this.bzi(n);
        if (sFActiveSkill == null) {
            nhv.aav(5, "SFSkillManagerClient", "canSkillBeUpdated() Skill '" + kps.dww(n) + "' was not found.");
            return false;
        }
        if (!sFActiveSkill.isEnabled()) {
            return false;
        }
        return sFActiveSkill.ina();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.xdr != null) {
            this.xdr.doTick(sFGameTime);
        }
        if (this.xds != null) {
            this.xds.doTick(sFGameTime);
        }
        if (this.xdt != null) {
            this.xdt.doTick(sFGameTime);
        }
    }

    public int fgo() {
        return this.xdq.getNodeID();
    }

    @Override
    public boolean ano() {
        return false;
    }

    @Override
    public final SFGUID aab(SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes) {
        if (sFSkillConstants$TargetObjectTypes == null) {
            nhv.aav(5, "SFSkillManagerClient", "getTargetObjectGUID() TargetObjectType is null.");
            return null;
        }
        switch (sFSkillConstants$TargetObjectTypes) {
            case TARGETOBJECT_FIRSTPERSON_HANDS: {
                nhv.aav(5, "SFSkillManagerClient", "getTargetObjectGUID() TargetObject '" + sFSkillConstants$TargetObjectTypes.name() + "' should not be called this way.");
                return null;
            }
        }
        return super.aab(sFSkillConstants$TargetObjectTypes);
    }

    @Override
    public final nir bzz(int n) {
        assert (this.xct != null);
        assert (this.xct.gdz() != null);
        nir nir2 = chn.aus(this.xct.getGUID());
        assert (nir2 != null);
        return nir2;
    }

    @Override
    public final void aaa(gqm gqm2) {
        if (gqm2.ConfigType <= 0) {
            nhv.aav(5, "SFSkillManagerClient", "handleSkillConfigMessage() ConfigType is invalid.");
            return;
        }
        switch (gqm2.ConfigType) {
            case 2: {
                int n = gqm2.SkillType;
                boolean bl = false;
                while (n > 0) {
                    SFSkillExtension sFSkillExtension = (SFSkillExtension)this.itr().get(n);
                    if (sFSkillExtension != null) {
                        if (!bl) {
                            this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("SkillExtensions for skill '" + SFSkillConstants.bwo(gqm2.SkillType) + "':"));
                        }
                        bl = true;
                        StringBuilder stringBuilder = new StringBuilder("Skill '");
                        stringBuilder.append(SFSkillConstants.bwo(n));
                        stringBuilder.append("': [");
                        int n2 = sFSkillExtension.xqw.length;
                        for (int i = 0; i < n2; ++i) {
                            if (i > 0) {
                                stringBuilder.append(", ");
                            }
                            stringBuilder.append(sFSkillExtension.xqw[i].name());
                        }
                        stringBuilder.append("]");
                        this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly(stringBuilder.toString()));
                    }
                    n = kps.dxi(n);
                }
                if (bl) break;
                this.aaw(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Skill '" + SFSkillConstants.bwo(gqm2.SkillType) + "' has no skillextensions."));
                break;
            }
            case 10: {
                if (gqm2.SkillType < 0) {
                    nhv.aav(5, "SFSkillManagerClient", "handleSkillConfigMessage(SET_SYNCHRONIZED_STATE_CHANGE_VALUE) SkillType is invalid.");
                    return;
                }
                if (gqm2.ajqp < 0.0f) {
                    nhv.aav(5, "SFSkillManagerClient", "handleSkillConfigMessage() SynchronizedStateChangeValue is invalid.");
                    return;
                }
                dhs dhs2 = (dhs)this.bzj(gqm2.SkillType);
                if (dhs2 == null) {
                    nhv.aav(5, "SFSkillManagerClient", "handleSkillConfigMessage() Player " + String.valueOf(this.xct.getGUID()) + " does not contains skill '" + kps.dww(gqm2.SkillType) + "'");
                    return;
                }
                dnt dnt2 = dhs2.iqx();
                if (dnt2 == null) {
                    nhv.aav(5, "SFSkillManagerClient", "handleSkillConfigMessage() Skill '" + dhs2.ioq() + "' has no synchronizedobjectgroup.");
                    return;
                }
                dnv dnv2 = dnt2.jbi();
                if (dnv2 == null) {
                    nhv.aav(5, "SFSkillManagerClient", "handleSkillConfigMessage() Skill '" + dhs2.ioq() + "' has no synchronizedstatechange.");
                    return;
                }
                dnv2.amz(gqm2.ajqp);
                break;
            }
            default: {
                super.aaa(gqm2);
            }
        }
    }

    public final void aaa(grf grf2) {
        if (grf2.SkillType <= 0) {
            nhv.aav(5, "SFSkillManagerClient", "handleSkillRestartMessage() SkillType is invalid.");
            return;
        }
        if (this.xds == null) {
            nhv.aav(5, "SFSkillManagerClient", "handleSkillRestartMessage() SkillRestartManager is null.");
            return;
        }
        if (grf2.xep > 0) {
            this.xds.aal(grf2.SkillType, grf2.xep, grf2.xeq);
            this.xds.aeb(grf2.corj);
        } else {
            this.xds.cah(grf2.SkillType);
        }
    }

    public final void aaa(grg grg2) {
        if (this.xdr == null) {
            nhv.aav(5, "SFSkillManagerClient", "handleSkillSheatheAndStartMessage() SkillAutoSheatheManager is null.");
            return;
        }
        if (grg2.xbw == null) {
            nhv.aav(5, "SFSkillManagerClient", "handleSkillSheatheAndStartMessage() Message.SkillStartMessage is null.");
            return;
        }
        this.xdr.aae(grg2.xbw);
    }

    public final diu xgm() {
        return this.xdr;
    }

    public final boolean caa(int n) {
        return this.bzp(n);
    }

    public void aez(dhf dhf2) {
        int n = dhf2.aod();
        if (n == SFSkillConstants.wgi) {
            this.xct.hbe();
        }
        if (n == SFSkillConstants.wfu) {
            this.xct.hbe();
        } else if (n == SFSkillConstants.wgq) {
            this.xct.hbe();
        } else if (n == SFSkillConstants.wgr) {
            this.xct.hbe();
        } else if (n == SFSkillConstants.wgs) {
            this.xct.hbe();
        } else if (n == SFSkillConstants.wfj) {
            this.xct.hbe();
        } else if (n == SFSkillConstants.wfz) {
            this.itx();
        }
    }

    @Override
    public final void ite() {
        super.ite();
        if (this.xct.hal()) {
            if (!this.xct.dpd()) {
                this.xdr = new diu(this);
            }
            this.xds = new djj(this);
            this.xdt = new djn(this, this.xct.getMessageDelegator().fcs());
            this.itw();
        }
    }

    public final void cab(int n) {
        assert (this.xct != null);
        assert (this.xct.isInitialized());
        this.aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
    }

    public final void cac(int n) {
        assert (this.xct != null);
        assert (this.xct.isInitialized());
        this.aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
    }

    public void aaa(dmd dmd2, float f) {
        assert (this.xct != null);
        assert (this.xct.isInitialized());
        assert (dmd2.iyr() == SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS);
        if (this.xct instanceof cuv) {
            this.xct.hah().aaa(dmd2, f);
        }
    }

    public void aaa(dmd dmd2) {
        assert (this.xct != null);
        assert (this.xct.isInitialized());
        assert (dmd2.iyr() == SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS);
        if (this.xct instanceof cuv) {
            this.xct.hah().aaa(dmd2);
        }
    }

    @Override
    protected final SFGUID itm() {
        return net.bpdb;
    }

    @Override
    protected void aaa(dik dik2) {
        assert (dik2 != null);
        if (dik2 instanceof dil) assert (((dil)dik2).xaw != SFSkillConstants$BlockingGroupTypes.BLOCK_ONLY_SELF);
        chk chk2 = this.xct.har();
        if (chk2 == null || !this.xct.isInitialized()) {
            return;
        }
        for (dhf dhf2 : this.itf().values()) {
            njq njq2;
            if (dhf2 instanceof dhe || !(njq2 = (njq)kps.dxj(dhf2.aod())).mjr() || !dik2.bzg(dhf2.aod())) continue;
            dik dik3 = this.aaa(dik2, dhf2.aod());
            if (dik3 == null) {
                chk2.aab(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, dhf2.getGUID(), dik2.xau, dik2.xav);
                continue;
            }
            if (dik3.isl() || !(dik2.xav > dik3.xav)) continue;
            chk2.aaa(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, dhf2.getGUID(), dik3.xav);
            chk2.aab(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, dhf2.getGUID(), dik2.xau, dik2.xav);
        }
    }

    @Override
    protected void aab(dik dik2) {
        assert (dik2 != null);
        chk chk2 = this.xct.har();
        if (chk2 == null) {
            return;
        }
        for (dhf dhf2 : this.itf().values()) {
            njq njq2;
            if (dhf2 instanceof dhe || !(njq2 = (njq)kps.dxj(dhf2.aod())).mjr() || !dik2.bzg(dhf2.aod())) continue;
            dik dik3 = this.aaa(dik2, dhf2.aod());
            if (dik3 == null) {
                chk2.aaa(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, dhf2.getGUID(), dik2.xav);
                continue;
            }
            if (dik3.xav == dik2.xav) continue;
            chk2.aaa(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, dhf2.getGUID(), dik2.xav);
            chk2.aab(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, dhf2.getGUID(), dik3.xau, dik3.xav);
        }
    }

    @Override
    protected final void aey(dhf dhf2) {
        this.aez(dhf2);
        this.aab(dhf2, true);
    }

    private void aab(dhf dhf2, boolean bl) {
        assert (dhf2 != null);
        assert (this.xct.isInitialized());
        if (this.xcs.isEmpty()) {
            return;
        }
        if (dhf2 instanceof dhe) {
            return;
        }
        njq njq2 = (njq)kps.dxj(dhf2.aod());
        if (!njq2.mjr()) {
            return;
        }
        chk chk2 = this.xct.har();
        assert (chk2 != null);
        dik dik2 = null;
        int n = this.xcs.size();
        for (int i = 0; i < n; ++i) {
            dik dik3 = (dik)this.xcs.get(i);
            if (!dik3.bzg(dhf2.aod()) || dik2 != null && !(dik2.xav < dik3.xav)) continue;
            dik2 = dik3;
        }
        if (dik2 == null) {
            return;
        }
        if (bl) {
            chk2.aaa(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, dhf2.getGUID(), dik2.xau, dik2.xav);
        } else {
            chk2.aab(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, dhf2.getGUID(), dik2.xau, dik2.xav);
        }
    }

    private void itw() {
        for (dhf dhf2 : this.itf().values()) {
            if (dhf2 instanceof dhe) continue;
            this.aab(dhf2, false);
        }
    }

    private void itx() {
        cho cho2 = (cho)this.xct.getMessageDelegator().kbw().kbs().aad(net.bpbf);
        cho2.fxh();
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class evf
extends loa {
    private static final double fDk = 3.01;
    private SFSkillConstants.ClientParamTypes fDl = null;
    private enh fDm = null;
    private static double fDn = 0.0;

    public final SFSkillConstants.ClientParamTypes aIE() {
        return this.fDl;
    }

    public final void a(SFSkillConstants.ClientParamTypes clientParamTypes) {
        this.fDl = clientParamTypes;
    }

    public final enh aIF() {
        return this.fDm;
    }

    public final void a(enh enh2) {
        this.fDm = enh2;
        if (this.fDm != null) {
            jwr[] jwrArray = this.fDm.ftl;
            int n = jwrArray.length;
            for (int i = 0; i < n; ++i) {
                if (!(jwrArray[i] instanceof nl) || !(((nl)jwrArray[i]).kI() instanceof kbu)) continue;
                ((kbu)((nl)jwrArray[i]).kI()).bn((kor)this);
            }
        }
    }

    @Override
    public final boolean aIG() {
        assert (this.cnO() != null);
        switch (ala.aFd[this.cnO().ordinal()]) {
            case 1: 
            case 2: {
                return true;
            }
        }
        return false;
    }

    public final car aIH() {
        if (this.dMO != null) {
            int n = this.dMO.length;
            for (int i = 0; i < n; ++i) {
                if (this.dMO[i].ckS() != SFConstraintConstants.ConstraintTypes.TARGETING_CONSTRAINT) continue;
                return (car)this.dMO[i];
            }
        }
        return null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11033: {
                brv brv2 = (brv)sFMessageBase;
                enm[] enmArray = brv2.Li;
                this.a(enmArray);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void a(aow aow2) {
        assert (this.Initialized);
        assert (this.cnO() != SFActiveSkill.SkillStates.IDLE);
        if (aow2 != null && aow2.aNl) {
            if (aow2.cC().getObjectSpaceGUID() != this.GUID.getObjectSpaceGUID() || aow2.cC().getObjectGUID() != this.GUID.getObjectGUID()) {
                dkh.c((int)5, (String)"SFClientSkill", (String)"stopSkill() Message is not from serverskill.");
                dkh.c((int)5, (String)"SFClientSkill", (String)("stopSkill() GUID=" + this.GUID + " Message.FromGUID=" + aow2.cC()));
                return;
            }
            if (aow2.aNn) {
                this.aNn = true;
            }
            this.col();
        } else if (this.cnO() == SFActiveSkill.SkillStates.PERFORMING && this.cor()) {
            if (this.aIN()) {
                super.a(aow2);
            } else {
                this.aIP();
                this.loP = true;
            }
        } else {
            super.a(aow2);
        }
    }

    @Override
    protected final boolean a(SFActiveSkill.SkillStates skillStates, SFActiveSkill.SkillStates skillStates2) {
        if (skillStates == SFActiveSkill.SkillStates.IDLE) {
            return false;
        }
        if (skillStates == SFActiveSkill.SkillStates.PERFORMING) {
            if (this.aIN()) {
                return false;
            }
            if (this.SkillType == arc.aQI) {
                return false;
            }
            if (this.cor()) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected final void hG(boolean bl) {
        super.hG(bl);
        jvp jvp2 = (jvp)this.loL;
        if (bl && jvp2.jSN) {
            this.aIP();
        }
    }

    @Override
    protected final void aII() {
        super.aII();
        if (this.fDm != null) {
            this.atT().cjF().uf(this.SkillType);
        }
    }

    @Override
    protected final void aIJ() {
        super.aIJ();
        if (this.fDm != null) {
            this.atT().cjF().uf(this.SkillType);
        }
        this.aIP();
    }

    @Override
    protected final boolean aIK() {
        if (this.fDm != null) {
            int n = this.fDm.ftl.length;
            for (int i = 0; i < n; ++i) {
                if (!(this.fDm.ftl[i] instanceof arq)) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        evf evf2 = (evf)kor2;
        evf2.a(this.fDl);
        if (this.fDm != null) {
            evf2.a(this.fDm.aEV());
        }
    }

    @Override
    protected final void aIL() {
        this.aIP();
    }

    @Override
    protected void a(cgs cgs2) {
        super.a(cgs2);
        cgs cgs3 = null;
        if (cgs2 == null) {
            cgs3 = (cgs)this.MessageDelegator.a(4617, this.GUID, this.atT().cjD());
            cgs3.SkillType = this.SkillType;
            cgs3.hQ = this.hQ;
        } else {
            cgs3 = (cgs)cgs2.clone();
            cgs3.l(this.GUID);
            cgs3.hD(this.atT().cjD());
            cgs3.hQ = this.hQ;
        }
        switch (ala.aFe[this.fDl.ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                assert (this.SkillType == arc.aUa);
                ltk ltk2 = (ltk)this.HM.bWI().eQ();
                if (!ltk2.QK() && !ltk2.QL()) {
                    dkh.c((int)5, (String)"SFClientSkill", (String)"handleSkillStarted() SkillOwner is not controlling a gun or a guntank.");
                    return;
                }
                assert (ltk2.QG() != null);
                cgs3.ConfigType |= 0x20;
                cgs3.hT = this.MessageDelegator.yx().TotalTime;
                if (ltk2.QG() instanceof lem) {
                    lem lem2 = (lem)ltk2.QG();
                    cgs3.Position = lem2.ji();
                    cgs3.Rotation = lem2.jj();
                    break;
                }
                if (ltk2.QG() instanceof fth) {
                    fth fth2 = (fth)ltk2.QG();
                    if (fth2.aWs() == null) break;
                    cgs3.Position = fth2.aWs().ji();
                    cgs3.Rotation = fth2.aWs().jj();
                    break;
                }
                assert (false);
                break;
            }
            case 3: {
                assert (!this.j(SFSkillConstants.SkillPartTypes.SKILLPART_CHARGING));
                assert (!this.j(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK));
                car car2 = this.aIH();
                if (car2 == null) {
                    dkh.c((int)5, (String)"SFClientSkill", (String)("handleSkillStarted() Could not find a targetingconstraint in skill '" + this.getName() + "'"));
                    return;
                }
                atl atl2 = car2.aaR();
                cgs3.ConfigType |= 0xC;
                cgs3.TargetObjectGUID = atl2.DI();
                cgs3.IU = atl2.cp();
                cgs3.TargetResourceType = atl2.br();
                cgs3.TargetPosition = atl2.getPosition();
                break;
            }
            case 4: {
                if (this.j(SFSkillConstants.SkillPartTypes.SKILLPART_CHARGING) || this.j(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK)) break;
                SFVector3 sFVector3 = this.HM.Gz(this.SkillType);
                assert (sFVector3 != null);
                jei jei2 = len.mB((SFGUID)this.HM.bWI().getGUID());
                if (jei2 == null) {
                    dkh.c((int)5, (String)"SFClientSkill", (String)("handleSkillStarted() CameraRotation is not set. Skill='" + this.getName() + "'"));
                    dkh.c((int)5, (String)"SFClientSkill", (String)("handleSkillStarted() GUID=" + this.HM.bWI().getGUID()));
                    dkh.c((int)5, (String)"SFClientSkill", (String)("handleSkillStarted() Resource='" + this.HM.bWI().getResourceName() + "'"));
                    assert (false);
                    jei2 = new jei();
                }
                cgs3.ConfigType |= 0x20;
                cgs3.Position = sFVector3;
                cgs3.Rotation = jei2;
                cgs3.hT = this.MessageDelegator.yx().TotalTime;
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFClientSkill", (String)("handleSkillStarted() Invalid clientparamtype provided: " + this.fDl));
                return;
            }
        }
        this.MessageDelegator.d((SFMessageBase)cgs3);
    }

    @Override
    protected void aIM() {
        bga bga2;
        if (this.aIN()) {
            this.aIP();
        }
        if (Xl.isDescendant(this.SkillType, arc.aRQ) && (bga2 = this.HM.bWI().iH()).LI().bXY()) {
            bga2.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_STRAIGHTENED);
        }
    }

    @Override
    protected final void a(kfh kfh2) {
        kfh kfh3 = (kfh)kfh2.clone();
        kfh3.l(this.GUID);
        kfh3.hD(this.atT().cjD());
        kfh3.hQ = this.hQ;
        this.MessageDelegator.d((SFMessageBase)kfh3);
    }

    @Override
    protected void b(SFActiveSkill.SkillStates skillStates, SFActiveSkill.SkillStates skillStates2) {
        DfMobMeleeBrake.transition(this, skillStates, skillStates2);
        if (skillStates == SFActiveSkill.SkillStates.IDLE) {
            return;
        }
        if (skillStates2 == SFActiveSkill.SkillStates.PRE_ATTACK || skillStates2 == SFActiveSkill.SkillStates.PERFORMING) {
            this.a(skillStates2);
        } else if (skillStates2 == SFActiveSkill.SkillStates.POST_ATTACK && this.cop() && this.aIN()) {
            this.a(skillStates2);
        }
    }

    protected final boolean aIN() {
        if (this instanceof avp) {
            return true;
        }
        return this instanceof elx;
    }

    @Override
    protected void ce() {
        super.ce();
        if (this.fDm != null && this.atT().cjF().aSU()) {
            this.atT().cjF().uf(this.SkillType);
        }
    }

    private boolean aIO() {
        if (this.MessageDelegator.yx().TotalTime > fDn + 3.01) {
            fDn = this.MessageDelegator.yx().TotalTime;
            return true;
        }
        return false;
    }

    private void b(enm enm2) {
        switch (enm2.tj) {
            case 1: {
                float f = this.NM();
                float f2 = ((fmq)enm2).ake;
                this.cq(f2);
                if (!this.Initialized || this.HM == null) break;
                this.HM.a(SFPhysicalObject.Aspects.ASPECT_SKILLS);
                ((lai)this.HM).br((kor)this);
                fsj fsj2 = new fsj(this.cdz());
                if (hhi.he((float)f2)) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_POWERGROUP_MAX, new hbe[]{fsj2});
                    break;
                }
                if (hhi.t((float)f, (float)f2)) {
                    this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_POWERGROUP_UP, new hbe[]{fsj2});
                    break;
                }
                if (!hhi.u((float)f, (float)f2)) break;
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_POINT_UP, new hbe[]{fsj2});
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFClientSkill", (String)("handlePropertyUpdate() Invalid PropertyID provided: " + enm2.tj));
                return;
            }
        }
    }

    private void a(enm[] enmArray) {
        int n = enmArray.length;
        for (int i = 0; i < n; ++i) {
            if (enmArray[i] != null) {
                this.b(enmArray[i]);
                continue;
            }
            dkh.c((int)5, (String)"SFClientSkill", (String)("handleSubscriptionEvent() GUID=" + this.GUID + " PropertyUpdate " + i + " is null."));
            assert (false);
        }
    }

    private void a(SFActiveSkill.SkillStates skillStates) {
        switch (ala.aFd[skillStates.ordinal()]) {
            case 1: 
            case 2: 
            case 3: {
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFClientSkill", (String)("sendSkillStateChangeMessage() Message sent while in unhandled state: " + skillStates));
                assert (false);
                break;
            }
        }
        es es2 = (es)this.MessageDelegator.a(4620, this.GUID, this.atT().cjD());
        es2.SkillType = this.SkillType;
        es2.hQ = this.hQ;
        es2.hR = skillStates.ordinal();
        if (this.fDl == SFSkillConstants.ClientParamTypes.VIEW_DATA && skillStates == SFActiveSkill.SkillStates.PERFORMING) {
            SFVector3 sFVector3 = null;
            jei jei2 = null;
            if (this.HM.bWI().iH().LI().bXY()) {
                dhv dhv2 = (dhv)this.HM.bWI().eQ();
                assert (dhv2.QG() != null);
                sFVector3 = dhv2.QG().bu().getPosition();
                assert (sFVector3 != null);
                sFVector3.add(new SFVector3(0.0f, 0.5f, 0.0f));
                jei2 = this.HM.bWI().bu().getRotation();
                assert (jei2 != null);
            } else {
                sFVector3 = DfAiMeleeAim.releaseOrigin(this.HM.Gz(this.SkillType), this.HM.bWI().getGUID(), this.SkillType);
                jei2 = DfAiMeleeAim.releaseRotation(this.HM.bWI().getGUID(), sFVector3, this.SkillType);
                assert (jei2 != null);
            }
            es2.hS = true;
            es2.Position = sFVector3;
            es2.Rotation = jei2;
            es2.hT = this.MessageDelegator.yx().TotalTime;
        }
        this.MessageDelegator.d((SFMessageBase)es2);
    }

    private void aIP() {
        aow aow2 = (aow)this.MessageDelegator.a(4618, this.GUID, this.atT().cjD());
        aow2.SkillType = this.SkillType;
        aow2.hQ = this.hQ;
        aow2.aNm = true;
        aow2.aNl = false;
        this.MessageDelegator.d((SFMessageBase)aow2);
    }

    private void cT(int n) {
        assert (n > 0);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZb);
        gmp2.setSpecialEffectType(n);
        gmp2.setTargetObjectGUID(this.HM.bWI().bu().getGUID());
        gmp2.setTargetPosition(this.HM.bWI().bu().getPosition());
        this.MessageDelegator.d((SFMessageBase)gmp2);
    }
}


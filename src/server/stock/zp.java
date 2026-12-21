// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class zp
extends bib {
    private SFVector3 SourcePosition = null;
    private su aaB = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 14081: {
                this.a((luz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(oe oe2) {
        assert (this.SourcePosition != null);
        assert (this.aaB != null);
        oe2.SourcePosition = this.SourcePosition;
        oe2.IW = this.HM.bWI().getGUID();
        oe2.IX = this.HM.bWI().getObjectType();
        oe2.IY = this.SkillType;
        if (ResourceTree.isDescendant(this.aaB.ResourceType, lft.kZk)) {
            oe2.IZ = djw.c((kor)this, 1026);
            oe2.Magnitude = djw.c((kor)this, 1025);
        } else {
            oe2.IZ = djw.c((kor)this, 1029);
            oe2.Magnitude = djw.c((kor)this, 1036);
        }
        oe2.Duration = this.aaB.Ox;
        if (this.HM.bWI().oI(oe2.hQ) != null && this.HM.bWI().oI(oe2.hQ).d(SFSkillExtension$ExtensionType.EXTRA_DAMAGE)) {
            oe2.Magnitude *= 1.1f;
        }
    }

    @Override
    protected void qM() {
        if (this.loN.hS) {
            assert (this.loN.brV != null);
            assert (this.loN.brW != null);
            jei jei2 = this.d(this.loN.brW);
            this.d(this.loN.brV, jei2);
        } else {
            jei jei3 = this.d(this.HM.bWI().bu().getRotation());
            this.d(this.HM.Gz(this.SkillType), jei3);
        }
    }

    @Override
    protected boolean cL(int n2) {
        if (this.aaB == null) {
            dkh.c(5, "SFContainerThrowingSkill", "isStartSubSkill() ThrowableWeaponInfo is null.");
            return false;
        }
        return this.aaB.bT(n2);
    }

    @Override
    protected void ce() {
        super.ce();
        this.SourcePosition = null;
    }

    private void d(SFVector3 sFVector3, jei jei2) {
        assert (this.ctD != null);
        assert (this.ctD instanceof akz);
        akz akz2 = (akz)this.ctD;
        aod aod2 = this.Nj();
        if (aod2 == null) {
            dkh.c(5, "SFContainerThrowingSkill", "createMissileObject() Missileinfo is null.");
            return;
        }
        if (knm.kCh) {
            SFVector3 sFVector32 = this.HM.bWI().bu().getPosition();
            luz luz2 = (luz)this.MessageDelegator.a(14081, this.GUID, this.GUID);
            luz2.aKM = 2;
            luz2.Jb = aod2.getType();
            luz2.SourcePosition = sFVector32;
            luz2.aau = this.HM.bWI().getGUID();
            luz2.bp = this.HM.bWI().bu().getGUID();
            luz2.ResourceType = this.HM.bWI().br();
            luz2.TargetPosition = sFVector32;
            luz2.hQ = this.hQ;
            luz2.SkillLevel = this.cdw();
            luz2.a(SFSkillConstants$HitLocationTypes.NO_HIT);
            this.MessageDelegator.d(luz2);
            return;
        }
        ddg ddg2 = new ddg();
        ddg2.setGUID(this.MessageDelegator.bk(bvd.cVv));
        ddg2.fj(this.GUID);
        ddg2.mg(this.aiP());
        ddg2.lR(this.hQ);
        ddg2.cq(this.cdw());
        ddg2.cB(aod2.getType());
        ddg2.setPosition(sFVector3);
        ddg2.setRotation(jei2);
        ddg2.t(this.MessageDelegator.yx().TotalTime);
        ddg2.setStartDirection(akz2.StartDirection);
        ddg2.a(this.bQ());
        if (this.HM.bWI().atA().d(SFSkillExtension$ExtensionType.FASTER_MISSILE)) {
            ddg2.t(1.4f);
        }
        if (this.HM.bWI().atA().d(SFSkillExtension$ExtensionType.LONGER_MAX_TRAVEL)) {
            ddg2.p(2.0f);
        }
        this.MessageDelegator.a(ddg2);
    }

    private jei d(jei jei2) {
        SFVector3 sFVector3 = this.loN.brW.bPb();
        sFVector3.x -= 0.09817477f;
        double d2 = 0.01f;
        double d3 = 1.5707963267948966;
        if ((double)sFVector3.x > 1.560796327018414) {
            sFVector3.x = 1.5607964f;
        }
        if ((double)sFVector3.x < -1.560796327018414) {
            sFVector3.x = -1.5607964f;
        }
        return new jei(sFVector3);
    }

    private void a(luz luz2) {
        if (luz2.hQ <= 0) {
            dkh.c(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() SessionID is invalid.");
            return;
        }
        switch (luz2.aKM) {
            case 1: {
                this.hN(luz2.hQ);
                break;
            }
            case 2: {
                if (luz2.Jb <= 0) {
                    dkh.c(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() MissileInfoType is invalid.");
                    return;
                }
                if (luz2.SkillLevel < 1.0f) {
                    dkh.c(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() SkillLevel is invalid.");
                    return;
                }
                aod aod2 = (aod)hsj.bvU().get(luz2.Jb);
                if (aod2 == null) {
                    dkh.c(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() No missileinfo found for missileinfotype " + luz2.Jb);
                    return;
                }
                this.SourcePosition = luz2.SourcePosition;
                int n2 = aod2.br();
                if (!ResourceTree.isDescendant(n2, lft.kZv)) {
                    dkh.c(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() Resource '" + aod2.getResourceName() + "' is not a throwable weapon.");
                    return;
                }
                this.aaB = lft.JI(aod2.br());
                if (this.aaB == null) {
                    dkh.c(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() No throwableweaponinfo found for resource '" + aod2.getResourceName() + "'");
                    return;
                }
                lrp lrp2 = new lrp();
                lrp2.aau = luz2.aau;
                lrp2.bp = luz2.bp;
                lrp2.ResourceType = luz2.ResourceType;
                lrp2.brV = luz2.TargetPosition;
                lrp2.IV = luz2.bjk();
                lrp2.hQ = luz2.hQ;
                lrp2.Jb = luz2.Jb;
                lrp2.SkillLevel = luz2.SkillLevel;
                this.a(new lrp[]{lrp2});
                this.aaB = null;
                break;
            }
            case 3: {
                this.hN(luz2.hQ);
                break;
            }
            default: {
                dkh.c(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() Invalid NotificationType provided: " + luz2.aKM);
                return;
            }
        }
    }
}


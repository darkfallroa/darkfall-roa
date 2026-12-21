// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dka
extends djy {
    private float wzk = 0.0f;
    private SFVector3 SourcePosition = null;
    private doh xhi = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 14081: {
                this.aaa((gbc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aac(dnq dnq2) {
        assert (this.SourcePosition != null);
        assert (this.xhi != null);
        dnq2.SourcePosition = this.SourcePosition;
        dnq2.hjk = this.rcs.isy().getGUID();
        dnq2.xsv = this.rcs.isy().getObjectType();
        dnq2.hjm = this.SkillType;
        if (ResourceTree.adz(this.xhi.ResourceType, SFResourceConstants.ugj)) {
            dnq2.xsw = dhk.aad((dhf)this, 1026);
            dnq2.Magnitude = dhk.aad((dhf)this, 1025);
        } else {
            dnq2.xsw = dhk.aad((dhf)this, 1029);
            dnq2.Magnitude = dhk.aad((dhf)this, 1036);
        }
        dnq2.Duration = this.xhi.xub;
        if (this.rcs.isy().bit(dnq2.hjo) != null && this.rcs.isy().bit(dnq2.hjo).aad(SFSkillExtension$ExtensionType.EXTRA_DAMAGE)) {
            dnq2.Magnitude *= SFSkillExtension.aai(this.SkillType, SFSkillExtension$ExtensionType.EXTRA_DAMAGE);
        }
    }

    @Override
    protected void ivg() {
        if (this.vul.xoo) {
            assert (this.vul.nev != null);
            assert (this.vul.nex != null);
            nir nir2 = this.abf(this.vul.nex);
            this.aav(this.vul.nev, nir2);
        } else {
            nir nir3 = this.abf(this.rcs.isy().gdz().gax());
            this.aav(this.rcs.bzy(this.SkillType), nir3);
        }
    }

    @Override
    protected boolean cao(int n) {
        if (this.xhi == null) {
            nhv.aav(5, "SFContainerThrowingSkill", "isStartSubSkill() ThrowableWeaponInfo is null.");
            return false;
        }
        return this.xhi.cbs(n);
    }

    @Override
    public void imm() {
        super.imm();
        this.SourcePosition = null;
    }

    private void aav(SFVector3 sFVector3, nir nir2) {
        assert (this.xgr != null);
        assert (this.xgr instanceof dob);
        dob dob2 = (dob)this.xgr;
        cku cku2 = this.ivr();
        if (cku2 == null) {
            nhv.aav(5, "SFContainerThrowingSkill", "createMissileObject() Missileinfo is null.");
            return;
        }
        if (ddt.txx) {
            SFVector3 sFVector32 = this.rcs.isy().gdz().gav();
            gbc gbc2 = (gbc)this.MessageDelegator.aap(14081, this.GUID, this.GUID);
            gbc2.agbd = 2;
            gbc2.gsl = cku2.getType();
            gbc2.SourcePosition = sFVector32;
            gbc2.nla = this.rcs.isy().getGUID();
            gbc2.dho = this.rcs.isy().gdz().getGUID();
            gbc2.ResourceType = this.rcs.isy().getResourceType();
            gbc2.TargetPosition = sFVector32;
            gbc2.hjo = this.hjo;
            gbc2.SkillLevel = this.ioo();
            gbc2.aaa(SFSkillConstants$HitLocationTypes.NO_HIT);
            this.MessageDelegator.abc(gbc2);
            return;
        }
        cky cky2 = new cky();
        cky2.setGUID(this.MessageDelegator.azx(net.boxo));
        cky2.avl(this.GUID);
        cky2.amm(this.iun());
        cky2.apa(this.hjo);
        cky2.abx(this.ioo());
        cky2.bev(cku2.getType());
        cky2.aec(sFVector3);
        cky2.aaq(nir2);
        cky2.aei(this.MessageDelegator.fcs().TotalTime);
        cky2.aed(dob2.StartDirection);
        cky2.aaj(this.ivn());
        if (this.rcs.isy().haf().aad(SFSkillExtension$ExtensionType.FASTER_MISSILE)) {
            cky2.ais(1.4f);
        }
        if (this.rcs.isy().haf().aad(SFSkillExtension$ExtensionType.LONGER_MAX_TRAVEL)) {
            cky2.aiq(2.0f);
        }
        cky2.bwr(qsz.anw(this.rcs.isy().getResourceType(), this.SkillType));
        cky2.bws(qsz.aam(this.rcs.isy().getResourceType(), this.SkillType, true));
        this.MessageDelegator.aaa(cky2);
    }

    private nir abf(nir nir2) {
        SFVector3 sFVector3 = this.vul.nex.shq();
        sFVector3.x -= 0.09817477f;
        double d = 0.01f;
        double d2 = 1.5707963267948966;
        if ((double)sFVector3.x > 1.560796327018414) {
            sFVector3.x = 1.5607964f;
        }
        if ((double)sFVector3.x < -1.560796327018414) {
            sFVector3.x = -1.5607964f;
        }
        return new nir(sFVector3);
    }

    public float irc() {
        return this.wzk;
    }

    public void ali(float f) {
        this.wzk = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 2: {
                return this.wzk;
            }
        }
        return super.bwk(n);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dka dka2 = (dka)dhf2;
        dka2.ali(this.wzk);
    }

    private void aaa(gbc gbc2) {
        if (gbc2.hjo <= 0) {
            nhv.aav(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() SessionID is invalid.");
            return;
        }
        switch (gbc2.agbd) {
            case 1: {
                this.can(gbc2.hjo);
                break;
            }
            case 2: {
                if (gbc2.gsl <= 0) {
                    nhv.aav(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() MissileInfoType is invalid.");
                    return;
                }
                if (gbc2.SkillLevel < 1.0f) {
                    nhv.aav(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() SkillLevel is invalid.");
                    return;
                }
                cku cku2 = (cku)SFGamelogicInfo.sci().get(gbc2.gsl);
                if (cku2 == null) {
                    nhv.aav(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() No missileinfo found for missileinfotype " + gbc2.gsl);
                    return;
                }
                this.SourcePosition = gbc2.SourcePosition;
                int n = cku2.getResourceType();
                if (!ResourceTree.adz(n, SFResourceConstants.ugw)) {
                    nhv.aav(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() Resource '" + cku2.ghs() + "' is not a throwable weapon.");
                    return;
                }
                this.xhi = SFResourceConstants.bss(cku2.getResourceType());
                if (this.xhi == null) {
                    nhv.aav(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() No throwableweaponinfo found for resource '" + cku2.ghs() + "'");
                    return;
                }
                dog dog2 = new dog();
                dog2.nla = gbc2.nla;
                dog2.dho = gbc2.dho;
                dog2.ResourceType = gbc2.ResourceType;
                dog2.nev = gbc2.TargetPosition;
                dog2.njz = gbc2.lbs();
                dog2.hjo = gbc2.hjo;
                dog2.gsl = gbc2.gsl;
                dog2.SkillLevel = gbc2.SkillLevel;
                this.aaa(new dog[]{dog2});
                this.xhi = null;
                break;
            }
            case 3: {
                this.can(gbc2.hjo);
                break;
            }
            default: {
                nhv.aav(5, "SFContainerThrowingSkill", "handleMissileNotificationMessage() Invalid NotificationType provided: " + gbc2.agbd);
                return;
            }
        }
    }
}


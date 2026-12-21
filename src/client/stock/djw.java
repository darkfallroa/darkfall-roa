// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class djw
extends djv {
    private float xgj = 0.0f;
    private SFVector3 SourcePosition = null;

    public float ivf() {
        return this.xgj;
    }

    public void aml(float f) {
        this.xgj = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 18: {
                return this.xgj;
            }
        }
        return super.bwk(n);
    }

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
        float f;
        assert (this.SourcePosition != null);
        dnq2.SourcePosition = this.SourcePosition;
        dnq2.hjk = this.rcs.isy().getGUID();
        dnq2.xsv = this.rcs.isy().getObjectType();
        dnq2.hjm = this.SkillType;
        dnq2.xsw = dhk.aad((dhf)this, 1029);
        dnq2.Magnitude = dhk.aad((dhf)this, 1028);
        dnq2.Duration = 0.0f;
        if (this.ive()) {
            f = dhk.aad((dhf)this, 513);
            dnq2.Magnitude += f;
        }
        if ((f = this.ivm()) > 0.0f) {
            dnq2.Magnitude *= f;
        }
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        djw djw2 = (djw)dhf2;
        djw2.aml(this.xgj);
    }

    @Override
    protected void ivg() {
        boolean bl;
        if (kps.adz(this.SkillType, SFSkillConstants.wad) && (bl = this.imh().aac(this))) {
            return;
        }
        if (this.vul.xoo) {
            assert (this.vul.nev != null);
            assert (this.vul.nex != null);
            this.aav(this.vul.nev, this.vul.nex);
        } else {
            this.aav(this.rcs.bzy(this.SkillType), this.rcs.isy().gdz().gax());
        }
    }

    @Override
    public void imm() {
        super.imm();
        this.SourcePosition = null;
    }

    private void abh(int n, SFGUID sFGUID) {
        if (!(this.rcs.isy() instanceof cux)) {
            return;
        }
        if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs)) {
            return;
        }
        aiq aiq2 = ((cux)this.rcs.isy()).bes();
        if (aiq2 != null && aiq2.vin() != null) {
            aiq2.vin().abj(n, sFGUID);
        }
    }

    private void aag(SFVector3 sFVector3, int n) {
        if (!SFSkillConstants.emv(this.SkillType)) {
            return;
        }
        if (!(this.rcs.isy() instanceof cux)) {
            return;
        }
        aiq aiq2 = ((cux)this.rcs.isy()).bes();
        if (aiq2 != null && aiq2.vin() != null) {
            aiq2.vin().aaf(sFVector3, n);
        }
    }

    private void aav(SFVector3 sFVector3, nir nir2) {
        assert (this.xgr != null);
        assert (this.xgr instanceof dob);
        dob dob2 = (dob)this.xgr;
        cku cku2 = this.ivr();
        if (cku2 == null) {
            nhv.aav(5, "SFContainerMissileSkill", "createMissileObject() Missileinfo is null.");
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
        cky2.bwr(qsz.anw(this.rcs.isy().getResourceType(), this.SkillType));
        cky2.bws(qsz.aam(this.rcs.isy().getResourceType(), this.SkillType, true));
        this.MessageDelegator.aaa(cky2);
    }

    private void aaa(gbc gbc2) {
        if (gbc2.hjo <= 0) {
            nhv.aav(5, "SFContainerMissileSkill", "handleMissileNotificationMessage() SessionID is invalid.");
            return;
        }
        switch (gbc2.agbd) {
            case 1: {
                this.aag(null, gbc2.hjo);
                this.can(gbc2.hjo);
                break;
            }
            case 2: {
                if (gbc2.gsl <= 0) {
                    nhv.aav(5, "SFContainerMissileSkill", "handleMissileNotificationMessage() MissileInfoType is invalid.");
                    return;
                }
                if (gbc2.SkillLevel < 1.0f) {
                    nhv.aav(5, "SFContainerMissileSkill", "handleMissileNotificationMessage() SkillLevel is invalid.");
                    return;
                }
                if (!SFResourceConstants.emt(gbc2.ResourceType) && !SFResourceConstants.euj(gbc2.ResourceType)) {
                    this.aag(gbc2.TargetPosition, gbc2.hjo);
                    this.abh(gbc2.ResourceType, gbc2.nla);
                }
                this.SourcePosition = gbc2.SourcePosition;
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
                break;
            }
            case 3: {
                this.aag(gbc2.TargetPosition, gbc2.hjo);
                this.can(gbc2.hjo);
                break;
            }
            default: {
                nhv.aav(5, "SFContainerMissileSkill", "handleMissileNotificationMessage() Invalid NotificationType provided: " + gbc2.agbd);
                return;
            }
        }
    }
}


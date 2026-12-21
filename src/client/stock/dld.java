// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.missile.SFNaturalMissileInfo;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants$RadiusTypes;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dld
extends djq {
    private float xkq = 0.0f;
    private int hfj = 0;
    private int xkr = 0;
    private int xks = 0;
    private SFSkillPowerConstants$RadiusTypes xkg = null;
    private boolean nkn = false;

    public float ixi() {
        return this.xkq;
    }

    public void amv(float f) {
        this.xkq = f;
    }

    @Override
    public int cha() {
        return this.hfj;
    }

    public void aoe(int n) {
        this.hfj = n;
    }

    public int ixj() {
        return this.xkr;
    }

    public void caz(int n) {
        this.xkr = n;
    }

    public int ixk() {
        return this.xks;
    }

    public void cba(int n) {
        this.xks = n;
    }

    public SFSkillPowerConstants$RadiusTypes ixb() {
        return this.xkg;
    }

    public void aaa(SFSkillPowerConstants$RadiusTypes sFSkillPowerConstants$RadiusTypes) {
        this.xkg = sFSkillPowerConstants$RadiusTypes;
    }

    public boolean ixd() {
        return this.nkn;
    }

    public void ajq(boolean bl) {
        this.nkn = bl;
    }

    @Override
    public final float akp(float f) {
        assert (this.xkg != null);
        assert (f > 0.0f);
        return SFSkillPowerConstants.aaa(this.xkg, f);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dld dld2 = (dld)dhf2;
        dld2.amv(this.xkq);
        dld2.aoe(this.hfj);
        dld2.caz(this.xkr);
        dld2.cba(this.xks);
        dld2.aaa(this.xkg);
        dld2.ajq(this.nkn);
    }

    @Override
    public void imp() {
        assert (this.vum != null);
        assert (this.vum.gsl > 0);
        cku cku2 = (cku)SFGamelogicInfo.sci().get(this.vum.gsl);
        if (cku2 == null) {
            nhv.aav(5, "SFMissileModificationSkill", "doAction() No missileinfo mapped to missileinfotype " + this.vum.gsl);
            return;
        }
        if (cku2.gho() == null) {
            nhv.aav(5, "SFMissileModificationSkill", "doAction() NaturalMissileInfo is null in missile: " + String.valueOf(cku2));
            return;
        }
        boolean bl = SFResourceConstants.btc(cku2.getResourceType());
        dnw dnw2 = null;
        dnw2 = bl ? this.byu(dho.wyi) : this.byu(this.hfj);
        if (dnw2 == null) {
            nhv.aav(5, "SFMissileModificationSkill", "doAction() TargetGroup is null.");
            return;
        }
        if (!dnw2.cbr(this.vum.TargetResourceType)) {
            return;
        }
        if (cku2.gho().gig()) {
            this.aaa(this.vum, cku2.gho(), dnw2);
        } else {
            this.aaa(this.vum, cku2.gho());
        }
    }

    private float afb(int n, int n2) {
        assert (n > 0);
        assert (n2 > 0);
        return this.aae(n, n2, false);
    }

    private float amw(float f) {
        return f * this.xkq;
    }

    private float ixl() {
        assert (this.xkr > 0);
        assert (this.vum != null);
        if (this.xkr == 1) {
            return 0.0f;
        }
        dhf dhf2 = this.rcs.bzj(this.vum.hjm);
        if (dhf2 == null) {
            nhv.aav(5, "SFMissileModificationSkill", "computeForce() ContainerSkill '" + kps.dww(this.vum.hjm) + "' was not found.");
            assert (false);
            return 0.0f;
        }
        return dhk.aad(dhf2, this.xks);
    }

    private dnw byu(int n) {
        assert (n > 0);
        dnw dnw2 = dho.byu(n);
        if (dnw2 == null) {
            nhv.aav(5, "SFMissileModificationSkill", "getTargetGroup() Could not find targetgroup " + n);
            return null;
        }
        return dnw2;
    }

    private void aaa(dnq dnq2, SFNaturalMissileInfo sFNaturalMissileInfo, dnw dnw2) {
        Object object;
        assert (dnq2 != null);
        assert (dnq2.TargetObjectGUID != null);
        assert (sFNaturalMissileInfo != null);
        assert (dnw2 != null);
        fnj fnj2 = (fnj)this.MessageDelegator.aap(9224, this.GUID, this.MessageDelegator.getGUID());
        if (this.rcs.isy() instanceof cux) {
            cux cux2 = (cux)this.rcs.isy();
            object = cux2.hgn().bjj(dnq2.hjm);
            fnj2.ahul = (int[])((nhz)object).bszv;
            fnj2.ahum = (float[])((nhz)object).bszw;
        }
        fnj2.hig = SFFunctionConstants.nid;
        fnj2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnj2.TargetObjectGUID = dnq2.TargetObjectGUID;
        fnj2.hjk = fnj2.SourceObjectGUID;
        fnj2.hjl = this.rcs.isy().getResourceType();
        fnj2.hjm = dnq2.hjm;
        fnj2.drr = aiq.aaa(this.rcs.isy());
        fnj2.xsw = dnq2.xsw;
        fnj2.Magnitude = this.amw(dnq2.Magnitude);
        fnj2.Duration = dnq2.Duration;
        fnj2.ahui = this.ixl();
        fnj2.aaa(dnq2.njz);
        fnj2.hjo = dnq2.hjo;
        fnj2.EffectType = sFNaturalMissileInfo.EffectType;
        fnj2.xku = 1;
        fnj2.SourcePosition = dnq2.SourcePosition;
        fnj2.Radius = this.akp(dnq2.Power);
        fnj2.Position = dnq2.TargetPosition;
        fnj2.nkm = dnw2.ResourceTypes;
        fnj2.xki = SFFunctionConstants.nia;
        fnj2.nkn = this.nkn;
        fnj2.ahun = this.rcs.bzu(dnq2.hjo);
        fnj2.ahuo = this.rcs.isy().haw();
        fnj2.xsx = dnq2.xsx;
        fnj2.xsy = dnq2.xsy;
        fnj2.lgd = dnq2.lgd;
        fnj2.CauseObjectAlignmentSuspicious = dnq2.CauseObjectAlignmentSuspicious;
        fnj2.CauseObjectRaceAlliance = dnq2.CauseObjectRaceAlliance;
        fnj2.CauseObjectLawful = dnq2.CauseObjectLawful;
        fnj2.CauseObjectDuelData = dnq2.CauseObjectDuelData;
        fnj2.egp = dnq2.egp;
        fnj2.pey = dnq2.pey;
        fnj2.xsz = dnq2.xsz;
        fnj2.ahtx = bbi.aqr(dnq2.xsv);
        fnj2.gsl = dnq2.gsl;
        if (!fnj2.TargetObjectGUID.equals(net.bpgj)) {
            fnj2.njt = dnq2.njt;
            fnj2.TargetResourceType = dnq2.TargetResourceType;
        }
        if (sFNaturalMissileInfo.cjc()) {
            fnj2.hji = 1;
            fnj2.EffectDuration = this.afb(this.vum.hjm, 258);
        } else {
            fnj2.hji = 5;
            fnj2.EffectDuration = this.afb(this.vum.hjm, 260);
        }
        this.MessageDelegator.abf(fnj2);
        float f = fnj2.ahui;
        if (nhd.abw(f, 1.0E-6f)) {
            return;
        }
        if (!SFResourceConstants.bqz(dnq2.TargetResourceType)) {
            return;
        }
        object = new SFVector3(dnq2.TargetPosition);
        ((SFVector3)object).subtract(dnq2.SourcePosition);
        ((SFVector3)object).normalize();
        if (((SFVector3)object).isZero()) {
            object = new SFVector3(Math.random(), Math.random(), Math.random());
            ((SFVector3)object).normalize();
        }
        if (f < 0.0f) {
            ((SFVector3)object).negate();
            f = -f;
        }
        gqs gqs2 = (gqs)this.MessageDelegator.aap(4622, this.GUID, net.bpck);
        gqs2.dho = dnq2.njt;
        gqs2.Direction = object;
        gqs2.xtt = f;
        this.MessageDelegator.abd(gqs2);
    }

    private void aaa(dnq dnq2, SFNaturalMissileInfo sFNaturalMissileInfo) {
        cgf cgf2;
        assert (dnq2 != null);
        assert (dnq2.TargetObjectGUID != null);
        assert (sFNaturalMissileInfo != null);
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        if (this.rcs.isy() instanceof cux) {
            cgf2 = (cux)this.rcs.isy();
            nhz nhz2 = ((cux)cgf2).hgn().bjj(dnq2.hjm);
            fnp2.ahul = (int[])nhz2.bszv;
            fnp2.ahum = (float[])nhz2.bszw;
        }
        fnp2.hig = this.ilv();
        fnp2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnp2.TargetObjectGUID = dnq2.TargetObjectGUID;
        fnp2.hjk = fnp2.SourceObjectGUID;
        fnp2.hjl = this.rcs.isy().getResourceType();
        fnp2.hjm = dnq2.hjm;
        fnp2.drr = aiq.aaa(this.rcs.isy());
        fnp2.xsw = dnq2.xsw;
        fnp2.Magnitude = this.amw(dnq2.Magnitude);
        fnp2.Duration = dnq2.Duration;
        fnp2.ahui = this.ixl();
        fnp2.aaa(dnq2.njz);
        if (SFResourceConstants.emt(dnq2.TargetResourceType) && this.rcs.isy() instanceof cux) {
            cgf2 = ((cux)this.rcs.isy()).bes();
            if (cgf2 != null && ((aiq)cgf2).vin() != null) {
                fnp2.Magnitude *= ((aiq)cgf2).vin().aaa(dnq2.TargetObjectGUID, dnq2.hjm, dnq2.TargetPosition);
            }
            if (cgf2 != null && ((aiq)cgf2).uvx() != null && bsb.aya(sFNaturalMissileInfo.EffectType)) {
                fnp2.Magnitude += ((aiq)cgf2).uvx().fgm(sFNaturalMissileInfo.EffectType);
            }
        }
        fnp2.hjo = dnq2.hjo;
        fnp2.EffectType = sFNaturalMissileInfo.EffectType;
        fnp2.xku = 1;
        fnp2.ahun = this.rcs.bzu(dnq2.hjo);
        fnp2.ahuo = this.rcs.isy().haw();
        fnp2.xsx = dnq2.xsx;
        fnp2.xsy = dnq2.xsy;
        fnp2.lgd = dnq2.lgd;
        fnp2.CauseObjectAlignmentSuspicious = dnq2.CauseObjectAlignmentSuspicious;
        fnp2.CauseObjectRaceAlliance = dnq2.CauseObjectRaceAlliance;
        fnp2.CauseObjectLawful = dnq2.CauseObjectLawful;
        fnp2.CauseObjectDuelData = dnq2.CauseObjectDuelData;
        fnp2.egp = dnq2.egp;
        fnp2.pey = dnq2.pey;
        fnp2.xsz = dnq2.xsz;
        fnp2.SourcePosition = dnq2.SourcePosition;
        fnp2.njt = dnq2.njt;
        fnp2.TargetPosition = dnq2.TargetPosition;
        fnp2.TargetResourceType = dnq2.TargetResourceType;
        fnp2.gsl = dnq2.gsl;
        if (sFNaturalMissileInfo.cjc()) {
            fnp2.hji = 1;
            fnp2.EffectDuration = this.afb(this.vum.hjm, 258);
        } else {
            fnp2.hji = 5;
            fnp2.EffectDuration = this.afb(this.vum.hjm, 260);
        }
        this.MessageDelegator.abf(fnp2);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants$RadiusTypes;
import spenefett.util.SFGamelogicInfo;

public class dky
extends dle {
    private static final String[] cors = new String[]{"s_Toxic Rain_1", "s_Wall of Fire_1", "s_Flames of Vengeance_1", "s_Acid Rain_1", "s_Death Fog_1", "s_Thunderstorm_1", "s_Ice Storm_1", "s_Rain of Arrows_1"};
    private static final float[] cort = new float[]{3.9f, 4.5f, 4.5f, 7.4f, 6.0f, 7.4f, 7.5f, qsz.ciag};
    private static int[] coru = null;
    private SFSkillPowerConstants$RadiusTypes xkg = null;
    private boolean xkh = false;
    private boolean nkn = false;
    private int xki = 0;

    public SFSkillPowerConstants$RadiusTypes ixb() {
        return this.xkg;
    }

    public void aaa(SFSkillPowerConstants$RadiusTypes radiusTypes) {
        this.xkg = radiusTypes;
    }

    public boolean ixc() {
        return this.xkh;
    }

    public void arj(boolean bl) {
        this.xkh = bl;
    }

    public boolean ixd() {
        return this.nkn;
    }

    public void ajq(boolean bl) {
        this.nkn = bl;
    }

    public int ixe() {
        return this.xki;
    }

    public void cax(int n) {
        this.xki = n;
    }

    @Override
    public final float akp(float f) {
        assert (this.xkg != null);
        assert (f > 0.0f);
        float f2 = SFSkillPowerConstants.aaa(this.xkg, f);
        int[] nArray = dky.xgy();
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] <= 0 || this.SkillType != nArray[i]) continue;
            f2 = this.acv(f2, cort[i]);
            break;
        }
        if (SFSkillConstants.copx > 0 && this.SkillType == SFSkillConstants.copx) {
            f2 = 3.0f;
        }
        if (SFSkillConstants.copz > 0 && this.SkillType == SFSkillConstants.copz) {
            f2 = 9.0f;
        }
        return f2;
    }

    private static int[] xgy() {
        if (coru == null) {
            int[] nArray = new int[cors.length];
            for (int i = 0; i < cors.length; ++i) {
                nArray[i] = SFGamelogicInfo.sbz().arm(cors[i]);
                if (nArray[i] > 0) continue;
                nhv.aav(5, "SFAreaModificationSkill", "artSizedTypes() '" + cors[i] + "' does not resolve in the skill tree, so that field AoE keeps damaging further than it draws");
            }
            coru = nArray;
        }
        return coru;
    }

    private float acv(float f, float f2) {
        float f3 = SFSkillPowerConstants.aaa(this.xkg, 1.0f);
        float f4 = SFSkillPowerConstants.aaa(this.xkg, 100.0f);
        if (f2 <= f3 || f4 <= f3) {
            return f2;
        }
        return f3 + (f - f3) * (f2 - f3) / (f4 - f3);
    }

    @Override
    public void imn() {
        assert (!this.xkx);
        assert (this.xky == null);
        assert (this.vum != null);
        this.xkx = true;
        this.aae(this.vum);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dky dky2 = (dky)dhf2;
        dky2.aaa(this.xkg);
        dky2.arj(this.xkh);
        dky2.ajq(this.nkn);
        dky2.cax(this.xki);
    }

    @Override
    public void imp() {
        assert (this.vum != null);
        assert (!this.xkw);
        this.aae(this.vum);
    }

    private void aae(dnq dnq2) {
        Object object;
        assert (dnq2.TargetObjectGUID != null);
        fnj fnj2 = (fnj)this.MessageDelegator.aap(9224, this.GUID, this.MessageDelegator.getGUID());
        if (this.rcs.isy() instanceof cux) {
            object = (cux)this.rcs.isy();
            nhz nhz2 = ((cux)object).hgn().bjj(dnq2.hjm);
            fnj2.ahul = (int[])nhz2.bszv;
            fnj2.ahum = (float[])nhz2.bszw;
        }
        if (this.xkw) {
            fnj2.ahvp = 4;
        }
        fnj2.hig = this.ilv();
        fnj2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnj2.TargetObjectGUID = dnq2.TargetObjectGUID;
        fnj2.hjk = fnj2.SourceObjectGUID;
        fnj2.hjl = this.rcs.isy().getResourceType();
        fnj2.hjm = dnq2.hjm;
        fnj2.drr = aiq.aaa(this.rcs.isy());
        fnj2.xsw = dnq2.xsw;
        fnj2.Magnitude = this.amx(dnq2.Magnitude);
        if (bsb.clww > 0 && this.EffectType == bsb.clww && this.rcs.isy() instanceof cux && ((cux)this.rcs.isy()).bes() != null && ((cux)this.rcs.isy()).bes().vin() != null) {
            fnj2.Magnitude = ((cux)this.rcs.isy()).bes().vin().wjj();
        }
        if (SFSkillConstants.copy > 0 && dnq2.hjm == SFSkillConstants.copy) {
            fnj2.Magnitude = 7.5f;
        }
        if (bsb.mqa > 0 && this.EffectType == bsb.mqa && this.rcs.isy() instanceof cux && ((cux)this.rcs.isy()).bes() != null && ((cux)this.rcs.isy()).bes().uvx() != null) {
            fnj2.Magnitude *= 1.0f + ((cux)this.rcs.isy()).bes().uvx().xij();
        }
        if (this.rcs.isy() instanceof cux && bsb.aya(this.EffectType) && ((cux)this.rcs.isy()).bes() != null && ((cux)this.rcs.isy()).bes().uvx() != null) {
            fnj2.cqua = ((cux)this.rcs.isy()).bes().uvx().fgm(this.EffectType);
        }
        if (fnj2.ahuk == 0 && this.rcs.isy() instanceof cux && ((cux)this.rcs.isy()).bes() != null && ((cux)this.rcs.isy()).bes().vin() != null) {
            fnj2.ahuk = ((cux)this.rcs.isy()).bes().vin().eug(dnq2.hjm);
        }
        if (bsb.clwx > 0 && fnj2.ahuk == bsb.clwx) {
            fnj2.cmae = ((cux)this.rcs.isy()).bes().vin().wjn();
        }
        if (fnj2.cmae == 0.0f && this.rcs.isy() instanceof cux && ((cux)this.rcs.isy()).bes() != null && ((cux)this.rcs.isy()).bes().vin() != null) {
            fnj2.cmae = ((cux)this.rcs.isy()).bes().vin().eto(dnq2.hjm);
        }
        fnj2.Duration = dnq2.Duration;
        fnj2.ahui = this.arm(this.ils());
        fnj2.aaa(dnq2.njz);
        fnj2.hjo = dnq2.hjo;
        fnj2.EffectType = this.EffectType;
        fnj2.hji = this.hji;
        fnj2.xku = this.xku;
        fnj2.EffectDuration = this.arl(dnq2.xta);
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
        fnj2.SourcePosition = dnq2.SourcePosition;
        fnj2.Radius = this.akp(dnq2.Power);
        fnj2.Position = dnq2.TargetPosition;
        fnj2.ahtx = bbi.aqr(dnq2.xsv);
        object = this.ixp();
        if (object == null) {
            nhv.aav(5, "SFAreaModificationSkill", "sendFunctionAreaEffectMessage() TargetGroup is null.");
            return;
        }
        fnj2.nkm = ((dnw)object).ResourceTypes;
        if (this.xkh) {
            fnj2.nkl = null;
        }
        fnj2.xki = this.xki;
        fnj2.nkn = this.nkn;
        if (!fnj2.TargetObjectGUID.equals(net.bpgj)) {
            fnj2.njt = dnq2.njt;
            fnj2.TargetResourceType = dnq2.TargetResourceType;
        }
        if (fnj2.nkn && dnq2.xsu != null) {
            assert (fnj2.njt != null);
            fnj2.xsu = dnq2.xsu;
        }
        this.MessageDelegator.abf(fnj2);
    }
}


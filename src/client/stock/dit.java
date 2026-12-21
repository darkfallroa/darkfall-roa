// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoAddEffect;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dit
extends cgf {
    private final djf xbq;
    private Map xbr = ner.rzk();
    private Map xbs = ner.rzk();
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public dit(djf djf2) {
        this.xbq = djf2;
    }

    public void aaa(dyh dyh2) {
        if (dyh2 == null) {
            return;
        }
        dyh dyh3 = (dyh)this.xbs.get(dyh2.aod());
        if (dyh3 != null) {
            nhv.aav(5, "SFSkillAmendmentManager", "createProcessEffectAmendment() ProcEffectAmendment already exists");
            nhv.aav(5, "SFSkillAmendmentManager", "createProcessEffectAmendment() " + String.valueOf(dyh2));
            return;
        }
        if (dyh2.aod() <= 0) {
            nhv.aav(5, "SFSkillAmendmentManager", "createProcessEffectAmendment() Effect Skill Type is invalid!");
            return;
        }
        if (dyh2.aoe() <= 0 || dyh2.aoe() > 5) {
            nhv.aav(5, "SFSkillAmendmentManager", "createProcessEffectAmendment() Effect Skill Level is invalid!");
            return;
        }
        if (dyh2.kee() <= 0.0f || dyh2.kee() > 1.0f) {
            nhv.aav(5, "SFSkillAmendmentManager", "createProcessEffectAmendment() Effect Skill Probability is invalid!");
            return;
        }
        this.xbs.put(dyh2.aod(), dyh2);
        doj doj2 = this.xbq.isy().hbj();
        if (doj2 == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "createProcessEffectAmendment() No default weaponinfocache found.");
            return;
        }
        doj2.xux = dyh2;
    }

    public void aab(dyh dyh2) {
        if (dyh2 == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "removeProcessEffectAmendment() procEffect is null.");
            return;
        }
        dyh dyh3 = (dyh)this.xbs.remove(dyh2.aod());
        if (dyh3 == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "removeProcessEffectAmendment() Could not find process effect");
            return;
        }
    }

    public void aaa(int n, int n2, float f, boolean bl, int n3, dnq dnq2) {
        dyh dyh2 = new dyh(n, n2, f);
        if (n3 <= 0) {
            nhv.aav(5, "SFSkillAmendmentManager", "triggerProcSkill() TargetGroupType is invalid for skill '" + kps.dww(n) + "'");
            return;
        }
        dnw dnw2 = dho.byu(n3);
        if (dnw2 == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "triggerProcSkill() Could not find targetgroup " + dho.wyi);
            return;
        }
        if (!dnw2.cbr(dnq2.TargetResourceType)) {
            return;
        }
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
        grh2.SkillType = n;
        grh2.hjo = this.xbq.itg();
        njq njq2 = (njq)kps.dxj(n);
        if (njq2 == null) {
            return;
        }
        if (this.xbq.isy() == null) {
            return;
        }
        if (this.xbq.isy().gdz() == null) {
            return;
        }
        SFSkillConstants$MagicSkillCategoryTypes sFSkillConstants$MagicSkillCategoryTypes = njq2.sjw();
        SFSkillConstants$MagicSkillModeTypes sFSkillConstants$MagicSkillModeTypes = njq2.sjx();
        if (sFSkillConstants$MagicSkillModeTypes.equals((Object)SFSkillConstants$MagicSkillModeTypes.MODE_BUFF) || sFSkillConstants$MagicSkillModeTypes.equals((Object)SFSkillConstants$MagicSkillModeTypes.MODE_HEALING) || sFSkillConstants$MagicSkillCategoryTypes.equals((Object)SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF)) {
            grh2.njt = this.xbq.isy().gwd();
            grh2.TargetObjectGUID = dnq2.hjk;
            grh2.TargetPosition = dnq2.SourcePosition;
            grh2.TargetResourceType = this.xbq.isy().getResourceType();
        } else {
            grh2.njt = dnq2.njt;
            grh2.TargetObjectGUID = dnq2.TargetObjectGUID;
            grh2.TargetPosition = dnq2.TargetPosition;
            grh2.TargetResourceType = dnq2.TargetResourceType;
        }
        grh2.ajrw = dnq2.xta;
        grh2.Position = this.xbq.xct.gdz().gav();
        grh2.Rotation = this.xbq.xct.gdz().gax();
        this.xbq.aaa(dyh2, grh2, bl);
    }

    public void aaa(int n, dnq dnq2, int n2) {
        if (n == SFSkillConstants.aqr("s_earthquake")) {
            return;
        }
        if (kps.adz(n, SFSkillConstants.wha)) {
            return;
        }
        doj doj2 = this.xbq.isy().bit(dnq2.hjo);
        if (doj2 == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "triggerProcessEffectAmendments() No weaponinfocache found for sessionID " + dnq2.hjo);
            return;
        }
        dyh dyh2 = doj2.xux;
        if (dyh2 == null) {
            return;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillAmendmentManager", "triggerProcessEffectAmendments() TargetGroupType is invalid for skill '" + kps.dww(n) + "'");
            return;
        }
        dnw dnw2 = dho.byu(n2);
        if (dnw2 == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "triggerProcessEffectAmendments() Could not find targetgroup " + dho.wyi);
            return;
        }
        if (!dnw2.cbr(dnq2.TargetResourceType)) {
            return;
        }
        niu niu2 = niu.six();
        if (!niu2.agu(dyh2.kee())) {
            return;
        }
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
        grh2.SkillType = dyh2.aod();
        grh2.hjo = this.xbq.itg();
        njq njq2 = (njq)kps.dxj(dyh2.aod());
        if (njq2 == null) {
            return;
        }
        if (this.xbq.isy() == null) {
            return;
        }
        if (this.xbq.isy().gdz() == null) {
            return;
        }
        SFSkillConstants$MagicSkillCategoryTypes sFSkillConstants$MagicSkillCategoryTypes = njq2.sjw();
        SFSkillConstants$MagicSkillModeTypes sFSkillConstants$MagicSkillModeTypes = njq2.sjx();
        if (sFSkillConstants$MagicSkillModeTypes.equals((Object)SFSkillConstants$MagicSkillModeTypes.MODE_BUFF) || sFSkillConstants$MagicSkillModeTypes.equals((Object)SFSkillConstants$MagicSkillModeTypes.MODE_HEALING) || sFSkillConstants$MagicSkillCategoryTypes.equals((Object)SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF)) {
            grh2.njt = this.xbq.isy().gwd();
            grh2.TargetObjectGUID = dnq2.hjk;
            grh2.TargetPosition = dnq2.SourcePosition;
            grh2.TargetResourceType = this.xbq.isy().getResourceType();
        } else {
            grh2.njt = dnq2.njt;
            grh2.TargetObjectGUID = dnq2.TargetObjectGUID;
            grh2.TargetPosition = dnq2.TargetPosition;
            grh2.TargetResourceType = dnq2.TargetResourceType;
        }
        grh2.ajrw = dnq2.xta;
        grh2.Position = this.xbq.xct.gdz().gav();
        grh2.Rotation = this.xbq.xct.gdz().gax();
        this.xbq.aaa(dyh2, grh2, true);
    }

    public void aaa(SFEnchantmentInfoAddEffect sFEnchantmentInfoAddEffect, float f) {
        if (sFEnchantmentInfoAddEffect == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "createAmendment() Info is null.");
            return;
        }
        dis dis2 = (dis)this.xbr.get(sFEnchantmentInfoAddEffect.SkillType);
        if (dis2 != null) {
            nhv.aav(5, "SFSkillAmendmentManager", "createAmendment() SkillAmendment already exists for skill '" + sFEnchantmentInfoAddEffect.getSkillName() + "'");
            nhv.aav(5, "SFSkillAmendmentManager", "createAmendment() " + String.valueOf(dis2));
            return;
        }
        dis2 = new dis(sFEnchantmentInfoAddEffect.SkillType, sFEnchantmentInfoAddEffect.EffectType, f);
        this.xbr.put(dis2.xbn, dis2);
        doj doj2 = this.xbq.isy().hbj();
        if (doj2 == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "createAmendment() No default weaponinfocache found.");
            return;
        }
        if (doj2.xuw != null && (doj2.xuw.xbo != dis2.xbo || doj2.xuw.xbp != dis2.xbp || doj2.xuw.xbn != dis2.xbn)) assert (false);
        doj2.xuw = dis2;
    }

    public void aaa(SFEnchantmentInfoAddEffect sFEnchantmentInfoAddEffect) {
        if (sFEnchantmentInfoAddEffect == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "removeAmendment() Info is null.");
            return;
        }
        dis dis2 = (dis)this.xbr.remove(sFEnchantmentInfoAddEffect.SkillType);
        if (dis2 == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "removeAmendment() Could not find skillamendment for skill '" + sFEnchantmentInfoAddEffect.getSkillName() + "'");
            return;
        }
    }

    public void aab(int n, dnq dnq2, int n2) {
        Object object;
        if (kps.adz(n, SFSkillConstants.wha)) {
            return;
        }
        doj doj2 = this.xbq.isy().bit(dnq2.hjo);
        if (doj2 == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "triggerAmendments() No weaponinfocache found for sessionID " + dnq2.hjo);
            return;
        }
        dis dis2 = doj2.xuw;
        if (dis2 == null) {
            return;
        }
        if (!kps.adz(n, dis2.xbn)) {
            return;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFSkillAmendmentManager", "triggerAmendments() TargetGroupType is invalid for skill '" + kps.dww(n) + "'");
            return;
        }
        dnw dnw2 = dho.byu(n2);
        if (dnw2 == null) {
            nhv.aav(5, "SFSkillAmendmentManager", "triggerAmendments() Could not find targetgroup " + dho.wyi);
            return;
        }
        if (!dnw2.cbr(dnq2.TargetResourceType)) {
            return;
        }
        float f = dis2.xbp * dnq2.Magnitude;
        if (this.xbq.isy() instanceof cux && SFResourceConstants.emt(dnq2.TargetResourceType) && bsb.aya(dis2.xbo) && (object = ((cux)this.xbq.isy()).bes()) != null && ((aiq)object).uvx() != null) {
            f += ((aiq)object).uvx().fgm(dis2.xbo);
        }
        object = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        ((fnp)object).hig = SFFunctionConstants.nia;
        ((fnp)object).SourceObjectGUID = this.xbq.isy().getGUID();
        ((fnp)object).TargetObjectGUID = dnq2.TargetObjectGUID;
        ((fnp)object).hjk = ((fnp)object).SourceObjectGUID;
        ((fnp)object).hjl = this.xbq.isy().getResourceType();
        ((fnp)object).hjm = dnq2.hjm;
        ((fnp)object).drr = aiq.aaa(this.xbq.isy());
        ((fnp)object).xsw = dnq2.xsw;
        ((fnp)object).Magnitude = f;
        ((fnp)object).Duration = dnq2.Duration;
        ((fnp)object).ahui = 0.0f;
        ((fnp)object).aaa(dnq2.njz);
        ((fnp)object).hjo = dnq2.hjo;
        ((fnp)object).EffectType = dis2.xbo;
        ((fnp)object).hji = 0;
        ((fnp)object).xku = 1;
        ((fnp)object).EffectDuration = -3.0;
        if (this.xbq.isy() instanceof cux) {
            cux cux2 = (cux)this.xbq.isy();
            nhz nhz2 = cux2.hgn().bjj(((fnp)object).hjm);
            ((fnp)object).ahul = (int[])nhz2.bszv;
            ((fnp)object).ahum = (float[])nhz2.bszw;
        }
        ((fnp)object).ahun = null;
        ((fnp)object).xsx = dnq2.xsx;
        ((fnp)object).xsy = dnq2.xsy;
        ((fnp)object).lgd = dnq2.lgd;
        ((fnp)object).CauseObjectAlignmentSuspicious = dnq2.CauseObjectAlignmentSuspicious;
        ((fnp)object).CauseObjectRaceAlliance = dnq2.CauseObjectRaceAlliance;
        ((fnp)object).CauseObjectLawful = dnq2.CauseObjectLawful;
        ((fnp)object).CauseObjectDuelData = dnq2.CauseObjectDuelData;
        ((fnp)object).egp = dnq2.egp;
        ((fnp)object).hjn = dnq2.hjn;
        ((fnp)object).pey = dnq2.pey;
        ((fnp)object).xsz = dnq2.xsz;
        ((fnp)object).SourcePosition = dnq2.SourcePosition;
        ((fnp)object).gsl = dnq2.gsl;
        this.MessageDelegator.abf((SFMessageBase)object);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoAddEffect;

public class bce
extends esw {
    private final hdb bwS;
    private Map bwT = kvs.cgz();
    private static dux Xl = hsj.bvK();

    public bce(hdb hdb2) {
        this.bwS = hdb2;
    }

    public void a(SFEnchantmentInfoAddEffect sFEnchantmentInfoAddEffect, float f2) {
        if (sFEnchantmentInfoAddEffect == null) {
            dkh.c(5, "SFSkillAmendmentManager", "createAmendment() Info is null.");
            return;
        }
        cgm cgm2 = (cgm)this.bwT.get(sFEnchantmentInfoAddEffect.SkillType);
        if (cgm2 != null) {
            dkh.c(5, "SFSkillAmendmentManager", "createAmendment() SkillAmendment already exists for skill '" + sFEnchantmentInfoAddEffect.getSkillName() + "'");
            dkh.c(5, "SFSkillAmendmentManager", "createAmendment() " + cgm2);
            return;
        }
        cgm2 = new cgm(sFEnchantmentInfoAddEffect.SkillType, sFEnchantmentInfoAddEffect.EffectType, f2);
        this.bwT.put(cgm2.SkillType, cgm2);
        kpw kpw2 = this.bwS.bWI().atW();
        if (kpw2 == null) {
            dkh.c(5, "SFSkillAmendmentManager", "createAmendment() No default weaponinfocache found.");
            return;
        }
        if (kpw2.kGv != null && (kpw2.kGv.EffectType != cgm2.EffectType || kpw2.kGv.Magnitude != cgm2.Magnitude || kpw2.kGv.SkillType != cgm2.SkillType)) assert (false);
        kpw2.kGv = cgm2;
    }

    public void a(SFEnchantmentInfoAddEffect sFEnchantmentInfoAddEffect) {
        if (sFEnchantmentInfoAddEffect == null) {
            dkh.c(5, "SFSkillAmendmentManager", "removeAmendment() Info is null.");
            return;
        }
        cgm cgm2 = (cgm)this.bwT.remove(sFEnchantmentInfoAddEffect.SkillType);
        if (cgm2 == null) {
            dkh.c(5, "SFSkillAmendmentManager", "removeAmendment() Could not find skillamendment for skill '" + sFEnchantmentInfoAddEffect.getSkillName() + "'");
            return;
        }
    }

    public void a(int n2, oe oe2, int n3) {
        if (Xl.isDescendant(n2, arc.aUc)) {
            return;
        }
        kpw kpw2 = this.bwS.bWI().oI(oe2.hQ);
        if (kpw2 == null) {
            dkh.c(5, "SFSkillAmendmentManager", "triggerAmendments() No weaponinfocache found for sessionID " + oe2.hQ);
            return;
        }
        cgm cgm2 = kpw2.kGv;
        if (cgm2 == null) {
            return;
        }
        if (!Xl.isDescendant(n2, cgm2.SkillType)) {
            return;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFSkillAmendmentManager", "triggerAmendments() TargetGroupType is invalid for skill '" + Xl.getName(n2) + "'");
            return;
        }
        bks bks2 = lji.Fr(n3);
        if (bks2 == null) {
            dkh.c(5, "SFSkillAmendmentManager", "triggerAmendments() Could not find targetgroup " + lji.llJ);
            return;
        }
        if (!bks2.im(oe2.TargetResourceType)) {
            return;
        }
        float f2 = cgm2.Magnitude * oe2.Magnitude;
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = lmr.lnF;
        gsx2.SourceObjectGUID = this.bwS.bWI().getGUID();
        gsx2.TargetObjectGUID = oe2.TargetObjectGUID;
        gsx2.IW = gsx2.SourceObjectGUID;
        gsx2.NG = this.bwS.bWI().br();
        gsx2.IY = oe2.IY;
        gsx2.IZ = oe2.IZ;
        gsx2.Magnitude = f2;
        gsx2.Duration = oe2.Duration;
        gsx2.hFe = 0.0f;
        gsx2.a(oe2.IV);
        gsx2.hQ = oe2.hQ;
        gsx2.EffectType = cgm2.EffectType;
        gsx2.dva = 0;
        gsx2.dvb = 1;
        gsx2.EffectDuration = -3.0;
        gsx2.hFg = null;
        gsx2.Ja = oe2.Ja;
        gsx2.SourcePosition = oe2.SourcePosition;
        this.MessageDelegator.x(gsx2);
    }
}


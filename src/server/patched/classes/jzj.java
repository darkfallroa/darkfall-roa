// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jzj
extends epa {
    private static final boolean Xi = false;
    private gsx eHw = null;
    private static dux si = hsj.bvG();
    private static dux Xl = hsj.bvK();

    public jzj() {
        this.fuB = SFFunctionConstants.FunctionObjectTypes.PERFORM_ADVANCED_EFFECT;
    }

    public final void a(int n, ayz ayz2) {
        assert (ayz2 != null);
        if (ayz2.caC() != 9227) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)"doFunction() FunctionMessage is not SFFunctionEffectMessage.");
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("doFunction() FromGUID=" + ayz2.cC() + " Message is: " + ayz2.getClass().getName()));
            this.aAC();
            return;
        }
        if (ayz2.IW == null) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("doFunction() : CauseObject is null!!! Cannot proceed!!! Message = " + ayz2.toString()));
            this.aAC();
            return;
        }
        gcu gcu2 = (gcu)this.br(ayz2.TargetObjectGUID);
        if (gcu2 == null) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("doFunction() TargetObject " + ayz2.TargetObjectGUID + " was not found."));
            this.aAC();
            return;
        }
        big big2 = (big)Xl.pi(ayz2.IY);
        if (big2 == null) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("doFunction() No listitem mapped to skilltype " + ayz2.IY + " in skilltree."));
            this.aAC();
            return;
        }
        assert (ayz2 instanceof gsx);
        this.eHw = (gsx)ayz2;
        if (DfMasteryAbilities.convertOracleHit(this, gcu2, this.eHw)) {
            if (ayz2.Cq()) {
                this.a(ayz2, true, ayz2.TargetObjectGUID);
            }
            this.aAC();
            return;
        }
        bei bei2 = (bei)si.pi(this.eHw.EffectType);
        boolean bl = si.isDescendant(bei2.getType(), mk.ud);
        boolean bl2 = this.eHw.IW.equals((Object)gcu2.getGUID());
        if (this.eHw.Ja && bl && !bl2 && !gcu2.KL() && !gcu2.bbc()) {
            if (lft.Kn(this.eHw.TargetResourceType)) {
                this.g(this.eHw.IW, SFChatConstants.ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_SOURCE_PREVENTS_DAMAGE_ON_PLAYER_SOURCE, new hbe[0]);
            } else {
                this.g(this.eHw.IW, SFChatConstants.ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_SOURCE_PREVENTS_DAMAGE_ON_OBJECT_SOURCE, new hbe[0]);
            }
            if (gcu2 instanceof beo) {
                ((beo)((Object)gcu2)).a(SFChatConstants.ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_SOURCE_PREVENTS_DAMAGE_TARGET, new hbe[0]);
            }
            if (ayz2.Cq()) {
                this.a(ayz2, false, ayz2.TargetObjectGUID);
            }
            return;
        }
        if (Xl.isDescendant(ayz2.IY, arc.aSL)) {
            boolean bl3 = false;
            if (ayz2.Cr()) {
                bl3 = false;
            } else if (big2.Ns() == SFSkillConstants.MagicSkillModeTypes.MODE_DEBUFF) {
                bl3 = this.a(gcu2, this.eHw.IW, this.eHw.hQ);
            } else if (big2.Ns() == SFSkillConstants.MagicSkillModeTypes.MODE_OFFENSIVE) {
                bl3 = this.a(gcu2, this.eHw.IW, this.eHw.hQ);
            }
            if (bl3) {
                ayz2.aYS |= 0x10;
                ayz2.TargetObjectGUID = ayz2.SourceObjectGUID;
                this.MessageDelegator.w((SFMessageBase)ayz2);
                this.aAC();
                return;
            }
        }
        this.a(this.eHw, gcu2, big2);
        this.aAC();
    }

    private void a(gcu gcu2, gsx gsx2, big big2, float f) {
        int n;
        int n2;
        assert (gcu2 != null);
        assert (gsx2 != null);
        assert (big2 != null);
        float f2 = DfTalismanCombat.magnitude(gsx2.Magnitude, this, gcu2, gsx2);
        if (Xl.isDescendant(big2.getType(), arc.aUc) && f2 > 55.0f) {
            f2 = 55.0f;
        }
        float f3 = DfTalismanCombat.protection(gcu2.aup().py(gsx2.EffectType), this, gcu2, gsx2);
        f3 = DfMasteryAbilities.arrowProtection(f3, this, gcu2, gsx2);
        f2 = f2 - f3 + f;
        if (Xl.isDescendant(big2.getType(), arc.aSL)) {
            if (f2 < 42.0f) {
                f2 = (int)this.iV(f2);
            } else if (f2 > 65.0f) {
                f2 = 65.0f;
            }
        } else {
            if (f2 > 55.0f) {
                f2 = 55.0f;
            }
            f2 = (int)this.iV(f2);
        }
        if (f2 == 0.0f) {
            if (gsx2.Cq()) {
                this.a((ayz)gsx2, false, gsx2.TargetObjectGUID);
            }
            return;
        }
        bei bei2 = (bei)si.pi(gsx2.EffectType);
        if (bei2 == null) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("applyEffect() ListItem is null for effecttype=" + gsx2.EffectType));
            return;
        }
        if (!bei2.Kn()) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("applyEffect() Effect '" + bei2.getName() + "' contains no AttributeAlterations."));
            return;
        }
        SFSkillExtension.ExtensionType[] extensionTypeArray = null;
        if (gsx2.hFg != null && (extensionTypeArray = SFSkillExtension.ExtensionType.getExtensionTypes((int[])gsx2.hFg)) == null) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("applyEffect() ExtensionTypeOrdinals are invalid for skill '" + Xl.getName(gsx2.IY) + "'"));
        }
        abm[] abmArray = bei2.Kl();
        boolean bl = false;
        boolean bl2 = false;
        float f4 = 0.0f;
        if (DfParryDisable.isDisablingBlow(gsx2.IY)) {
            DfParryDisable.onHit(this, gsx2, gcu2);
        }
        boolean bl3 = DfParryDisable.blocked(gcu2);
        if (!big2.Nu() && !bl3) {
            int n3 = abmArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (abmArray[n2].AttributeType != 352) continue;
                bl2 = true;
                if (!(gcu2 instanceof drx)) continue;
                drx drx2 = (drx)gcu2;
                if (!arc.eX(gsx2.IY)) continue;
                bl = knm.kBG ? true : drx2.aty().Gq(arc.aST);
            }
        }
        int n4 = n2 = si.isDescendant(bei2.getType(), mk.ud) ? 1 : 0;
        if (bl) {
            drx drx3 = (drx)gcu2;
            f4 = this.a(gsx2.bjk(), drx3, n2 != 0 && bl2);
            float f5 = lgv.b(drx3, f4);
            if (f5 > 0.0f) {
                this.i(gsx2.SourceObjectGUID, -f5);
            }
            if (drx3.bbg()) {
                drx3.atU().yS(arc.aST);
            }
        } else {
            f4 = this.a(gsx2.bjk(), gcu2, n2 != 0 && bl2);
        }
        if (gcu2.KL() && Xl.isDescendant(gsx2.IY, arc.aUc)) {
            f4 *= 0.5f;
        }
        if (ResourceTree.isDescendant(gsx2.NG, lft.kYa)) {
            if (gcu2.KO()) {
                float f6 = f4 = gsx2.bjk() == SFSkillConstants.HitLocationTypes.HIT_IN_THE_BACK ? (f4 = f4 + f4 * 0.2f / 2.0f) : (f4 = f4 + f4 * 0.2f);
            }
            if (gcu2.bbd()) {
                f4 *= 6.0f;
            }
            if (gcu2.bbe()) {
                f4 *= 2.0f;
            }
        }
        float f7 = 0.0f;
        float f8 = 0.0f;
        boolean bl4 = false;
        SFGUID[] sFGUIDArray = new SFGUID[abmArray.length];
        int n5 = abmArray.length;
        for (n = 0; n < n5; ++n) {
            int n6;
            drx drx4;
            float f9 = f2 * abmArray[n].ado;
            if (f4 != 0.0f) {
                f9 *= f4;
            }
            if (extensionTypeArray != null && gcu2 instanceof drx) {
                drx4 = (drx)gcu2;
                int n7 = extensionTypeArray.length;
                block6: for (n6 = 0; n6 < n7; ++n6) {
                    SFSkillExtension.ExtensionType extensionType = extensionTypeArray[n6];
                    switch (extensionType) {
                        case DESTROYER: {
                            if (abmArray[n].AttributeType != 352 || !Xl.isDescendant(gsx2.IY, arc.aRQ) || !drx4.atA().bGo() || !drx4.atA().bGk()) continue block6;
                            f9 += f9 * 0.4f;
                            continue block6;
                        }
                        case MAGE_KILLER: {
                            if (abmArray[n].AttributeType != 352 || !Xl.isDescendant(gsx2.IY, arc.aRE) || !drx4.atA().bGo() || !drx4.atA().bGk()) continue block6;
                            f9 += f9 * 0.2f;
                            continue block6;
                        }
                    }
                }
            }
            if (gcu2 instanceof drx && bl2 && abmArray[n].AttributeType == 400 && (drx4 = (drx)gcu2).atA().d(SFSkillExtension.ExtensionType.UNFAZED)) {
                f9 += f9 * -0.5f;
            }
            float f10 = f9;
            f9 = DfMasteryAbilities.delta(f9, this, gcu2, gsx2, abmArray[n].AttributeType);
            drx4 = new dsr();
            ((igd)drx4).setGUID(this.MessageDelegator.DT());
            ((igd)drx4).bm(gsx2.EffectDuration);
            ((igd)drx4).Cb(gsx2.dvb);
            ((igd)drx4).kF(gsx2.dva);
            ((bxz)drx4).fU(abmArray[n].AttributeType);
            if (((igd)drx4).bDA() > 0.0 && ((igd)drx4).bDJ()) {
                n6 = (int)((igd)drx4).bDA() * 1;
                float f11 = f9 / (float)n6;
                ((igd)drx4).Cc(n6);
                ((dsr)drx4).fe(f11);
                ((dsr)drx4).fd(0.0f);
                ((dsr)drx4).ff(f9);
            } else if (((igd)drx4).btN() && ((igd)drx4).bDJ()) {
                ((igd)drx4).Cc(1);
                ((dsr)drx4).fe(f9);
                ((dsr)drx4).fd(0.0f);
                ((dsr)drx4).ff(0.0f);
            } else {
                ((igd)drx4).Cc(0);
                ((dsr)drx4).fe(0.0f);
                ((dsr)drx4).fd(f9);
                ((dsr)drx4).ff(f9);
            }
            ((igd)drx4).jU(gsx2.IW);
            ((igd)drx4).Cd(gsx2.NG);
            ((igd)drx4).Ce(gsx2.IY);
            ((igd)drx4).ab(gsx2.EffectType);
            ((igd)drx4).lR(gsx2.hQ);
            ((igd)drx4).g(this.GUID);
            sFGUIDArray[n] = ((igd)drx4).getGUID();
            if (gcu2.a((dsr)drx4, gsx2.SourcePosition)) {
                bl4 = true;
                if (abmArray[n].AttributeType == 352) {
                    DfMasteryAbilities.afterHit(this, gcu2, gsx2, f9);
                }
                if (abmArray[n].AttributeType == 352 && f9 < f10 && DfMasteryAbilities.rangedHit(gsx2)) {
                    f8 = -f9;
                    DfMasteryAbilities.reportRangedHit(this, gcu2, gsx2, f10, f9);
                }
            }
            if (!(Math.abs(f9) > f7)) continue;
            f7 = Math.abs(f9);
        }
        if (bl4) {
            DfMasteryAbilities.afterOracleEffect(this, gcu2, gsx2);
        }
        if (bl4 && gsx2.Co()) {
            assert (gcu2.bu() != null);
            n = 0;
            if (gsx2.EffectType == 3168 || gsx2.EffectType == 3648 || gsx2.EffectType == 5184) {
                n = 1;
            }
            afs afs2 = (afs)this.MessageDelegator.a(9220, this.GUID, gsx2.cC());
            afs2.bu = gsx2.bu;
            afs2.apV = gcu2.getGUID();
            afs2.IU = gcu2.cp();
            afs2.apW = sFGUIDArray;
            afs2.apX = f8 > 0.0f ? f8 : (n != 0 ? f7 : f2);
            this.MessageDelegator.w((SFMessageBase)afs2);
        }
        if (gsx2.Cq()) {
            this.a((ayz)gsx2, bl4, gsx2.TargetObjectGUID);
        }
    }

    private boolean a(gcu gcu2, SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            dkh.c((int)0, (String)"SFPerformAdvancedEffectFO", (String)"checkIfSpellIsReflected() CauseobjectGUID is null.");
            assert (false);
            return false;
        }
        if (n <= 0) {
            dkh.c((int)0, (String)"SFPerformAdvancedEffectFO", (String)"checkIfSpellIsReflected() SessionID is invalid.");
            assert (false);
            return false;
        }
        kmt kmt2 = (kmt)gcu2.aup().pq(1376);
        if (kmt2 == null) {
            return false;
        }
        if (kmt2.ccP() == null) {
            if (kmt2.getBooleanValue()) {
                kmt2.lW(sFGUID);
                kmt2.HB(n);
                gcu2.baZ().aIR();
                return true;
            }
            return false;
        }
        if (!kmt2.ccP().equals((Object)sFGUID)) {
            return false;
        }
        return kmt2.ccQ() == n;
    }

    private float f(float f, float f2, float f3, float f4) {
        float f5 = lbh.ckg().IL(1) * 200.0f - 100.0f;
        float f6 = f - f2 - f5;
        float f7 = lbh.ckg().IL(1) * 200.0f - 100.0f;
        float f8 = f - f2 - f7;
        float f9 = f6;
        if (Math.abs(f8) < Math.abs(f6)) {
            f9 = f8;
        }
        float f10 = 0.0f;
        f10 = f9 < 0.0f ? f9 * (1.0f - f4) / 100.0f + 1.0f : f9 * (f3 - 1.0f) / 100.0f + 1.0f;
        return f10;
    }

    private float a(gcu gcu2, int n, boolean bl) {
        assert (gcu2 != null);
        assert (n > 0);
        int n2 = this.Gh(n);
        if (n2 < 0) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)"computeResistance() BaseAttributeType is invald.");
            return 0.0f;
        }
        int n3 = this.Gi(n);
        if (n3 < 0) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)"computeResistance() ResistanceSkillType is invald.");
            return 0.0f;
        }
        float f = gcu2.aup().q(n);
        float f2 = gcu2.aup().q(n2);
        float f3 = 0.0f;
        if (gcu2 instanceof drx) {
            drx drx2 = (drx)gcu2;
            f3 = drx2.aty().Gx(n3);
            if (bl) {
                if (lft.Kj(this.eHw.NG)) {
                    drx2.atU().s(n3, 2.09f);
                } else if (lft.Kn(this.eHw.NG) && !drx2.bbf()) {
                    drx2.atU().yS(n3);
                }
            }
        }
        return f + 20.0f * f2 / 100.0f + 30.0f * f3 / 100.0f;
    }

    private int Gh(int n) {
        switch (n) {
            case 544: {
                return 224;
            }
            case 528: {
                return 192;
            }
            case 560: {
                return 240;
            }
            case 576: {
                return 160;
            }
            case 592: {
                return 176;
            }
        }
        dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("getBaseAttribute() Invalid attributetype provided: " + n));
        assert (false);
        return -1;
    }

    private float a(SFSkillConstants.HitLocationTypes hitLocationTypes, gcu gcu2, boolean bl) {
        switch (hitLocationTypes) {
            case NO_HIT: {
                return 1.0f;
            }
            case HIT_IN_THE_FRONT: {
                if (gcu2 != null && bl) {
                    this.b(gcu2, lut.lxY);
                }
                return 1.0f;
            }
            case HIT_IN_THE_BACK: {
                if (gcu2 != null && bl) {
                    this.b(gcu2, lut.lxY);
                }
                return 1.4f;
            }
        }
        dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("getDamageModifierWithoutParry() Invalid hitlocationtype provided: " + hitLocationTypes));
        assert (false);
        return 0.0f;
    }

    private float a(SFSkillConstants.HitLocationTypes hitLocationTypes, drx drx2, boolean bl) {
        assert (drx2 != null);
        switch (hitLocationTypes) {
            case NO_HIT: {
                return 0.95f;
            }
            case HIT_IN_THE_FRONT: {
                if (!bl) break;
                this.b(drx2, lut.lxY);
                break;
            }
            case HIT_IN_THE_BACK: {
                if (bl) {
                    this.b(drx2, lut.lxY);
                }
                return 1.35f;
            }
            default: {
                dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("getDamageModifierWithParry() Invalid hitlocationtype provided: " + hitLocationTypes));
                assert (false);
                return 0.0f;
            }
        }
        float f = 0.0f;
        jua jua2 = (jua)drx2.eR().rK();
        buk buk2 = jua2.c(SFPaperdollConstants$LayerTypes.LAYER_SHIELD);
        if (buk2 != null) {
            this.b(drx2, lut.lxT);
            f = lft.JA(buk2.br());
        } else {
            int n = this.Gj(this.eHw.IY);
            if (n > 0) {
                this.b(drx2, n);
            }
            f = lft.JA(drx2.atA().ahJ);
        }
        assert (0.0f < f && f < 1.0f) : f;
        float f2 = 1.0f - f;
        return f2;
    }

    private int Gi(int n) {
        switch (n) {
            case 544: {
                return arc.aSn;
            }
            case 528: {
                return arc.aSo;
            }
            case 560: {
                return arc.aSp;
            }
            case 576: {
                return arc.aSq;
            }
            case 592: {
                return arc.aSr;
            }
        }
        dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("getResistanceSkill() Invalid attributetype provided: " + n));
        assert (false);
        return -1;
    }

    private int Gj(int n) {
        int n2 = lji.Lo((int)n);
        if (n2 <= 0) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("getSpecialEffectType() WeaponResourceType is invalid for skill '" + Xl.getName(n) + "'"));
            return -1;
        }
        SFInventoryConstants.WeaponTypes weaponTypes = SFInventoryConstants.WeaponTypes.getWeaponType((int)n2);
        if (weaponTypes == null) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("getSpecialEffectType() WeaponType is invalid for resource '" + ResourceTree.getName(n2) + "'"));
            return -1;
        }
        switch (weaponTypes) {
            case AXE: 
            case BOW: 
            case CLUB: 
            case SITHRA: 
            case SWORD: {
                return lut.lxU;
            }
            case GREATAXE: 
            case GREATCLUB: 
            case GREATSWORD: 
            case SIEGE_WEAPON: {
                return lut.lxV;
            }
            case KNIVES: {
                return lut.lxW;
            }
            case POLEARM: {
                return lut.lxX;
            }
        }
        dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("getSpecialEffectType() Invalid weapontype provided: " + weaponTypes));
        return -1;
    }

    private void a(gsx gsx2, gcu gcu2, big big2) {
        float f;
        float f2;
        float f3;
        float f4;
        int n;
        assert (gsx2 != null);
        assert (gcu2 != null);
        assert (big2 != null);
        if (big2.Nv() == null) {
            this.a(gcu2, gsx2, big2, 0.0f);
            return;
        }
        float f5 = 0.0f;
        float f6 = 0.0f;
        lig lig2 = big2.hQ(3);
        if (lig2 != null) {
            n = lig2.AttributeType;
            if (n <= 0) {
                dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("performEffect(Magnitude) MagResistanceAttributeType is invalid for skill '" + Xl.getName(gsx2.IY) + "'"));
                return;
            }
            f6 = f4 = this.a(gcu2, n, true);
            f3 = lig2.akd;
            f2 = lig2.erV;
            f5 = this.f(gsx2.IZ, f4, f3, f2);
        } else {
            lig2 = big2.hQ(2);
            if (lig2 != null) {
                f6 = gcu2.aup().q(lig2.AttributeType);
                f = lig2.akd;
                f4 = lig2.erV;
                f5 = this.f(0.0f, 0.0f, f, f4);
            }
        }
        lig2 = big2.hQ(1);
        if (lig2 != null && gsx2.EffectDuration > 0.0) {
            n = lig2.AttributeType;
            if (f6 == 0.0f) {
                f6 = gcu2.aup().q(n);
            }
            if (n <= 0) {
                dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("performEffect() DurResistanceAttributeType is invalid for skill '" + Xl.getName(gsx2.IY) + "'"));
                return;
            }
            f6 = f4 = this.a(gcu2, n, false);
            f3 = lig2.akd;
            f2 = lig2.erV;
            f = this.f(gsx2.IZ, f4, f3, f2);
            gsx2.EffectDuration *= (double)f;
            if (gsx2.EffectDuration <= 0.0) {
                if (gsx2.Cq()) {
                    this.a((ayz)gsx2, false, gsx2.TargetObjectGUID);
                }
                return;
            }
        }
        if (Xl.isDescendant(big2.getType(), arc.aSL)) {
            f = gcu2.aup().q(848);
            f4 = big2.Nt() * (1.0f + 3.0f * f) * (f6 / 100.0f);
            if (this.bw(f4)) {
                if (gsx2.Cq()) {
                    this.a((ayz)gsx2, false, gsx2.TargetObjectGUID);
                }
                return;
            }
        }
        this.a(gcu2, gsx2, big2, f5);
    }

    private void i(SFGUID sFGUID, float f) {
        cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
        cds2.cpc = 1;
        cds2.AttributeType = 400;
        cds2.dzS = f;
        this.MessageDelegator.w((SFMessageBase)cds2);
    }

    private void g(SFGUID sFGUID, SFChatConstants.ChatNotificationType chatNotificationType, hbe ... hbeArray) {
        assert (sFGUID != null);
        assert (chatNotificationType != null);
        SFGUID sFGUID2 = bvd.dO((SFGUID)sFGUID);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID2);
        heu2.a(chatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    private void b(gcu gcu2, int n) {
        assert (gcu2 != null);
        assert (n > 0);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZc);
        if (gcu2.bu() == null) {
            dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("sendSpecialEffectStartMessage() MeshObject is null for targetobject " + gcu2.getGUID()));
            if (gcu2.baX() == null) {
                dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("sendSpecialEffectStartMessage() MeshObjectInfo is null for targetobject " + gcu2.getGUID()));
                return;
            }
            if (gcu2.baX().getPosition() == null) {
                dkh.c((int)5, (String)"SFPerformAdvancedEffectFO", (String)("sendSpecialEffectStartMessage() MeshObjectInfo.Position is null for targetobject " + gcu2.getGUID()));
                return;
            }
            gmp2.TargetObjectGUID = gcu2.cp();
            gmp2.TargetPosition = gcu2.baX().getPosition();
        } else {
            gmp2.TargetObjectGUID = gcu2.bu().getGUID();
            gmp2.TargetPosition = gcu2.bu().getPosition();
        }
        gmp2.SpecialEffectType = n;
        this.MessageDelegator.w((SFMessageBase)gmp2);
    }

    private float iV(float f) {
        float f2 = 56.0f * (float)Math.exp(0.092f * f - 2.348f) / (1.0f + (float)Math.exp(0.092f * f - 2.348f));
        return f2;
    }
}


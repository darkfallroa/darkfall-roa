// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.util.SFGUID;

public class kxz
extends gyl {
    private boolean kPo = false;

    @Override
    protected void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.FIRST_TIME && sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            int n2;
            erz erz2 = this.ciq();
            dix dix2 = erz2.aHE();
            cxx[] cxxArray = erz2.aHF();
            assert (dix2 != null);
            assert (cxxArray != null);
            sn[] snArray = new sn[cxxArray.length];
            boolean bl2 = false;
            int n3 = cxxArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                cxx cxx2 = cxxArray[n2];
                if (cxx2 == null) continue;
                snArray[n2] = n2 == 0 ? this.b(dix2, cxxArray[n2]) : this.a(dix2, cxxArray[n2]);
                if (snArray[n2] == null) continue;
                bl2 = true;
            }
            erz2.aHG();
            if (bl2 && (n2 = (int)(this.a(dix2.esB, snArray, cxxArray) ? 1 : 0)) != 0) {
                dkh.c(5, "SFEnchantingSkill", "doPerform() Duplicate enchantment found and removed.");
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_DUPLICATE_ENCHANTMENT_FOUND);
                n3 = 0;
                int n4 = snArray.length;
                for (int i2 = 0; i2 < n4; ++i2) {
                    if (snArray[i2] == null) continue;
                    n3 = 1;
                }
                if (n3 == 0) {
                    bl2 = false;
                }
            }
            if (bl2) {
                SFGUID sFGUID = this.HM.bWI().eR().rK().getGUID();
                SFGUID sFGUID2 = this.HM.bWI().eR().rK().ccW().ape().getGUID();
                if (snArray[0] != null) {
                    fmy fmy2 = (fmy)hsj.bwd().get(dix2.esB.getResourceName());
                    if (fmy2 == null) {
                        dkh.c(5, "SFEnchantingSkill", "doPerform() Could not find weaponpropertyinfo for '" + dix2.esB.getResourceName() + "'");
                        assert (false);
                        return;
                    }
                    float f2 = snArray[0].Oa;
                    float f3 = this.G(f2, fmy2.ghU);
                    dvo dvo2 = dix2.esC;
                    dix2.esC = null;
                    this.a(sFGUID, sFGUID2, dvo2.Mb, dvo2.ahZ, snArray, f3);
                } else {
                    this.a(sFGUID, sFGUID2, dix2.esC.Mb, null, snArray, 0.0f);
                }
                this.aOK();
                this.aOL();
            } else {
                beo beo2;
                this.cnZ();
                if (this.HM.bWI() instanceof beo && (beo2 = (beo)this.HM.bWI()).Kv().c(SFSessionConstants$SessionTypes.SESSION_ENCHANTING) == null) {
                    this.kPo = true;
                }
            }
        }
    }

    @Override
    protected void ce() {
        super.ce();
        if (this.kPo) {
            this.kPo = false;
            gxu gxu2 = (gxu)this.HM.bWI().eR().rK();
            gxu2.blx();
        }
    }

    private sn a(dix dix2, cxx cxx2) {
        float f2;
        assert (dix2 != null);
        assert (cxx2 != null);
        int n2 = cxx2.alG();
        if (dix2.esB.jr(n2)) {
            this.a(cxx2, false);
            return null;
        }
        SFRecipeEnchantment sFRecipeEnchantment = cxx2.mP(dix2.esB.br());
        if (sFRecipeEnchantment == null) {
            this.a(cxx2, false);
            return null;
        }
        hek hek2 = (hek)hsj.bvR().get(sFRecipeEnchantment.EnchantmentType);
        if (hek2 == null) {
            dkh.c(5, "SFEnchantingSkill", "checkEnchantmentSlotGroup() EnchantmentInfo with Type=" + sFRecipeEnchantment.EnchantmentType + " was not found.");
            return null;
        }
        float f3 = cxx2.alH();
        float f4 = this.F(f3, f2 = hek2.getEnchantmentMagnitude());
        if (f4 > 100.0f) {
            dkh.c(5, "SFEnchantingSkill", "checkEnchantmentSlotGroup() EnchantmentStrength is too large.");
            return null;
        }
        if (f4 <= 0.0f) {
            dkh.c(5, "SFEnchantingSkill", "checkEnchantmentSlotGroup() EnchantmentStrength is too small.");
            return null;
        }
        sn sn2 = new sn();
        sn2.NZ = sFRecipeEnchantment.Type;
        sn2.Q = f4;
        sn2.Oa = f3;
        return sn2;
    }

    private boolean a(buk buk2, sn[] snArray, cxx[] cxxArray) {
        assert (buk2 != null);
        assert (snArray != null);
        assert (cxxArray != null);
        sn sn2 = snArray[1];
        sn sn3 = snArray[2];
        if (sn2 != null && sn3 != null) {
            SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)hsj.bvP().get(sn2.NZ);
            SFRecipeEnchantment sFRecipeEnchantment2 = (SFRecipeEnchantment)hsj.bvP().get(sn3.NZ);
            if (sFRecipeEnchantment.EnchantmentType != sFRecipeEnchantment2.EnchantmentType) {
                this.a(cxxArray[1], true);
                this.a(cxxArray[2], true);
                return false;
            }
            snArray[2] = null;
            this.a(cxxArray[1], true);
            this.a(cxxArray[2], false);
            return true;
        }
        if (sn2 != null) {
            bee bee2 = (bee)buk2.js(1584);
            if (bee2 == null) {
                this.a(cxxArray[1], true);
                return false;
            }
            SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)hsj.bvP().get(sn2.NZ);
            if (bee2.getEnchantmentInfo().Type != sFRecipeEnchantment.EnchantmentType) {
                this.a(cxxArray[1], true);
                return false;
            }
            snArray[1] = null;
            this.a(cxxArray[1], false);
            return true;
        }
        if (sn3 != null) {
            bee bee3 = (bee)buk2.js(1600);
            if (bee3 == null) {
                this.a(cxxArray[2], true);
                return false;
            }
            SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)hsj.bvP().get(sn3.NZ);
            if (bee3.getEnchantmentInfo().Type != sFRecipeEnchantment.EnchantmentType) {
                this.a(cxxArray[2], true);
                return false;
            }
            snArray[2] = null;
            this.a(cxxArray[2], false);
            return true;
        }
        return false;
    }

    private sn b(dix dix2, cxx cxx2) {
        assert (dix2 != null);
        assert (cxx2 != null);
        SFRecipeTransmutation sFRecipeTransmutation = cxx2.mQ(dix2.esB.br());
        if (sFRecipeTransmutation == null) {
            this.a(cxx2, false);
            return null;
        }
        int n2 = ResourceTree.ph(dix2.esB.br());
        if (!ResourceTree.isDescendant(sFRecipeTransmutation.TargetResourceType, n2)) {
            this.a(cxx2, false);
            return null;
        }
        float f2 = cxx2.alH();
        this.a(cxx2, true);
        sn sn2 = new sn();
        sn2.NZ = sFRecipeTransmutation.Type;
        sn2.Q = 0.0f;
        sn2.Oa = f2;
        return sn2;
    }

    private float F(float f2, float f3) {
        float f4 = this.HM.bWI().aup().q(240);
        float f5 = arc.fp(1);
        float f6 = lbh.ckg().nextFloat();
        float f7 = (1.2f * f2 + 10.0f * f6 * (f4 - f5) / (100.0f - f5)) * f3 / 85.0f;
        return f7;
    }

    private float G(float f2, float f3) {
        float f4 = this.HM.bWI().aup().q(240);
        float f5 = arc.fp(1);
        float f6 = 80.0f;
        float f7 = 42.0f * (f2 - 15.0f) / 60.0f + 10.0f * (f4 - f5) / (100.0f - f5) + 48.0f * f3 / f6;
        return f7;
    }

    private void a(cxx cxx2, boolean bl2) {
        assert (cxx2 != null);
        float f2 = this.cdw();
        gxu gxu2 = (gxu)this.HM.bWI().eR().rK();
        dix[] dixArray = cxx2.egt;
        int n2 = dixArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            float f3;
            float f4;
            if (!bl2 && !this.bw(f4 = 0.8f - (f3 = dixArray[i2].aqj()) / 10.0f - 0.2f * f2 / 100.0f)) continue;
            int n3 = dixArray[i2].esz.sb;
            gxu2.a(dixArray[i2].esB.getGUID(), dixArray[i2].esC.ahZ, n3);
        }
    }

    private erz ciq() {
        assert (this.dMO != null);
        int n2 = this.dMO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(this.dMO[i2] instanceof erz)) continue;
            return (erz)this.dMO[i2];
        }
        dkh.c(5, "SFEnchantingSkill", "getEnchantingIngredientConstraint() Could not find a constraint for skill '" + this.getName() + "'");
        return null;
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, ajo ajo2, sn[] snArray, float f2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        assert (snArray != null);
        assert (f2 >= 0.0f);
        ArrayList arrayList = kvs.Il(3);
        int n2 = snArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (snArray[i2] == null) continue;
            snArray[i2].dG = i2;
            arrayList.add(snArray[i2]);
        }
        String string = ((beo)this.HM.bWI()).Kw().kQ();
        ggj ggj2 = (ggj)this.MessageDelegator.a(9228, this.GUID, this.MessageDelegator.getGUID());
        ggj2.bt = this.getFunctionType();
        ggj2.SourceObjectGUID = this.HM.bWI().getGUID();
        ggj2.TargetObjectGUID = sFGUID3;
        ggj2.IW = ggj2.SourceObjectGUID;
        ggj2.NG = this.HM.bWI().br();
        ggj2.IY = this.SkillType;
        ggj2.cV = string;
        ggj2.glf = this.HM.bWI().br();
        ggj2.aCl = this.HM.bWI().bu().getPosition();
        ggj2.aNO = sFGUID;
        ggj2.hjR = sFGUID2;
        ggj2.Mb = sFGUID3;
        ggj2.ahZ = ajo2;
        ggj2.hjS = arrayList.toArray(new sn[arrayList.size()]);
        ggj2.hjT = f2;
        this.MessageDelegator.w(ggj2);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class dke
extends SFDurationSkillServer {
    private boolean xhu = false;
    private List xhv = null;
    private boolean xhw = false;

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.FIRST_TIME && sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            try {
                azl azl2;
                int n;
                int n2 = this.vul.xeq + 1;
                this.xhv = ner.dwb(6);
                this.xhw = false;
                axx axx2 = this.iwh();
                ccw ccw2 = axx2.cfh();
                ccx[] ccxArray = axx2.cfi();
                if (ccw2 == null || ccw2.ohr == null || ccxArray == null) {
                    nhv.aav(5, "SFEnchantingSkill", "doPerform() ItemSlot empty (base item gone mid-cast) - aborting.");
                    this.imi();
                    return;
                }
                if (!SFResourceConstants.bri(ccw2.ohr.getResourceType())) {
                    nhv.aav(5, "SFEnchantingSkill", "doPerform() Non-gem in ItemSlot - gems-only enchanting");
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTING_NOT_ALLOWED);
                    this.imi();
                    return;
                }
                int n3 = 0;
                int n4 = ccxArray.length;
                for (int i = 0; i < n4; ++i) {
                    if (ccxArray[i] == null || !ccxArray[i].fma()) continue;
                    ++n3;
                }
                if (n3 > 1) {
                    nhv.aav(5, "SFEnchantingSkill", "doPerform() More than one slot group active - one effect per session");
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTING_NOT_ALLOWED);
                    this.imi();
                    return;
                }
                if (n2 > 1 && !this.aaa(ccw2, ccxArray, n2)) {
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INGREDIENT_NOT_FOUND);
                    this.imi();
                    return;
                }
                azo[] azoArray = new azo[ccxArray.length];
                n4 = 0;
                int n5 = ccxArray.length;
                for (n = 0; n < n5; ++n) {
                    ccx ccx2 = ccxArray[n];
                    if (ccx2 == null) continue;
                    azoArray[n] = n == 0 ? this.aab(ccw2, ccxArray[n]) : this.aaa(ccw2, ccxArray[n]);
                    if (azoArray[n] == null) continue;
                    n4 = 1;
                }
                if (n4 != 0 && !this.aaa(ccw2, ccxArray, azoArray, n2)) {
                    nhv.aav(5, "SFEnchantingSkill", "doPerform() Aborting enchant - not every material is consumable (stale lock / insufficient qty); no free enchant.");
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INGREDIENT_NOT_FOUND);
                    this.imi();
                    return;
                }
                if (n4 != 0 && SFResourceConstants.bri(ccw2.ohr.getResourceType()) && ((azl2 = (azl)SFEnchantmentConstants.chi().get(ccw2.ohr.getResourceType())) == null || azl2.chg() <= 0)) {
                    nhv.aav(5, "SFEnchantingSkill", "doPerform() No enchantable-gem mapping/target for source RT=" + ccw2.ohr.getResourceType() + " - aborting before consume.");
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTING_NOT_ALLOWED);
                    this.imi();
                    return;
                }
                axx2.cfk();
                this.aez(SFResourceConstants.ukv, axx2.cfj());
                if (n4 != 0 && (n = (int)(this.aaa(ccw2.ohr, azoArray, ccxArray) ? 1 : 0)) != 0) {
                    nhv.aav(5, "SFEnchantingSkill", "doPerform() Duplicate enchantment found and removed.");
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_DUPLICATE_ENCHANTMENT_FOUND);
                    n5 = 0;
                    int n6 = azoArray.length;
                    for (int i = 0; i < n6; ++i) {
                        if (azoArray[i] == null) continue;
                        n5 = 1;
                    }
                    if (n5 == 0) {
                        n4 = 0;
                    }
                }
                if (n4 != 0) {
                    int n7;
                    SFGUID sFGUID = this.rcs.isy().hag().fgb().getGUID();
                    SFGUID sFGUID2 = this.rcs.isy().hag().fgb().fmi().frc().getGUID();
                    if (SFResourceConstants.bri(ccw2.ohr.getResourceType())) {
                        int n8 = ccw2.ohr.getResourceType();
                        SFGUID sFGUID3 = ccw2.ohr.getGUID();
                        cec cec2 = (cec)this.rcs.isy().hag().fgb();
                        if (azoArray[0] != null) {
                            this.aaa(ccxArray[0], true);
                        }
                        if (n2 == 1) {
                            ccw2.ohs = null;
                            this.aaa(sFGUID, sFGUID2, sFGUID3, null, azoArray, 0.0f, n8, true);
                        } else {
                            this.aaa(cec2, sFGUID3, n2);
                            this.aez(n8, n2);
                            this.aaa(sFGUID, sFGUID2, sFGUID3, null, azoArray, 0.0f, n8);
                        }
                    } else if (azoArray[0] != null) {
                        dex dex2 = (dex)SFGamelogicInfo.scr().get(ccw2.ohr.getResourceName());
                        if (dex2 == null) {
                            nhv.aav(5, "SFEnchantingSkill", "doPerform() Could not find weaponpropertyinfo for '" + ccw2.ohr.getResourceName() + "'");
                            assert (false);
                            return;
                        }
                        float f = azoArray[0].hgz;
                        float f2 = this.abb(f, SFEnchantmentConstants.aaj(ccw2.ohr.getResourceType(), ccw2.ohr.fnm(), dex2.vkr));
                        cel cel2 = ccw2.ohs;
                        ccw2.ohs = null;
                        this.aaa(ccxArray[0], true);
                        this.aaa(sFGUID, sFGUID2, cel2.orc, cel2.ord, azoArray, f2);
                    } else {
                        this.aaa(sFGUID, sFGUID2, ccw2.ohs.orc, null, azoArray, 0.0f);
                    }
                    float f = 0.0f;
                    int n9 = azoArray.length;
                    for (n7 = 0; n7 < n9; ++n7) {
                        if (azoArray[n7] == null) continue;
                        f += azoArray[n7].hgz;
                    }
                    for (n7 = 0; n7 < n2; ++n7) {
                        this.amu(f);
                    }
                    this.iuk();
                    this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_SUCCESSFUL_ENCHANT, new nly(String.format("%1.1f", Float.valueOf(f / 15.0f)) + "x"));
                    if (this.rcs.isy() instanceof cux && SFResourceConstants.bri(ccw2.ohr.getResourceType())) {
                        qkj.aaa(((cux)this.rcs.isy()).bes(), azoArray, ccw2.ohr.getResourceType());
                    }
                } else {
                    cux cux2;
                    this.imi();
                    if (this.rcs.isy() instanceof cux && (cux2 = (cux)this.rcs.isy()).hgr().aab(SFSessionConstants$SessionTypes.SESSION_ENCHANTING) == null) {
                        this.xhu = true;
                    }
                }
            }
            catch (Throwable throwable) {
                nhv.aav(5, "SFEnchantingSkill", "doPerform() Aborting enchant/transmute on unexpected error: " + String.valueOf(throwable));
                StackTraceElement[] stackTraceElementArray = throwable.getStackTrace();
                int n = stackTraceElementArray.length;
                for (int i = 0; i < n && i < 15; ++i) {
                    nhv.aav(5, "SFEnchantingSkill", "    at " + String.valueOf(stackTraceElementArray[i]));
                }
                if (!this.xhw) {
                    this.iwi();
                }
                this.imi();
            }
        }
    }

    public final float amu(float f) {
        assert (this.rcs != null);
        assert (this.rcs instanceof djf);
        return this.imh().aaa((dhf)this, f);
    }

    @Override
    public void imm() {
        super.imm();
        if (this.xhu) {
            this.xhu = false;
            cec cec2 = (cec)this.rcs.isy().hag().fgb();
            cec2.fqk();
        }
    }

    private azo aaa(ccw ccw2, ccx ccx2) {
        float f;
        assert (ccw2 != null);
        assert (ccx2 != null);
        int n = ccx2.fmb();
        if (ccw2.ohr.acw(n)) {
            this.aaa(ccx2, false);
            return null;
        }
        SFRecipeEnchantment sFRecipeEnchantment = ccx2.bbm(ccw2.ohr.getResourceType());
        if (sFRecipeEnchantment == null) {
            this.aaa(ccx2, false);
            return null;
        }
        int n2 = ccw2.ohr.getResourceType();
        for (ccw ccw3 : ccx2.ohu) {
            if (ccw3.ohr == null || !SFEnchantmentConstants.aab(ccw3.ohp.hha) || SFEnchantmentConstants.abp(n2, ccw3.ohr.getResourceType())) continue;
            nhv.aav(5, "SFEnchantingSkill", "checkEnchantmentSlotGroup() Material '" + ccw3.ohr.getResourceName() + "' exceeds the gem's quality tier - rejecting.");
            this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTING_NOT_ALLOWED);
            return null;
        }
        azm azm2 = (azm)SFGamelogicInfo.scf().get(sFRecipeEnchantment.EnchantmentType);
        if (azm2 == null) {
            nhv.aav(5, "SFEnchantingSkill", "checkEnchantmentSlotGroup() EnchantmentInfo with Type=" + sFRecipeEnchantment.EnchantmentType + " was not found.");
            return null;
        }
        float f2 = ccx2.fmc();
        float f3 = this.aba(f2, f = azm2.getEnchantmentMagnitude());
        if (f3 > 100.0f) {
            nhv.aav(5, "SFEnchantingSkill", "checkEnchantmentSlotGroup() EnchantmentStrength is too large.");
            return null;
        }
        if (f3 <= 0.0f) {
            nhv.aav(5, "SFEnchantingSkill", "checkEnchantmentSlotGroup() EnchantmentStrength is too small.");
            return null;
        }
        azo azo2 = new azo();
        azo2.hgy = sFRecipeEnchantment.Type;
        azo2.cxh = f3;
        azo2.hgz = f2;
        return azo2;
    }

    private boolean aaa(cdi cdi2, azo[] azoArray, ccx[] ccxArray) {
        assert (cdi2 != null);
        assert (azoArray != null);
        assert (ccxArray != null);
        azo azo2 = azoArray[1];
        azo azo3 = azoArray[2];
        if (azo2 != null && azo3 != null) {
            SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)SFGamelogicInfo.scd().get(azo2.hgy);
            SFRecipeEnchantment sFRecipeEnchantment2 = (SFRecipeEnchantment)SFGamelogicInfo.scd().get(azo3.hgy);
            if (sFRecipeEnchantment.EnchantmentType != sFRecipeEnchantment2.EnchantmentType) {
                this.aaa(ccxArray[1], true);
                this.aaa(ccxArray[2], true);
                return false;
            }
            azoArray[2] = null;
            this.aaa(ccxArray[1], true);
            this.aaa(ccxArray[2], false);
            return true;
        }
        if (azo2 != null) {
            aft aft2 = (aft)cdi2.acx(1584);
            if (aft2 == null) {
                this.aaa(ccxArray[1], true);
                return false;
            }
            SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)SFGamelogicInfo.scd().get(azo2.hgy);
            if (aft2.getEnchantmentInfo().Type != sFRecipeEnchantment.EnchantmentType) {
                this.aaa(ccxArray[1], true);
                return false;
            }
            azoArray[1] = null;
            this.aaa(ccxArray[1], false);
            return true;
        }
        if (azo3 != null) {
            aft aft3 = (aft)cdi2.acx(1600);
            if (aft3 == null) {
                this.aaa(ccxArray[2], true);
                return false;
            }
            SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)SFGamelogicInfo.scd().get(azo3.hgy);
            if (aft3.getEnchantmentInfo().Type != sFRecipeEnchantment.EnchantmentType) {
                this.aaa(ccxArray[2], true);
                return false;
            }
            azoArray[2] = null;
            this.aaa(ccxArray[2], false);
            return true;
        }
        return false;
    }

    private azo aab(ccw ccw2, ccx ccx2) {
        assert (ccw2 != null);
        assert (ccx2 != null);
        SFRecipeTransmutation sFRecipeTransmutation = ccx2.bbn(ccw2.ohr.getResourceType());
        if (sFRecipeTransmutation == null) {
            this.aaa(ccx2, false);
            return null;
        }
        int n = ResourceTree.dxi(ccw2.ohr.getResourceType());
        if (!SFResourceConstants.bri(ccw2.ohr.getResourceType()) && !ResourceTree.adz(sFRecipeTransmutation.TargetResourceType, n)) {
            this.aaa(ccx2, false);
            return null;
        }
        float f = ccx2.fmc();
        azo azo2 = new azo();
        azo2.hgy = sFRecipeTransmutation.Type;
        azo2.cxh = 0.0f;
        azo2.hgz = f;
        return azo2;
    }

    private float aba(float f, float f2) {
        float f3 = SFSkillConstants.bxk(1);
        float f4 = (1.2f * f + 5.0f * (100.0f - f3) / (100.0f - f3)) * f2 / 85.0f;
        return f4;
    }

    private float abb(float f, float f2) {
        float f3 = SFSkillConstants.bxk(1);
        float f4 = 80.0f;
        float f5 = 42.0f * (f - 15.0f) / 60.0f + 10.0f * (100.0f - f3) / (100.0f - f3) + 48.0f * f2 / f4;
        return f5;
    }

    private void aaa(ccx ccx2, boolean bl) {
        assert (ccx2 != null);
        float f = this.ioo();
        cec cec2 = (cec)this.rcs.isy().hag().fgb();
        int n = this.vul.xeq + 1;
        ccw[] ccwArray = ccx2.ohu;
        int n2 = ccwArray.length;
        for (int i = 0; i < n2; ++i) {
            float f2;
            float f3;
            if (ccwArray[i] == null || ccwArray[i].ohr == null || !bl && !this.akx(f3 = 0.8f - (f2 = ccwArray[i].flz()) / 10.0f - 0.2f * f / 100.0f)) continue;
            int n3 = ccwArray[i].ohp.hhb * (bl ? n : 1);
            int n4 = ccwArray[i].ohr.getResourceType();
            this.aaa(cec2, ccwArray[i].ohr.getGUID(), n3);
            if (!bl) continue;
            this.aez(n4, n3);
        }
    }

    private void aaa(cec cec2, SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            return;
        }
        ngg ngg2 = cec2.fmj().asp(sFGUID);
        if (ngg2 != null) {
            cec2.aaa(sFGUID, ngg2, n);
        } else {
            cec2.abk(sFGUID, n);
        }
    }

    private void aez(int n, int n2) {
        if (this.xhv != null && n > 0 && n2 > 0) {
            this.xhv.add(new int[]{n, n2});
        }
    }

    private boolean aaa(ccw ccw2, ccx[] ccxArray, int n) {
        if (ccw2.ohr == null || ccw2.ohr.byd() < n) {
            return false;
        }
        for (ccx ccx2 : ccxArray) {
            if (ccx2 == null || !ccx2.fma()) continue;
            for (ccw ccw3 : ccx2.ohu) {
                if (ccw3.ohr == null || ccw3.ohr.byd() >= ccw3.ohp.hhb * n) continue;
                return false;
            }
        }
        return true;
    }

    private boolean aaa(ccw ccw2, ccx[] ccxArray, azo[] azoArray, int n) {
        if (ccw2.ohr != null && SFResourceConstants.bri(ccw2.ohr.getResourceType()) && ccw2.ohr.byd() < n) {
            return false;
        }
        int n2 = ccxArray.length;
        for (int i = 0; i < n2; ++i) {
            if (ccxArray[i] == null || azoArray[i] == null) continue;
            for (ccw ccw3 : ccxArray[i].ohu) {
                if (ccw3 == null || ccw3.ohr == null || ccw3.ohr.byd() >= ccw3.ohp.hhb * n) continue;
                return false;
            }
        }
        return true;
    }

    private axx iwh() {
        assert (this.vui != null);
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.vui[i] instanceof axx)) continue;
            return (axx)this.vui[i];
        }
        nhv.aav(5, "SFEnchantingSkill", "getEnchantingIngredientConstraint() Could not find a constraint for skill '" + this.ioq() + "'");
        return null;
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, ngg ngg2, azo[] azoArray, float f) {
        this.aaa(sFGUID, sFGUID2, sFGUID3, ngg2, azoArray, f, 0);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, ngg ngg2, azo[] azoArray, float f, int n) {
        this.aaa(sFGUID, sFGUID2, sFGUID3, ngg2, azoArray, f, n, false);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, ngg ngg2, azo[] azoArray, float f, int n, boolean bl) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        assert (azoArray != null);
        assert (f >= 0.0f);
        ArrayList arrayList = ner.dwb(3);
        int n2 = azoArray.length;
        for (int i = 0; i < n2; ++i) {
            if (azoArray[i] == null) continue;
            azoArray[i].edw = i;
            arrayList.add(azoArray[i]);
        }
        String string = ((cux)this.rcs.isy()).bes().awb();
        fnq fnq2 = (fnq)this.MessageDelegator.aap(9228, this.GUID, this.MessageDelegator.getGUID());
        fnq2.hig = this.ilv();
        fnq2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnq2.TargetObjectGUID = sFGUID3;
        fnq2.hjk = fnq2.SourceObjectGUID;
        fnq2.hjl = this.rcs.isy().getResourceType();
        fnq2.hjm = this.SkillType;
        fnq2.dqb = string;
        fnq2.pyg = this.rcs.isy().getResourceType();
        fnq2.mvz = this.rcs.isy().gdz().gav();
        fnq2.odg = sFGUID;
        fnq2.ahup = sFGUID2;
        fnq2.ili = sFGUID3;
        fnq2.ord = ngg2;
        fnq2.nmi = arrayList.toArray(new azo[arrayList.size()]);
        fnq2.ahuq = f;
        fnq2.gjm = this.vul.xeq + 1;
        fnq2.ahur = n;
        fnq2.ahuv = bl;
        this.aaa(fnq2);
        this.xhw = true;
        this.MessageDelegator.abd(fnq2);
    }

    private void aaa(fnq fnq2) {
        if (this.xhv == null || this.xhv.isEmpty()) {
            return;
        }
        int n = this.xhv.size();
        int[] nArray = new int[n];
        int[] nArray2 = new int[n];
        for (int i = 0; i < n; ++i) {
            int[] nArray3 = (int[])this.xhv.get(i);
            nArray[i] = nArray3[0];
            nArray2[i] = nArray3[1];
        }
        fnq2.ahus = nArray;
        fnq2.ahut = nArray2;
    }

    private void iwi() {
        try {
            if (this.xhv == null || this.xhv.isEmpty()) {
                return;
            }
            cec cec2 = (cec)this.rcs.isy().hag().fgb();
            if (cec2 == null) {
                return;
            }
            fnq fnq2 = (fnq)this.MessageDelegator.aap(9228, this.GUID, this.MessageDelegator.getGUID());
            fnq2.hig = this.ilv();
            fnq2.hjk = fnq2.SourceObjectGUID = this.rcs.isy().getGUID();
            fnq2.pyg = this.rcs.isy().getResourceType();
            fnq2.odg = cec2.getGUID();
            fnq2.ahuu = true;
            this.aaa(fnq2);
            this.MessageDelegator.abd(fnq2);
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFEnchantingSkill", "dispatchRefund() Failed to dispatch refund: " + String.valueOf(throwable));
        }
    }
}


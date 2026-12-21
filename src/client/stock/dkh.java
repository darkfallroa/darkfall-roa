// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class dkh
extends SFDurationSkillServer {
    private static final int xii = 2;
    private static final int xij = 4;
    private Map xik = ner.rzk();
    private cdi xil = null;
    private cdi xim = null;
    private SFPhysicalObject xin = null;
    private aft xio = null;
    private float xip = 0.0f;
    private cdx ohm = null;
    private ngg xiq = null;
    private ngg xir = null;
    private cdi xis = null;
    private boolean eul = false;
    private boolean xit = false;
    private boolean xia = false;
    private boolean corp = false;

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.FIRST_TIME && sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            if (this.vul.xok == null) {
                this.ius();
                return;
            }
            if (this.vul.TargetObjectGUID == null) {
                this.ius();
                return;
            }
            this.ohm = (cdx)this.rcs.isy().hag().fgb();
            if (this.ohm == null) {
                this.ius();
                return;
            }
            this.xil = this.ohm.ase(this.vul.xok);
            if (this.xil == null) {
                this.ius();
                return;
            }
            this.xim = this.ohm.ase(this.vul.TargetObjectGUID);
            if (this.xim == null) {
                this.ius();
                return;
            }
            if (!SFResourceConstants.brh(this.xim.getResourceType())) {
                nhv.aav(3, "SFSlotGemSkill", "doPerform() Refused: '" + this.xim.getResourceName() + "' cannot hold an enchantment (item " + String.valueOf(this.xim.getGUID()) + ", owner " + String.valueOf(this.rcs.isy().getGUID()) + ").");
                this.ius();
                return;
            }
            this.xiq = this.ohm.fmj().aax(this.xil.getGUID(), true);
            this.xir = this.ohm.fmj().aax(this.xim.getGUID(), true);
            if (this.xiq == null || this.xir == null) {
                this.ius();
                return;
            }
            boolean bl = false;
            int[] nArray = new int[]{1600, 1584, 1616, 1483, 1468, 1451};
            aft aft2 = null;
            for (int n : nArray) {
                afm afm2 = this.xil.acx(n);
                if (afm2 == null) continue;
                aft2 = (aft)afm2;
                bl = true;
                break;
            }
            this.xio = aft2;
            if (bl) {
                Object object = this.xil.adb(11040);
                if (object == null) {
                    this.imi();
                    return;
                }
                float f = ((afu)object).aom() * 5.0f * 3.0f;
                if (aft2.getType() == 1616) {
                    int n;
                    dex dex2 = (dex)SFGamelogicInfo.scr().get(this.xim.getResourceName());
                    if (dex2 == null) {
                        nhv.aav(5, "SFEnchantingSkill", "doPerform() Could not find weaponpropertyinfo for " + this.xim.getResourceName());
                        this.imi();
                        return;
                    }
                    if (this.xim.acx(1616) != null || SFResourceConstants.buf(this.xim.getResourceType())) {
                        nhv.aav(3, "SFSlotGemSkill", "doPerform() Refused: '" + this.xim.getResourceName() + "' is already transmuted or a starter weapon (item " + String.valueOf(this.xim.getGUID()) + ").");
                        this.imi();
                        return;
                    }
                    n = dkh.aan(this.xil, this.xim.getResourceType());
                    if (n <= 0) {
                        nhv.aav(3, "SFSlotGemSkill", "doPerform() Refused: the transmute gem has no result for '" + this.xim.getResourceName() + "' (item " + String.valueOf(this.xim.getGUID()) + ").");
                        this.imi();
                        return;
                    }
                    this.xip = this.abb(f, SFEnchantmentConstants.aaj(this.xim.getResourceType(), this.xim.fnm(), dex2.vkr));
                    this.aaa(this.ohm.getGUID(), this.vul.TargetObjectGUID, this.xir, aft2, this.xip, n, f);
                } else {
                    if (!this.iwp()) {
                        this.imi();
                        return;
                    }
                    this.ohm.fmj().aaa(this.vul.TargetObjectGUID, this.xir);
                    this.aaa(this.ohm.getGUID(), this.vul.TargetObjectGUID, null, aft2, 0.0f, -1, f);
                }
            } else {
                this.imi();
                return;
            }
            this.xit = true;
            this.aaa(this.ohm.getGUID(), this.xil.getGUID(), this.xiq, 2);
        }
    }

    private static int aan(cdi cdi2, int n) {
        int n2;
        SFRecipeTransmutation sFRecipeTransmutation;
        agi agi2 = cdi2.adl(11072);
        SFRecipeTransmutation sFRecipeTransmutation2 = sFRecipeTransmutation = agi2 != null ? SFRecipeTransmutation.getGemRecipe(agi2.aqc()) : null;
        if (sFRecipeTransmutation != null) {
            return sFRecipeTransmutation.getGemTarget(n);
        }
        afx afx2 = cdi2.adi(11056);
        int n3 = n2 = afx2 != null ? afx2.aop() : 0;
        if (n2 <= 0 || !SFGamelogicInfo.sby().dxh(n2)) {
            return 0;
        }
        int n4 = SFGamelogicInfo.sby().dxi(n);
        return SFGamelogicInfo.sby().adz(n2, n4) ? n2 : 0;
    }

    private boolean iwp() {
        SFEnchantmentConstants$EnchantmentType[] sFEnchantmentConstants$EnchantmentTypeArray;
        if (this.xio == null) {
            return false;
        }
        boolean bl = false;
        int[] nArray = new int[]{1600, 1584, 1451, 1468};
        for (int i = 0; i < nArray.length; ++i) {
            afm afm2 = this.xim.acx(nArray[i]);
            if (afm2 == null) continue;
            aft aft2 = (aft)afm2;
            if (aft2.aoc() == this.xio.aoc()) {
                return false;
            }
            if (aft2.getType() != this.xio.getType()) continue;
            bl = true;
        }
        if (!bl && this.xio.getType() == 1600 && (sFEnchantmentConstants$EnchantmentTypeArray = SFEnchantmentConstants.aol(this.xim.getResourceType())).length == 1 && sFEnchantmentConstants$EnchantmentTypeArray[0].AttributeType == 1584) {
            bl = true;
        }
        if (bl) {
            switch (this.xio.getType()) {
                case 1600: {
                    this.xio.setType(1584);
                    break;
                }
                case 1584: {
                    this.xio.setType(1600);
                    break;
                }
                default: {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void imm() {
        super.imm();
        if (this.xil != null && this.xiq != null && this.ohm != null) {
            this.ohm.fmj().aaa(this.xil.getGUID(), this.xiq);
        }
        this.xio = null;
        this.xil = null;
        this.xim = null;
        this.xin = null;
        this.xis = null;
        this.xip = 0.0f;
        this.xiq = null;
        this.xir = null;
        this.ohm = null;
        this.eul = false;
        this.xit = false;
        this.xia = false;
        this.corp = false;
        this.xik.clear();
    }

    private void fen(int n) {
        aiq aiq2;
        if (n <= 0 || SFSkillConstants.wdq <= 0) {
            return;
        }
        cuu cuu2 = this.ioi().isz();
        aiq aiq3 = aiq2 = cuu2 != null ? cuu2.bes() : null;
        if (aiq2 != null) {
            aiq2.amm(SFSkillConstants.wdq, n);
        }
    }

    @Override
    public boolean aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && (this.eul || this.xit)) {
            this.xia = true;
            return true;
        }
        return super.aab(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, ngg ngg2, int n) {
        fws fws2 = (fws)this.MessageDelegator.aap(7940, this.GUID, sFGUID);
        fws2.nhn = n;
        fws2.ili = sFGUID2;
        fws2.ord = ngg2;
        fws2.aikh = true;
        fws2.aikj = false;
        fws2.aiki = false;
        this.xik.put(n, fws2);
        this.MessageDelegator.abd(fws2);
    }

    private void aaa(fwl fwl2) {
        if (fwl2.rjq == 2) {
            fws fws2 = (fws)this.xik.remove(fwl2.hqo());
            if (fws2 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleInventoryOperationReceiptMessage() Received a receipt for a delete operation non asked");
                this.ius();
                return;
            }
            if (fwl2.agf) {
                // empty if block
            }
            if (fwl2.agf && fws2.nhn == 2) {
                this.corp = true;
            }
            if (this.xik.isEmpty()) {
                if (this.xin != null) {
                    this.MessageDelegator.aaa(this.xin);
                    this.ohm.abg(this.xis);
                }
                this.xit = false;
                int n = this.corp && this.xim != null ? this.xim.getResourceType() : -1;
                this.iuk();
                this.fen(n);
                if (this.xia) {
                    this.inh();
                }
            }
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
        }
    }

    private float abb(float f, float f2) {
        float f3 = this.rcs.isy().gvx().adf(240);
        float f4 = SFSkillConstants.bxk(1);
        float f5 = 80.0f;
        float f6 = 42.0f * (f - 15.0f) / 60.0f + 10.0f * (f3 - f4) / (100.0f - f4) + 48.0f * f2 / f5;
        return f6;
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, ngg ngg2, aft aft2, float f, int n, float f2) {
        fom fom2 = (fom)this.MessageDelegator.aap(9256, this.GUID, this.MessageDelegator.getGUID());
        fom2.hig = this.ilv();
        fom2.ahwj = this.ioi().isz().bes().awb();
        fom2.SourceObjectGUID = this.ioi().isy().getGUID();
        fom2.TargetObjectGUID = sFGUID2;
        fom2.hjk = fom2.SourceObjectGUID;
        fom2.ahwe = this.ioi().isy().getResourceType();
        fom2.afsi = this.ioi().isy().gdz().gaw();
        fom2.ahwg = sFGUID;
        fom2.ewp = sFGUID;
        fom2.ahwk = sFGUID2;
        fom2.ahwl = ngg2;
        fom2.ahwm = aft2;
        fom2.nnf = f;
        fom2.ahwn = n;
        fom2.ahwo = f2;
        this.MessageDelegator.abd(fom2);
    }
}


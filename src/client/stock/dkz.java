// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.Format;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dkz
extends djq {
    private static final float corv = 120.0f;
    private static final float corw = 110.0f;
    private cdi xkk = null;
    private ngg ord = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void imp() {
        assert (!this.vwm);
        assert (this.vul.TargetObjectGUID != null);
        SFGUID sFGUID = this.vul.TargetObjectGUID;
        this.xkk = this.rcs.isy().haj().ase(this.vul.TargetObjectGUID);
        if (this.xkk == null) {
            nhv.aav(5, "SFConsumeSkill", "doAction() Could not find item " + String.valueOf(this.vul.TargetObjectGUID));
            this.imi();
            return;
        }
        this.ord = this.rcs.isy().hag().fgb().fmj().aax(this.vul.TargetObjectGUID, true);
        if (this.ord == null) {
            this.imi();
            return;
        }
        if (SFGamelogicInfo.sby().adz(this.xkk.getResourceType(), SFResourceConstants.ukf)) {
            this.ixf();
            return;
        }
        this.aci(this.vul.TargetObjectGUID, this.xkk.getResourceType());
    }

    private void ixf() {
        boolean bl = ResourceTree.adz(this.xkk.getResourceType(), SFResourceConstants.ukf);
        boolean bl2 = this.xkk.getResourceType() == SFResourceConstants.ukg;
        dem dem2 = (dem)SFGamelogicInfo.scu().get(this.xkk.getResourceType());
        float f = this.aaa(this.xkk.getResourceType(), dem2);
        boolean bl3 = false;
        block3: for (afm afm2 : dem2.bpj()) {
            if (afm2.ane() != 2 || !SFAttributeTypes.adq(afm2.getType()) || afm2.getType() == 1104) continue;
            switch (afm2.getType()) {
                case 160: 
                case 176: 
                case 192: 
                case 208: 
                case 224: 
                case 240: {
                    Object object;
                    boolean bl4;
                    afu afu2 = this.rcs.isy().gvx().adb(afm2.getType());
                    if (afu2 == null) {
                        nhv.aav(5, "SFConsumeSkill", "handleElixirs() Could not find attribute '" + afm2.anh() + "' on the skillowner.");
                        this.imi();
                        return;
                    }
                    float f2 = afu2.aon();
                    boolean bl5 = bl4 = f2 >= f;
                    if (bl2 && bl4) continue block3;
                    if (bl && bl4) {
                        this.imi();
                        return;
                    }
                    if (bl && f >= 120.0f && f2 < 110.0f) {
                        object = new DecimalFormat("0.00");
                        ((DecimalFormat)object).setRoundingMode(RoundingMode.DOWN);
                        this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_TOO_SMALL, new nmc(afm2.anh()), new nls(110), new nmc(((Format)object).format(new BigDecimal(Float.toString(f2))).replace(',', '.')));
                        this.imi();
                        return;
                    }
                    bl3 = true;
                    object = this.aai((afu)afm2);
                    this.aab(this.rcs.isy().getGUID(), (azx)object);
                    continue block3;
                }
            }
        }
        int n = this.xkk.getResourceType();
        if (bl3 && ((cec)this.rcs.isy().hag().fgb()).aaa(this.xkk.getGUID(), this.ord, 1)) {
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.iuk();
            this.feo(n);
            return;
        }
        this.imi();
    }

    private void feo(int n) {
        if (n <= 0 || this.rcs == null || this.rcs.isy() == null) {
            return;
        }
        aiq aiq2 = this.rcs.isy().bes();
        if (aiq2 != null) {
            aiq2.aaa(this.SkillType, n, (SFVector3)null);
        }
    }

    protected final void aab(SFGUID sFGUID, azx azx2) {
        gbd gbd2 = (gbd)this.MessageDelegator.aap(5377, this.GUID, sFGUID);
        gbd2.airo = true;
        gbd2.airp = new baa[]{azx2};
        this.MessageDelegator.abd(gbd2);
    }

    private azz aai(afu afu2) {
        assert (afu2 != null);
        int n = this.aad(afu2);
        if (n <= 0) {
            nhv.aav(5, "SFConsumeDrinkFO", "createImmediateModifier() EffectType is invalid for attribute '" + afu2.anh() + "'");
            return null;
        }
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(-3.0);
        azz2.aou(2);
        azz2.aov(0);
        azz2.aiv(this.rcs.isy().getGUID());
        azz2.aox(this.rcs.isy().getResourceType());
        azz2.aoy(this.aod());
        azz2.aoz(n);
        azz2.apa(this.hjo);
        azz2.aiw(this.GUID);
        azz2.aot(afu2.getType());
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.ack(afu2.aom());
        azz2.acm(afu2.aom());
        return azz2;
    }

    private int aad(afu afu2) {
        String string = afu2.anh() + " Bonus";
        int n = SFGamelogicInfo.sbv().arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFConsumeDrinkFO", "getEffectType() Could not find effect '" + string + "'");
            assert (false);
        }
        return n;
    }

    private float aaa(int n, dem dem2) {
        float f = n == SFResourceConstants.ukg ? 75 : 100;
        afu afu2 = (afu)dem2.acx(2748);
        if (afu2 != null) {
            f = afu2.aom();
        }
        return f;
    }

    @Override
    public void imm() {
        super.imm();
        if (this.ord != null) {
            this.rcs.isy().hag().fgb().fmj().aaa(this.xkk.getGUID(), this.ord);
        }
        this.xkk = null;
        this.ord = null;
    }

    private afu[] ixg() {
        afu[] afuArray = new afu[]{(afu)this.rcs.isy().gvx().adb(160).ank(), (afu)this.rcs.isy().gvx().adb(176).ank(), (afu)this.rcs.isy().gvx().adb(192).ank(), (afu)this.rcs.isy().gvx().adb(208).ank(), (afu)this.rcs.isy().gvx().adb(224).ank(), (afu)this.rcs.isy().gvx().adb(240).ank()};
        return afuArray;
    }

    private void aaa(fnl fnl2) {
        assert (!this.vwm);
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFConsumeSkill", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (fnl2.hig != this.ilv()) {
            nhv.aav(5, "SFConsumeSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            nhv.aav(5, "SFConsumeSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + nht.dww(fnl2.hig) + "'");
            nhv.aav(5, "SFConsumeSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + nht.dww(this.ilv()) + "'");
            return;
        }
        if (fnl2.ahuc) {
            if (this.rcs == null || this.rcs.isy() == null || this.rcs.isy().hag() == null || this.xkk == null) {
                nhv.aav(5, "SFConsumeSkill", "handleFunctionCompletionResultMessage() NULL check here.");
                this.imi();
            } else {
                int n = this.xkk.getResourceType();
                this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
                this.iuk();
                ((cec)this.rcs.isy().hag().fgb()).aaa(this.xkk.getGUID(), this.ord, 1);
                this.feo(n);
            }
        } else {
            this.imi();
        }
    }

    private void aci(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        assert (n > 0);
        fnm fnm2 = (fnm)this.MessageDelegator.aap(9225, this.GUID, this.MessageDelegator.getGUID());
        fnm2.hig = this.ilv();
        fnm2.ahvp = 8;
        fnm2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnm2.TargetObjectGUID = sFGUID;
        fnm2.hjk = fnm2.SourceObjectGUID;
        fnm2.hjl = this.rcs.isy().getResourceType();
        fnm2.hjm = this.aod();
        fnm2.hjo = this.hjo;
        if (this.SkillType == SFSkillConstants.vxx) {
            fnm2.ahud = cuq.aaa((cux)this.rcs.isy(), n);
        }
        if (ResourceTree.adz(this.xkk.getResourceType(), SFResourceConstants.ukf)) {
            fnm2.ahue = this.ixg();
        }
        this.MessageDelegator.abd(fnm2);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class dll
extends djq {
    private int corx = -1;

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
        assert (this.vul.nev != null);
        assert (this.vul.nex != null);
        SFGUID sFGUID = this.vul.TargetObjectGUID;
        cdi cdi2 = this.rcs.isy().hag().ase(sFGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFUseItemSkill", "doAction() Could not find item " + String.valueOf(sFGUID));
            return;
        }
        if (this.rcs.isy().gwg() && ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.utb) && !ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.utg) && !this.efe(cdi2.getResourceType())) {
            this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_PREVENTS_SPAWNING);
            return;
        }
        this.corx = cdi2.getResourceType();
        this.ixt();
    }

    private boolean efe(int n) {
        if (!ResourceTree.adz(n, SFResourceConstants.utc)) {
            return false;
        }
        if (this.vul.nev == null) {
            return false;
        }
        return SFDarkfallConstants.ayl(SFDarkfallConfig.ajj(this.vul.nev));
    }

    private void aaa(fnl fnl2) {
        assert (!this.vwm);
        assert (this.vum == null);
        if (fnl2.hig <= 0) {
            return;
        }
        if (fnl2.hig != this.ilv()) {
            nhv.aav(5, "SFUseItemSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            nhv.aav(5, "SFUseItemSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + nht.dww(fnl2.hig) + "'");
            nhv.aav(5, "SFUseItemSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + nht.dww(this.ilv()) + "'");
            return;
        }
        if (fnl2.ahuc) {
            this.xgz();
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.iuk();
        } else {
            this.imi();
        }
    }

    private void ixt() {
        fot fot2 = (fot)this.MessageDelegator.aap(9239, this.GUID, this.MessageDelegator.getGUID());
        fot2.hig = this.ilv();
        fot2.ahvp = 40;
        fot2.TargetObjectGUID = fot2.SourceObjectGUID = this.rcs.isy().getGUID();
        fot2.hjk = fot2.SourceObjectGUID;
        fot2.hjl = this.rcs.isy().getResourceType();
        fot2.hjm = this.SkillType;
        fot2.ahws = this.vul.TargetObjectGUID;
        fot2.mvz = this.rcs.isy().gdz().gav();
        fot2.TargetPosition = this.vul.nev;
        fot2.ahwt = this.vul.nex;
        fot2.ahwp = this.rcs.isy().gwg();
        this.MessageDelegator.abd(fot2);
    }

    private void xgz() {
        if (this.corx <= 0) {
            return;
        }
        if (!ResourceTree.adz(this.corx, SFResourceConstants.utg)) {
            return;
        }
        if (this.rcs.isy().bes() == null || this.rcs.isy().gdz() == null) {
            return;
        }
        this.rcs.isy().bes().aaa(SFSkillConstants.vyg, SFResourceConstants.ucs, this.rcs.isy().gdz().gav());
    }
}


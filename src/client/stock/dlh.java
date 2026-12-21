// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dlh
extends djq {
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
        aiq aiq2 = this.rcs.isy().bes();
        if (aiq2 == null) {
            this.imi();
            return;
        }
        SFGUID sFGUID = aiq2.auz();
        if (sFGUID == null) {
            aiq2.aaa("You must be in a clan to create clan waypoints!", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            this.imi();
            return;
        }
        int n = this.ixs();
        css css2 = this.rcs.isy();
        if (css2 == null || css2.gdz() == null || css2.gdz().gau() == null) {
            this.imi();
            return;
        }
        if (this.vul == null || this.vul.nev == null || this.vul.nex == null) {
            aiq2.aaa("Could not determine camera target for clan waypoint.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            this.imi();
            return;
        }
        fod fod2 = (fod)this.MessageDelegator.aap(9258, this.GUID, this.MessageDelegator.getGUID());
        fod2.hig = this.ilv();
        fod2.ahvp = 40;
        fod2.TargetObjectGUID = fod2.SourceObjectGUID = css2.getGUID();
        fod2.hjk = css2.gdz().gau();
        fod2.hjl = css2.getResourceType();
        fod2.hjm = this.SkillType;
        fod2.ahvu = this.vul.nev;
        fod2.ahvv = this.vul.nex;
        fod2.hnr = sFGUID;
        fod2.ahvw = aiq2.getGUID();
        fod2.ahvx = n;
        this.MessageDelegator.abd(fod2);
    }

    private int ixs() {
        if (this.SkillType == SFSkillConstants.wem) {
            return 2;
        }
        if (this.SkillType == SFSkillConstants.wen) {
            return 3;
        }
        if (this.SkillType == SFSkillConstants.weo) {
            return 4;
        }
        if (this.SkillType == SFSkillConstants.wep) {
            return 5;
        }
        return 1;
    }

    private void aaa(fnl fnl2) {
        assert (!this.vwm);
        assert (this.vum == null);
        if (fnl2.hig <= 0) {
            return;
        }
        if (fnl2.hig != this.ilv()) {
            nhv.aav(5, "SFPingClanWaypointSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            nhv.aav(5, "SFPingClanWaypointSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + nht.dww(fnl2.hig) + "'");
            nhv.aav(5, "SFPingClanWaypointSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + nht.dww(this.ilv()) + "'");
            return;
        }
        if (fnl2.ahuc) {
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.iuk();
        } else {
            this.imi();
        }
    }
}


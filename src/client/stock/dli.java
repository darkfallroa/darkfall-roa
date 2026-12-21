// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dli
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
        SFGUID sFGUID = aiq2.azj();
        if (sFGUID == null) {
            aiq2.aaa("You must be in a party to create waypoints!", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            this.imi();
            return;
        }
        foe foe2 = (foe)this.MessageDelegator.aap(9255, this.GUID, this.MessageDelegator.getGUID());
        foe2.hig = this.ilv();
        foe2.ahvp = 40;
        foe2.TargetObjectGUID = foe2.SourceObjectGUID = this.rcs.isy().getGUID();
        foe2.hjk = this.rcs.isy().gdz().gau();
        foe2.hjl = this.rcs.isy().getResourceType();
        foe2.hjm = this.SkillType;
        foe2.ahvu = this.vul.nev;
        foe2.ahvv = this.vul.nex;
        foe2.ahvy = sFGUID;
        foe2.ahvw = aiq2.getGUID();
        foe2.cqug = this.SkillType == SFSkillConstants.coqb ? 1 : 0;
        this.MessageDelegator.abd(foe2);
    }

    private void aaa(fnl fnl2) {
        assert (!this.vwm);
        assert (this.vum == null);
        if (fnl2.hig <= 0) {
            return;
        }
        if (fnl2.hig != this.ilv()) {
            nhv.aav(5, "SFPingWaypointSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            nhv.aav(5, "SFPingWaypointSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + nht.dww(fnl2.hig) + "'");
            nhv.aav(5, "SFPingWaypointSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + nht.dww(this.ilv()) + "'");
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


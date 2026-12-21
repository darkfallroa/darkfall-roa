// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dla
extends djq {
    @Override
    public void aqv(boolean bl) {
        this.aab(SFActiveSkill$SkillStates.PERFORMING);
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        this.imp();
    }

    @Override
    public void imp() {
        assert (!this.vwm);
        cnw cnw2 = this.rcs.isy().hah().goy();
        if (!cnw2.dpb()) {
            nhv.aav(5, "SFFireDepthChargesSkill", "doAction() SkillOwner is not attached.");
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.imi();
            return;
        }
        cud cud2 = (cud)this.rcs.isy().hap();
        if (!cud2.hdq()) {
            nhv.aav(5, "SFFireDepthChargesSkill", "doAction() SkillOwner is not attached to a boat.");
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.imi();
            return;
        }
        SFGUID sFGUID = cud2.hdp();
        if (sFGUID == null) {
            nhv.aav(5, "SFFireDepthChargesSkill", "doAction() ExternalObjectGUID is null.");
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.imi();
            return;
        }
        this.bbp(sFGUID);
    }

    private void bbp(SFGUID sFGUID) {
        if (sFGUID == null) {
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.imi();
            assert (false);
            return;
        }
        eqd eqd2 = (eqd)this.MessageDelegator.aap(3080, this.GUID, sFGUID);
        eqd2.dbz = this.imh().isz().bes().getGUID();
        this.MessageDelegator.abd(eqd2);
    }

    private void aaa(eqc eqc2) {
        if (eqc2.agf) {
            this.imq();
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.iuk();
            return;
        }
        switch (eqc2.ago) {
            case 2: {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_DEPTH_CHARGER_COOLING_DOWN);
                break;
            }
            case 3: {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_DEPTH_CHARGER_LOCKED);
                break;
            }
            case 0: {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_INVALID_STATE);
                break;
            }
            case 1: {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_NO_DEPTH_CHARGER_DEPLOYED);
            }
        }
        this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, false);
        this.imi();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 3081: {
                this.aaa((eqc)sFMessageBase);
            }
        }
    }
}


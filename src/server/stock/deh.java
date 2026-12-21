// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class deh
extends fgx {
    @Override
    protected void fc(boolean bl2) {
        this.c(SFActiveSkill$SkillStates.PERFORMING);
        this.b(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        this.Ne();
    }

    @Override
    protected void Ne() {
        assert (!this.iGL);
        keb keb2 = this.HM.bWI().iH().LI();
        if (!keb2.Xa()) {
            dkh.c(5, "SFFireDepthChargesSkill", "doAction() SkillOwner is not attached.");
            this.a(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.cnZ();
            return;
        }
        bkw bkw2 = (bkw)this.HM.bWI().eQ();
        if (!bkw2.QJ()) {
            dkh.c(5, "SFFireDepthChargesSkill", "doAction() SkillOwner is not attached to a boat.");
            this.a(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.cnZ();
            return;
        }
        SFGUID sFGUID = bkw2.QC();
        if (sFGUID == null) {
            dkh.c(5, "SFFireDepthChargesSkill", "doAction() ExternalObjectGUID is null.");
            this.a(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.cnZ();
            return;
        }
        this.nj(sFGUID);
    }

    private void nj(SFGUID sFGUID) {
        if (sFGUID == null) {
            this.a(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.cnZ();
            assert (false);
            return;
        }
        mcb mcb2 = (mcb)this.MessageDelegator.a(3080, this.GUID, sFGUID);
        mcb2.kT = this.atU().bWJ().Kw().getGUID();
        this.MessageDelegator.w(mcb2);
    }

    private void a(afw afw2) {
        if (afw2.fm) {
            this.cod();
            this.a(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.aOL();
            return;
        }
        switch (afw2.TQ) {
            case 2: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_DEPTH_CHARGER_COOLING_DOWN);
                break;
            }
            case 3: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_DEPTH_CHARGER_LOCKED);
                break;
            }
            case 0: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_INVALID_STATE);
                break;
            }
            case 1: {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_NO_DEPTH_CHARGER_DEPLOYED);
            }
        }
        this.a(SFActiveSkill$SkillStates.POST_ATTACK, false);
        this.cnZ();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 3081: {
                this.a((afw)sFMessageBase);
            }
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;

public class dkm
extends SFDurationSkillServer {
    @Override
    public final void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            if (this.rcs.isy().bes().auz() != null) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_PVP_FLAG_ERROR_IN_CLAN);
                this.ius();
                return;
            }
            if (this.rcs.isy().gvx().adj(11104) != SFDarkfallConstants$PvpFlag.red.ordinal()) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_PRAYING_ERROR_NO_NEED_TO_PRAY);
                this.ius();
                return;
            }
        }
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        if (!this.iwu()) {
            this.ius();
            return;
        }
        if (this.vui == null) {
            nhv.aav(5, "SFPrayingSkill", "doPerform() No constraint found in skill '" + this.ioq() + "'");
            this.ius();
            return;
        }
        cec cec2 = (cec)this.rcs.isy().hag().fgb();
        for (axn axn2 : this.vui) {
            if (!(axn2 instanceof ayp)) continue;
            cec2.aac(((ayp)axn2).cgi());
        }
        afq afq2 = this.rcs.isy().gvz();
        if (afq2 == null) {
            this.ius();
            return;
        }
        afx afx2 = afq2.adi(11104);
        if (afx2 == null) {
            this.ius();
            return;
        }
        afx2.aet(SFDarkfallConstants$PvpFlag.blue.ordinal());
        this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_SUCCESSFULL);
        this.iuk();
    }

    @Override
    public boolean aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        return super.aab(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    private boolean iwu() {
        cux cux2;
        if (this.ioi() == null) {
            nhv.aav(5, "SFPrayingSkill", "checkPlayerState(): SkillManager is null for " + String.valueOf(this));
            return false;
        }
        if (this.ioi().isy() == null) {
            nhv.aav(5, "SFPrayingSkill", "checkPlayerState(): SkillOwner is null for " + String.valueOf(this));
            return false;
        }
        if (!(this.ioi().isy() instanceof cux)) {
            nhv.aav(5, "SFPrayingSkill", "checkPlayerState(): SkillOwner isn't a SFPlayerObjectServer for " + String.valueOf(this));
        }
        if ((cux2 = (cux)this.ioi().isy()).gdz() == null) {
            nhv.aav(5, "SFPrayingSkill", "checkPlayerState(): MeshObject is null for " + String.valueOf(cux2));
            return false;
        }
        if (cux2.hag() == null) {
            nhv.aav(5, "SFPrayingSkill", "checkPlayerState(): InventoryManager is null for " + String.valueOf(cux2));
            return false;
        }
        if (cux2.hag().fgb() == null) {
            nhv.aav(5, "SFPrayingSkill", "checkPlayerState(): Inventory is null for " + String.valueOf(cux2));
            return false;
        }
        return true;
    }
}


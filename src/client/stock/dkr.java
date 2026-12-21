// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class dkr
extends SFDurationSkillServer {
    @Override
    public final void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        int n;
        afo afo2;
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME && (afo2 = this.rcs.isy().gvx()) != null) {
            boolean bl;
            if (this.rcs.isy().bes().auz() != null) {
                this.rcs.isy().bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PVP_FLAG_ERROR_IN_CLAN);
                this.ius();
                return;
            }
            if (this.vul.xeq == SFDarkfallConstants$PvpFlag.red.ordinal() && this.rcs.isy().gdz() != null) {
                String string;
                SFVector3 sFVector3 = this.rcs.isy().gdz().gaw();
                String string2 = string = sFVector3 != null ? SFDarkfallConfig.ajj(sFVector3) : null;
                if (string != null && SFDarkfallConstants.ayl(string)) {
                    this.rcs.isy().bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PVP_FLAG_ERROR_ON_TUTORIAL_ISLAND);
                    this.ius();
                    return;
                }
            }
            if (bl = afo2.ada(4102)) {
                this.rcs.isy().bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PVP_FLAG_ERROR_IN_COMBAT);
                this.ius();
                return;
            }
            n = afo2.adj(11104);
            if (n == this.vul.xeq) {
                this.rcs.isy().bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PVP_FLAG_ERROR_SAME_VALUE);
                this.ius();
                return;
            }
            if (n == SFDarkfallConstants$PvpFlag.red.ordinal()) {
                this.rcs.isy().bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PVP_FLAG_ERROR_CHURCH_REQUIRED);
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
        afo2 = this.rcs.isy().gvz();
        if (afo2 == null) {
            this.ius();
            return;
        }
        afx afx2 = afo2.adi(11104);
        if (afx2 == null) {
            this.ius();
            return;
        }
        if (afx2.aop() == SFDarkfallConstants$PvpFlag.red.ordinal()) {
            this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_PVP_FLAG_ERROR_CHURCH_REQUIRED);
            this.ius();
            return;
        }
        if (this.rcs.isy().bes() == null) {
            nhv.acz("SFPrayingSkill", "doPerform() PSO was null");
            this.ius();
            return;
        }
        this.rcs.isy().bes().aac(SFDarkfallConstants$PvpFlag.getFlag(this.vul.xeq));
        n = SFSpecialEffectConstants.ago("se_char_set_pvp");
        if (this.vul.xeq == 1) {
            n = SFSpecialEffectConstants.ago("se_char_set_pvp2");
        } else if (this.vul.xeq == 2) {
            n = SFSpecialEffectConstants.ago("se_char_set_pvp3");
        }
        if (this.imc() != null) {
            for (dnp dnp2 : this.imc()) {
                if (!dnp2.iyv().equalsIgnoreCase("SkillPart_Skill_Succeeded")) continue;
                dnp2.setSpecialEffectType(n);
            }
        }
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


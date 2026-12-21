// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;

public class mcd
extends gyl {
    @Override
    protected final void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        if (!this.aID()) {
            this.blR();
            return;
        }
        if (this.dMO == null) {
            dkh.c(5, "SFPrayingSkill", "doPerform() No constraint found in skill '" + this.getName() + "'");
            this.blR();
            return;
        }
        gxu gxu2 = (gxu)this.HM.bWI().eR().rK();
        for (lfn object2 : this.dMO) {
            if (!(object2 instanceof fx)) continue;
            gxu2.c(((fx)object2).Sa());
        }
        int n2 = this.HM.bWI().Kw().getAlignment();
        this.HM.bWI().Kw().cwx();
        int n3 = this.HM.bWI().Kw().getAlignment();
        int n4 = n3 - n2;
        vv vv2 = new vv(n4);
        this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_SUCCESSFULL, vv2);
        this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_SUCCESSFULL);
        this.aOL();
    }

    @Override
    protected boolean a(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        return super.a(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    private boolean aID() {
        beo beo2;
        if (this.aty() == null) {
            dkh.c(5, "SFPrayingSkill", "checkPlayerState(): SkillManager is null for " + this);
            return false;
        }
        if (this.aty().bWI() == null) {
            dkh.c(5, "SFPrayingSkill", "checkPlayerState(): SkillOwner is null for " + this);
            return false;
        }
        if (!(this.aty().bWI() instanceof beo)) {
            dkh.c(5, "SFPrayingSkill", "checkPlayerState(): SkillOwner isn't a SFPlayerObjectServer for " + this);
        }
        if ((beo2 = (beo)this.aty().bWI()).bu() == null) {
            dkh.c(5, "SFPrayingSkill", "checkPlayerState(): MeshObject is null for " + beo2);
            return false;
        }
        if (beo2.eR() == null) {
            dkh.c(5, "SFPrayingSkill", "checkPlayerState(): InventoryManager is null for " + beo2);
            return false;
        }
        if (beo2.eR().rK() == null) {
            dkh.c(5, "SFPrayingSkill", "checkPlayerState(): Inventory is null for " + beo2);
            return false;
        }
        return true;
    }
}


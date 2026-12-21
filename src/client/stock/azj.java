// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class azj
extends axn {
    public azj() {
        this.hcb = SFConstraintConstants$ConstraintTypes.WATER_CONTACT_MODE_CONSTRAINT;
    }

    @Override
    protected boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        cnw cnw2 = this.hce.ioi().isy().hah().goy();
        boolean bl = true;
        if (cnw2.goi() && !this.hce.ioi().isy().haf().aad(SFSkillExtension$ExtensionType.ALLOW_FIRING_UNDER_WATER)) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_NO_FIRING_WHILE_SUBMERGED;
            return false;
        }
        return true;
    }
}


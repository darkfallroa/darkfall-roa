// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class kzj
extends lfn {
    public kzj() {
        this.kXG = SFConstraintConstants$ConstraintTypes.WATER_CONTACT_MODE_CONSTRAINT;
    }

    @Override
    protected boolean o() {
        this.bG = null;
        this.bH = null;
        keb keb2 = this.ezX.aty().bWI().iH().LI();
        boolean bl2 = true;
        if (keb2.bYc() && !this.ezX.aty().bWI().atA().d(SFSkillExtension$ExtensionType.ALLOW_FIRING_UNDER_WATER)) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_NO_FIRING_WHILE_SUBMERGED;
            return false;
        }
        return true;
    }
}


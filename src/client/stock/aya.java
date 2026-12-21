// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;

public class aya
extends axn {
    public aya() {
        this.hcb = SFConstraintConstants$ConstraintTypes.INVENTORY_ITEM_CONSTRAINT;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
    }

    @Override
    protected final boolean cdn() {
        Object object;
        this.hcf = null;
        this.hcg = null;
        if (this.hce.ioi().isy() instanceof cuu && ((cuu)(object = (cuu)this.hce.ioi().isy())).hfl().ijp()) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_INVENTORY_ITEM_SESSION_STARTED;
            return false;
        }
        object = this.hce.ioi().isy().hah().goy();
        if (((cnw)object).goe()) {
            cdi cdi2 = this.cfo();
            if (cdi2 == null) {
                return true;
            }
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(cdi2.getResourceType());
            boolean bl = SFInventoryConstants$WeaponTypes.isAllowedWhileMounted(sFInventoryConstants$WeaponTypes);
            if (!bl) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_INVENTORY_ITEM_MOUNTED;
            }
            return bl;
        }
        return true;
    }

    private cdi cfo() {
        return ((cdv)((Object)this.hce.ioi().isy().hag().fgb())).fpf();
    }
}


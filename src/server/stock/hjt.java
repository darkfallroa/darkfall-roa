// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;

public class hjt
extends lfn {
    public hjt() {
        this.kXG = SFConstraintConstants$ConstraintTypes.INVENTORY_ITEM_CONSTRAINT;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
    }

    @Override
    protected final boolean o() {
        Object object;
        this.bG = null;
        this.bH = null;
        if (this.ezX.aty().bWI() instanceof knc && ((knc)(object = (knc)this.ezX.aty().bWI())).KM().bON()) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_INVENTORY_ITEM_SESSION_STARTED;
            return false;
        }
        object = this.ezX.aty().bWI().iH().LI();
        if (((keb)object).bXY()) {
            buk buk2 = this.brt();
            if (buk2 == null) {
                return true;
            }
            SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(buk2.br());
            boolean bl2 = SFInventoryConstants$WeaponTypes.isAllowedWhileMounted(sFInventoryConstants$WeaponTypes);
            if (!bl2) {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_INVENTORY_ITEM_MOUNTED;
            }
            return bl2;
        }
        return true;
    }

    private buk brt() {
        return ((bp)((Object)this.ezX.aty().bWI().eR().rK())).ax();
    }
}


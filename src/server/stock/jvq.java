// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public class jvq
extends lfn {
    private SFPaperdollConstants$LayerTypes br = null;

    public jvq() {
        this.kXG = SFConstraintConstants$ConstraintTypes.INVENTORY_ITEM_CONSTRAINT;
    }

    public void a(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        this.br = sFPaperdollConstants$LayerTypes;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        jvq jvq2 = (jvq)lfn2;
        jvq2.a(this.br);
    }

    @Override
    protected final boolean o() {
        this.bG = null;
        this.bH = null;
        buk buk2 = this.brt();
        if (buk2 == null) {
            return true;
        }
        if (hsj.bvJ().isDescendant(buk2.br(), lft.laG)) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_INVENTORY_SHIELD_ATTACHED;
            this.bH = null;
        } else {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_INVENTORY_ITEM_ATTACHED;
            this.bH = new hbe[]{lft.Jo(buk2.br())};
        }
        return false;
    }

    private buk brt() {
        if (this.ezX.cdE()) {
            return ((jua)this.ezX.aty().bWI().eR().rK()).c(this.br);
        }
        return ((hxm)this.ezX.aty().bWI().eR().rK()).c(this.br);
    }
}


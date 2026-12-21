// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class ayb
extends axn {
    private SFPaperdollConstants$LayerTypes hdo = null;

    public ayb() {
        this.hcb = SFConstraintConstants$ConstraintTypes.INVENTORY_ITEM_CONSTRAINT;
    }

    public void aac(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        this.hdo = sFPaperdollConstants$LayerTypes;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayb ayb2 = (ayb)axn2;
        ayb2.aac(this.hdo);
    }

    @Override
    protected final boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        cdi cdi2 = this.cfo();
        if (cdi2 == null) {
            return true;
        }
        if (SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.ulo)) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_INVENTORY_SHIELD_ATTACHED;
            this.hcg = null;
        } else {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_INVENTORY_ITEM_ATTACHED;
            this.hcg = new nlg[]{SFResourceConstants.bru(cdi2.getResourceType())};
        }
        return false;
    }

    private cdi cfo() {
        if (this.hce.ioy()) {
            return ((cdx)this.hce.ioi().isy().hag().fgb()).aaj(this.hdo);
        }
        return ((cdw)this.hce.ioi().isy().hag().fgb()).aad(this.hdo);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$LockConfigTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.util.SFGUID;

public abstract class gty
extends lfn
implements aek {
    private int ResourceType = 0;
    private SFInventoryConstants$ItemStateTypes cDa = null;
    private SFConstraintConstants$LockConfigTypes cDb = null;
    private igh hFT = null;
    private int cDd = 0;
    private iup cDe = null;
    private boolean hFU = false;
    private boolean hFV = false;

    public final int br() {
        return this.ResourceType;
    }

    public final void S(int n2) {
        this.ResourceType = n2;
    }

    public final SFInventoryConstants$ItemStateTypes RW() {
        return this.cDa;
    }

    public final void a(SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes) {
        this.cDa = sFInventoryConstants$ItemStateTypes;
    }

    public final SFConstraintConstants$LockConfigTypes RX() {
        return this.cDb;
    }

    public final void a(SFConstraintConstants$LockConfigTypes sFConstraintConstants$LockConfigTypes) {
        this.cDb = sFConstraintConstants$LockConfigTypes;
    }

    public final igh bjw() {
        return this.hFT;
    }

    public final void a(igh igh2) {
        assert (igh2 != null);
        this.hFT = igh2;
        this.hFT.a(this);
    }

    public final int RZ() {
        if (this.cDd == 0) {
            assert (this.cDe == null);
            this.cDd = this.ep();
        }
        return this.cDd;
    }

    public final iup Sa() {
        if (this.cDe == null) {
            this.cDe = this.Sb();
            if (this.cDe == null) {
                // empty if block
            }
        }
        return this.cDe;
    }

    public final void bjx() {
        this.hFU = true;
        this.hFV = true;
    }

    public final void bjy() {
        this.hFV = true;
    }

    public final String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    @Override
    public final void reset() {
        super.reset();
        this.cDd = 0;
        if (this.cDe != null && this.cDe.bKv() != null) {
            assert (this.cDe.apb() != null);
            assert (this.cDe.apb().length > 0);
            assert (this.cDe.bKv().length > 0);
            assert (this.cDe.apb().length == this.cDe.bKv().length);
            har har2 = this.ezX.aty().bWI().eR().rK().ccX();
            int n2 = this.cDe.apb().length;
            for (int i2 = 0; i2 < n2; ++i2) {
                SFGUID sFGUID = this.cDe.apb()[i2].GUID;
                ajo ajo2 = this.cDe.bKv()[i2];
                if (har2.a(sFGUID, ajo2)) continue;
                dkh.c(5, "SFResourceConstraint", "reset() Failed to release itemlock " + ajo2 + " on item " + sFGUID);
            }
        }
        this.cDe = null;
    }

    @Override
    protected final boolean o() {
        if (this.hFU) {
            return true;
        }
        iup iup2 = this.Sa();
        if (iup2 == null) {
            return false;
        }
        assert (this.cDd > 0);
        assert (iup2.br() == this.ResourceType);
        assert (iup2.eo() >= this.cDd);
        return true;
    }

    @Override
    protected final boolean aLC() {
        if (this.hFU) {
            return true;
        }
        iup iup2 = this.Sa();
        if (iup2 != null) {
            assert (this.cDd > 0);
            assert (iup2.br() == this.ResourceType);
            assert (iup2.eo() >= this.cDd);
            return false;
        }
        return true;
    }

    protected abstract int ep();

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        gty gty2 = (gty)lfn2;
        gty2.S(this.ResourceType);
        gty2.a(this.cDa);
        gty2.a(this.cDb);
        if (this.hFT != null) {
            gty2.a((igh)this.hFT.O());
        }
    }

    private iup Sb() {
        iup iup2;
        block28: {
            int n2;
            block27: {
                assert (this.cDe == null);
                this.bG = null;
                this.bH = null;
                n2 = this.RZ();
                if (n2 <= 0) {
                    dkh.c(5, "SFResourceConstraint", "performConstraintQuery() RequiredResourceQuantity is invalid.");
                    return null;
                }
                fec fec2 = this.ezX.aty().bWI().eR().rK().ccY();
                if (fec2 == null) {
                    dkh.c(5, "SFResourceConstraint", "performConstraintQuery() QueryManager is null.");
                    return null;
                }
                boolean bl2 = false;
                if (this.ezX.cdE() && this.cla()) {
                    switch (this.cDb) {
                        case DO_NOT_LOCK_ITEMS: {
                            bl2 = false;
                            break;
                        }
                        case LOCK_ITEMS: {
                            bl2 = true;
                            break;
                        }
                        case LOCK_ITEMS_FOR_CONSUME: {
                            assert (this.hFT != null);
                            bl2 = true;
                            break;
                        }
                        default: {
                            dkh.c(5, "SFResourceConstraint", "performConstraintQuery() Invalid lockconfigtype provided: " + (Object)((Object)this.cDb));
                            assert (false);
                            return null;
                        }
                    }
                }
                if ((iup2 = fec2.a(this.ResourceType, n2, this.cDa, bl2)) != null) break block27;
                if (this.ckU()) {
                    return iup2;
                }
                switch (this.cDa) {
                    case ITEM_ATTACHED: {
                        assert ((float)n2 == 1.0f);
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_NOT_ATTACHED;
                        this.bH = new hbe[]{lft.Jo(this.ResourceType)};
                        break block28;
                    }
                    case ITEM_DETACHED: {
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_NOT_DETACHED;
                        this.bH = new hbe[2];
                        this.bH[0] = lft.Jo(this.ResourceType);
                        this.bH[1] = new r(n2);
                        break block28;
                    }
                    case ITEM_UNSHEATHED: {
                        assert ((float)n2 == 1.0f);
                        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_NOT_UNSHEATHED;
                        this.bH = new hbe[]{lft.Jo(this.ResourceType)};
                        break block28;
                    }
                    default: {
                        dkh.c(5, "SFResourceConstraint", "performConstraintQuery() Invalid itemstatetype provided: " + (Object)((Object)this.cDa));
                        return null;
                    }
                }
            }
            if (!this.ckU()) {
                return iup2;
            }
            switch (this.cDa) {
                case ITEM_ATTACHED: {
                    assert ((float)n2 == 1.0f);
                    this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_ATTACHED;
                    this.bH = new hbe[]{lft.Jo(this.ResourceType)};
                    break;
                }
                case ITEM_DETACHED: {
                    this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_DETACHED;
                    this.bH = new hbe[2];
                    this.bH[0] = lft.Jo(this.ResourceType);
                    this.bH[1] = new r(n2);
                    break;
                }
                case ITEM_UNSHEATHED: {
                    assert ((float)n2 == 1.0f);
                    this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_UNSHEATHED;
                    this.bH = new hbe[]{lft.Jo(this.ResourceType)};
                    break;
                }
                default: {
                    dkh.c(5, "SFResourceConstraint", "performConstraintQuery() Invalid itemstatetype provided: " + (Object)((Object)this.cDa));
                    return null;
                }
            }
        }
        return iup2;
    }

    @Override
    public final void P() {
        if (this.hFT == null || this.hFV) {
            return;
        }
        this.hFT.P();
    }

    public final void bjz() {
        if (this.hFT == null || this.hFV) {
            return;
        }
        this.hFT.bjz();
    }
}


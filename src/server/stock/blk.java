// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$LockConfigTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.util.SFGUID;

public abstract class blk
extends lfn
implements aek {
    private int[] ResourceTypes = null;
    private SFInventoryConstants$ItemStateTypes cDa = null;
    private SFConstraintConstants$LockConfigTypes cDb = null;
    private bdw cDc = null;
    private int cDd = 0;
    private iup cDe = null;
    private int cDf = -1;

    public final int[] RV() {
        return this.ResourceTypes;
    }

    public final void l(int[] nArray) {
        this.ResourceTypes = nArray;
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

    public final void a(SFConstraintConstants$LockConfigTypes lockConfigTypes) {
        this.cDb = lockConfigTypes;
    }

    public final bdw RY() {
        return this.cDc;
    }

    public final void a(bdw bdw2) {
        assert (bdw2 != null);
        this.cDc = bdw2;
        this.cDc.a(this);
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

    public final String getResourceName() {
        return this.io(this.cDf);
    }

    public final String io(int n2) {
        assert (n2 == 0 || n2 == 1);
        return hsj.bvJ().getName(this.ResourceTypes[n2]);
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
            }
        }
        this.cDe = null;
        this.cDf = -1;
    }

    @Override
    protected final boolean o() {
        iup iup2 = this.Sa();
        if (iup2 == null) {
            return false;
        }
        assert (this.cDd > 0);
        assert (iup2.br() == this.ResourceTypes[this.cDf]);
        assert (iup2.eo() >= this.cDd);
        return true;
    }

    protected abstract int ep();

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        blk blk2 = (blk)lfn2;
        blk2.l(this.ResourceTypes);
        blk2.a(this.cDa);
        blk2.a(this.cDb);
        if (this.cDc != null) {
            blk2.a((bdw)this.cDc.O());
        }
    }

    private iup Sb() {
        assert (this.cDe == null);
        this.bG = null;
        this.bH = null;
        int n2 = this.RZ();
        if (n2 <= 0) {
            return null;
        }
        fec fec2 = this.ezX.aty().bWI().eR().rK().ccY();
        if (fec2 == null) {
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
                    assert (this.cDc != null);
                    bl2 = true;
                    break;
                }
                default: {
                    return null;
                }
            }
        }
        int n3 = this.ResourceTypes.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            iup iup2 = fec2.a(this.ResourceTypes[i2], n2, this.cDa, bl2);
            if (iup2 == null) continue;
            this.cDf = i2;
            return iup2;
        }
        switch (this.cDa) {
            case ITEM_ATTACHED: {
                assert ((float)n2 == 1.0f);
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_COMBINATION_ATTACHED;
                this.bH = new hbe[2];
                this.bH[0] = lft.Jo(this.ResourceTypes[0]);
                this.bH[1] = lft.Jo(this.ResourceTypes[1]);
                break;
            }
            case ITEM_DETACHED: {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_COMBINATION_DETACHED;
                this.bH = new hbe[3];
                this.bH[0] = lft.Jo(this.ResourceTypes[0]);
                this.bH[1] = lft.Jo(this.ResourceTypes[1]);
                this.bH[2] = new r(n2);
                break;
            }
            case ITEM_UNSHEATHED: {
                assert ((float)n2 == 1.0f);
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_COMBINATION_UNSHEATHED;
                this.bH = new hbe[2];
                this.bH[0] = lft.Jo(this.ResourceTypes[0]);
                this.bH[1] = lft.Jo(this.ResourceTypes[1]);
                break;
            }
            default: {
                return null;
            }
        }
        return null;
    }

    @Override
    public final void P() {
        if (this.cDc != null) {
            this.cDc.P();
        }
    }
}


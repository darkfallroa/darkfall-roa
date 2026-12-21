// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$LockConfigTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public abstract class ayj
extends axn
implements axp {
    private int[] ResourceTypes = null;
    private SFInventoryConstants$ItemStateTypes hea = null;
    private SFConstraintConstants$LockConfigTypes heb = null;
    private dmz hec = null;
    private int hed = 0;
    private cey hee = null;
    private int hef = -1;

    public final int[] cfu() {
        return this.ResourceTypes;
    }

    public final void aal(int[] nArray) {
        this.ResourceTypes = nArray;
    }

    public final SFInventoryConstants$ItemStateTypes cfv() {
        return this.hea;
    }

    public final void aaa(SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes) {
        this.hea = sFInventoryConstants$ItemStateTypes;
    }

    public final SFConstraintConstants$LockConfigTypes cfw() {
        return this.heb;
    }

    public final void aaa(SFConstraintConstants$LockConfigTypes lockConfigTypes) {
        this.heb = lockConfigTypes;
    }

    public final dmz cfx() {
        return this.hec;
    }

    public final void aaa(dmz dmz2) {
        assert (dmz2 != null);
        this.hec = dmz2;
        this.hec.aaa(this);
    }

    public final int cfy() {
        if (this.hed == 0) {
            assert (this.hee == null);
            this.hed = this.cgb();
        }
        return this.hed;
    }

    public final cey cfz() {
        if (this.hee == null) {
            this.hee = this.cgc();
            if (this.hee == null) {
                // empty if block
            }
        }
        return this.hee;
    }

    public final String cga() {
        return this.aoa(this.hef);
    }

    public final String aoa(int n) {
        assert (n == 0 || n == 1);
        return SFGamelogicInfo.sby().dww(this.ResourceTypes[n]);
    }

    @Override
    public final void reset() {
        super.reset();
        this.hed = 0;
        if (this.hee != null && this.hee.ftl() != null) {
            assert (this.hee.fqw() != null);
            assert (this.hee.fqw().length > 0);
            assert (this.hee.ftl().length > 0);
            assert (this.hee.fqw().length == this.hee.ftl().length);
            cdk cdk2 = this.hce.ioi().isy().hag().fgb().fmj();
            int n = this.hee.fqw().length;
            for (int i = 0; i < n; ++i) {
                SFGUID sFGUID = this.hee.fqw()[i].GUID;
                ngg ngg2 = this.hee.ftl()[i];
                if (cdk2.aaa(sFGUID, ngg2)) continue;
            }
        }
        this.hee = null;
        this.hef = -1;
    }

    @Override
    protected final boolean cdn() {
        cey cey2 = this.cfz();
        if (cey2 == null) {
            return false;
        }
        assert (this.hed > 0);
        assert (cey2.getResourceType() == this.ResourceTypes[this.hef]);
        assert (cey2.byd() >= this.hed);
        return true;
    }

    protected abstract int cgb();

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayj ayj2 = (ayj)axn2;
        ayj2.aal(this.ResourceTypes);
        ayj2.aaa(this.hea);
        ayj2.aaa(this.heb);
        if (this.hec != null) {
            ayj2.aaa((dmz)this.hec.izt());
        }
    }

    private cey cgc() {
        assert (this.hee == null);
        this.hcf = null;
        this.hcg = null;
        int n = this.cfy();
        if (n <= 0) {
            return null;
        }
        cea cea2 = this.hce.ioi().isy().hag().fgb().fmk();
        if (cea2 == null) {
            return null;
        }
        boolean bl = false;
        if (this.hce.ioy() && this.ces()) {
            switch (this.heb) {
                case DO_NOT_LOCK_ITEMS: {
                    bl = false;
                    break;
                }
                case LOCK_ITEMS: {
                    bl = true;
                    break;
                }
                case LOCK_ITEMS_FOR_CONSUME: {
                    assert (this.hec != null);
                    bl = true;
                    break;
                }
                default: {
                    return null;
                }
            }
        }
        int n2 = this.ResourceTypes.length;
        for (int i = 0; i < n2; ++i) {
            cey cey2 = cea2.aaa(this.ResourceTypes[i], n, this.hea, bl);
            if (cey2 == null) continue;
            this.hef = i;
            return cey2;
        }
        switch (this.hea) {
            case ITEM_ATTACHED: {
                assert ((float)n == 1.0f);
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_COMBINATION_ATTACHED;
                this.hcg = new nlg[2];
                this.hcg[0] = SFResourceConstants.bru(this.ResourceTypes[0]);
                this.hcg[1] = SFResourceConstants.bru(this.ResourceTypes[1]);
                break;
            }
            case ITEM_DETACHED: {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_COMBINATION_DETACHED;
                this.hcg = new nlg[3];
                this.hcg[0] = SFResourceConstants.bru(this.ResourceTypes[0]);
                this.hcg[1] = SFResourceConstants.bru(this.ResourceTypes[1]);
                this.hcg[2] = new nlp(n);
                break;
            }
            case ITEM_UNSHEATHED: {
                assert ((float)n == 1.0f);
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_COMBINATION_UNSHEATHED;
                this.hcg = new nlg[2];
                this.hcg[0] = SFResourceConstants.bru(this.ResourceTypes[0]);
                this.hcg[1] = SFResourceConstants.bru(this.ResourceTypes[1]);
                break;
            }
            default: {
                return null;
            }
        }
        return null;
    }

    @Override
    public final void cdy() {
        if (this.hec != null) {
            this.hec.cdy();
        }
    }
}


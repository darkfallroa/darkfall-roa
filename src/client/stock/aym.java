// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$LockConfigTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public abstract class aym
extends axn
implements axp {
    private int ResourceType = 0;
    private SFInventoryConstants$ItemStateTypes hea = null;
    private SFConstraintConstants$LockConfigTypes heb = null;
    private dna hej = null;
    private int hed = 0;
    private cey hee = null;
    private boolean hek = false;
    private boolean hel = false;

    public final int cgd() {
        return this.ResourceType;
    }

    public final void aob(int n) {
        this.ResourceType = n;
    }

    public final SFInventoryConstants$ItemStateTypes cge() {
        return this.hea;
    }

    public final void aab(SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes) {
        this.hea = sFInventoryConstants$ItemStateTypes;
    }

    public final SFConstraintConstants$LockConfigTypes cgf() {
        return this.heb;
    }

    public final void aab(SFConstraintConstants$LockConfigTypes sFConstraintConstants$LockConfigTypes) {
        this.heb = sFConstraintConstants$LockConfigTypes;
    }

    public final dna cgg() {
        return this.hej;
    }

    public final void aaa(dna dna2) {
        assert (dna2 != null);
        this.hej = dna2;
        this.hej.aaa(this);
    }

    public final int cgh() {
        if (this.hed == 0) {
            assert (this.hee == null);
            this.hed = this.cgb();
        }
        return this.hed;
    }

    public final cey cgi() {
        if (this.hee == null) {
            this.hee = this.cgc();
            if (this.hee == null) {
                // empty if block
            }
        }
        return this.hee;
    }

    public final void cgj() {
        this.hek = true;
        this.hel = true;
    }

    public final void cgk() {
        this.hel = true;
    }

    public final String cgl() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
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
                nhv.aav(5, "SFResourceConstraint", "reset() Failed to release itemlock " + String.valueOf(ngg2) + " on item " + String.valueOf(sFGUID));
            }
        }
        this.hee = null;
    }

    @Override
    protected final boolean cdn() {
        if (this.hek) {
            return true;
        }
        cey cey2 = this.cgi();
        if (cey2 == null) {
            return false;
        }
        assert (this.hed > 0);
        assert (cey2.getResourceType() == this.ResourceType);
        assert (cey2.byd() >= this.hed);
        return true;
    }

    @Override
    protected final boolean cev() {
        if (this.hek) {
            return true;
        }
        cey cey2 = this.cgi();
        if (cey2 != null) {
            assert (this.hed > 0);
            assert (cey2.getResourceType() == this.ResourceType);
            assert (cey2.byd() >= this.hed);
            return false;
        }
        return true;
    }

    protected abstract int cgb();

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        aym aym2 = (aym)axn2;
        aym2.aob(this.ResourceType);
        aym2.aab(this.hea);
        aym2.aab(this.heb);
        if (this.hej != null) {
            aym2.aaa((dna)this.hej.izt());
        }
    }

    private cey cgc() {
        cey cey2;
        block30: {
            int n;
            block29: {
                cea cea2;
                aiq aiq2;
                assert (this.hee == null);
                this.hcf = null;
                this.hcg = null;
                n = this.cgh();
                if (n <= 0) {
                    nhv.aav(5, "SFResourceConstraint", "performConstraintQuery() RequiredResourceQuantity is invalid.");
                    return null;
                }
                cea cea3 = this.hce.ioi().isy().hag().fgb().fmk();
                if (cea3 == null) {
                    nhv.aav(5, "SFResourceConstraint", "performConstraintQuery() QueryManager is null.");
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
                            assert (this.hej != null);
                            bl = true;
                            break;
                        }
                        default: {
                            nhv.aav(5, "SFResourceConstraint", "performConstraintQuery() Invalid lockconfigtype provided: " + String.valueOf((Object)this.heb));
                            assert (false);
                            return null;
                        }
                    }
                }
                cey2 = cea3.aaa(this.ResourceType, n, this.hea, bl);
                if (this.hce.aod() == SFSkillConstants.vxu && cey2 == null && (aiq2 = this.hce.ioi().isy().bes()) != null && (cea2 = aiq2.axj()) != null) {
                    cey2 = cea2.aaa(this.ResourceType, n, this.hea, bl);
                }
                if (this.hce.aod() == SFSkillConstants.weg && cey2 == null) {
                    cey2 = cea3.aaa(SFResourceConstants.vaj, n, this.hea, bl);
                }
                if (cey2 != null) break block29;
                if (this.cel()) {
                    return cey2;
                }
                switch (this.hea) {
                    case ITEM_ATTACHED: {
                        assert ((float)n == 1.0f);
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_NOT_ATTACHED;
                        this.hcg = new nlg[]{SFResourceConstants.bru(this.ResourceType)};
                        break block30;
                    }
                    case ITEM_DETACHED: {
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_NOT_DETACHED;
                        this.hcg = new nlg[2];
                        this.hcg[0] = SFResourceConstants.bru(this.ResourceType);
                        this.hcg[1] = new nlp(n);
                        break block30;
                    }
                    case ITEM_UNSHEATHED: {
                        assert ((float)n == 1.0f);
                        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_NOT_UNSHEATHED;
                        this.hcg = new nlg[]{SFResourceConstants.bru(this.ResourceType)};
                        break block30;
                    }
                    default: {
                        nhv.aav(5, "SFResourceConstraint", "performConstraintQuery() Invalid itemstatetype provided: " + String.valueOf((Object)this.hea));
                        return null;
                    }
                }
            }
            if (!this.cel()) {
                return cey2;
            }
            switch (this.hea) {
                case ITEM_ATTACHED: {
                    assert ((float)n == 1.0f);
                    this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_ATTACHED;
                    this.hcg = new nlg[]{SFResourceConstants.bru(this.ResourceType)};
                    break;
                }
                case ITEM_DETACHED: {
                    this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_DETACHED;
                    this.hcg = new nlg[2];
                    this.hcg[0] = SFResourceConstants.bru(this.ResourceType);
                    this.hcg[1] = new nlp(n);
                    break;
                }
                case ITEM_UNSHEATHED: {
                    assert ((float)n == 1.0f);
                    this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_RESOURCE_UNSHEATHED;
                    this.hcg = new nlg[]{SFResourceConstants.bru(this.ResourceType)};
                    break;
                }
                default: {
                    nhv.aav(5, "SFResourceConstraint", "performConstraintQuery() Invalid itemstatetype provided: " + String.valueOf((Object)this.hea));
                    return null;
                }
            }
        }
        return cey2;
    }

    @Override
    public final void cdy() {
        if (this.hej == null || this.hel) {
            return;
        }
        this.hej.cdy();
    }

    public final void cgm() {
        if (this.hej == null || this.hel) {
            return;
        }
        this.hej.cgm();
    }
}


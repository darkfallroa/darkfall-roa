// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public abstract class axe
extends axn
implements axp {
    private int AttributeType = 0;
    private int hbd = 0;
    private dmj hbf = null;
    private float hbg = 0.0f;

    public final int cdr() {
        return this.AttributeType;
    }

    public final void anj(int n) {
        this.AttributeType = n;
    }

    public final int cds() {
        return this.hbd;
    }

    public final void ank(int n) {
        this.hbd = n;
    }

    public final dmj cdt() {
        return this.hbf;
    }

    public final void aaa(dmj dmj2) {
        assert (dmj2 != null);
        this.hbf = dmj2;
        this.hbf.aaa(this);
    }

    public final String cdu() {
        return SFAttributeTypes.adx(this.AttributeType);
    }

    public final String cdv() {
        return SFConstraintConstants.anq(this.hbd);
    }

    public final float cdw() {
        if (this.hbg == 0.0f) {
            this.hbg = this.cdx();
            if (this.hce.ioi().isy().dpd() && SFAttributeTypes.adt(this.AttributeType)) {
                this.hbg *= 0.01f;
            }
        }
        return this.hbg;
    }

    @Override
    public final void reset() {
        super.reset();
        this.hbg = 0.0f;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" AttributeType='");
        stringBuilder.append(this.cdu());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        float f = this.hce.ioi().isy().gvx().adf(this.AttributeType);
        float f2 = this.cdw();
        if (f2 > 0.0f && this.hce.ioi().isy().bes() != null && this.hce.ioi().isy().bes().vin() != null) {
            float f3 = this.hce.ioi().isy().bes().vin().aai(this.hce.aod(), this.AttributeType, f2);
            if (f3 <= 0.0f) {
                return true;
            }
            f2 = f3;
        }
        if (f2 <= 0.0f) {
            nhv.aav(5, "SFAttributeConstraint", "checkConstraint() Invalid requiredvalue provided for attribute '" + this.cdu() + "': " + f2);
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_REQUIRED_VALUE_INVALID;
            return false;
        }
        boolean bl = false;
        switch (this.hbd) {
            case 1: {
                boolean bl2 = bl = f >= f2;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_TOO_SMALL;
                break;
            }
            case 2: {
                boolean bl3 = bl = f > f2;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_TOO_SMALL;
                break;
            }
            case 3: {
                boolean bl4 = bl = f <= f2;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_TOO_LARGE;
                break;
            }
            case 4: {
                boolean bl5 = bl = f < f2;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_TOO_LARGE;
                break;
            }
            default: {
                nhv.aav(5, "SFAttributeConstraint", "checkConstraint() Invalid OperatorType: '" + this.cdv() + "'");
                return false;
            }
        }
        if (!bl) {
            this.hcg = new nlg[3];
            this.hcg[0] = new nly(this.cdu());
            this.hcg[1] = new nlp(f2);
            this.hcg[2] = new nlp(f);
        }
        return bl;
    }

    protected abstract float cdx();

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axe axe2 = (axe)axn2;
        axe2.anj(this.AttributeType);
        axe2.ank(this.hbd);
        if (this.hbf != null) {
            axe2.aaa((dmj)this.hbf.izt());
        }
    }

    @Override
    public void cdy() {
        if (this.hbf != null) {
            this.hbf.cdy();
        }
    }
}


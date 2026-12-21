// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public abstract class bpe
extends lfn
implements aek {
    private int AttributeType = 0;
    private int au = 0;
    private ivq cKl = null;
    private float cKm = 0.0f;

    public final int DY() {
        return this.AttributeType;
    }

    public final void fU(int n2) {
        this.AttributeType = n2;
    }

    public final int m() {
        return this.au;
    }

    public final void f(int n2) {
        this.au = n2;
    }

    public final ivq Uz() {
        return this.cKl;
    }

    public final void a(ivq ivq2) {
        assert (ivq2 != null);
        this.cKl = ivq2;
        this.cKl.a(this);
    }

    public final String getAttributeName() {
        return nc.bg(this.AttributeType);
    }

    public final String n() {
        return po.bI(this.au);
    }

    public final float UA() {
        if (this.cKm == 0.0f) {
            this.cKm = this.UB();
            if (this.ezX.aty().bWI().KL() && nc.bc(this.AttributeType)) {
                this.cKm *= 0.01f;
            }
        }
        return this.cKm;
    }

    @Override
    public final void reset() {
        super.reset();
        this.cKm = 0.0f;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" AttributeType='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected boolean o() {
        this.bG = null;
        this.bH = null;
        float f2 = this.ezX.aty().bWI().aup().q(this.AttributeType);
        float f3 = this.UA();
        if (f3 <= 0.0f) {
            dkh.c(5, "SFAttributeConstraint", "checkConstraint() Invalid requiredvalue provided for attribute '" + this.getAttributeName() + "': " + f3);
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_REQUIRED_VALUE_INVALID;
            return false;
        }
        boolean bl2 = false;
        switch (this.au) {
            case 1: {
                boolean bl3 = bl2 = f2 >= f3;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_TOO_SMALL;
                break;
            }
            case 2: {
                boolean bl4 = bl2 = f2 > f3;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_TOO_SMALL;
                break;
            }
            case 3: {
                boolean bl5 = bl2 = f2 <= f3;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_TOO_LARGE;
                break;
            }
            case 4: {
                boolean bl6 = bl2 = f2 < f3;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_TOO_LARGE;
                break;
            }
            default: {
                dkh.c(5, "SFAttributeConstraint", "checkConstraint() Invalid OperatorType: '" + this.n() + "'");
                return false;
            }
        }
        if (!bl2) {
            this.bH = new hbe[3];
            this.bH[0] = new lns(this.getAttributeName());
            this.bH[1] = new r(f3);
            this.bH[2] = new r(f2);
        }
        return bl2;
    }

    protected abstract float UB();

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        bpe bpe2 = (bpe)lfn2;
        bpe2.fU(this.AttributeType);
        bpe2.f(this.au);
        if (this.cKl != null) {
            bpe2.a((ivq)this.cKl.O());
        }
    }

    @Override
    public void P() {
        if (this.cKl != null) {
            this.cKl.P();
        }
    }
}


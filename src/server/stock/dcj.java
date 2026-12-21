// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class dcj
extends lfn
implements aek,
kwm {
    private static final float dwz = 1.0f;
    private int AttributeType = 0;
    private int enZ = 0;
    private int eoa = 0;
    private bga eob = null;
    private float eoc = 0.0f;
    private float eod = 0.0f;
    private double dwC = 0.0;

    public dcj() {
        this.kXG = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_MOVEMENT_CONSTRAINT;
    }

    public void fU(int n2) {
        this.AttributeType = n2;
    }

    public void ns(int n2) {
        this.enZ = n2;
    }

    public void nt(int n2) {
        this.eoa = n2;
    }

    public String getAttributeName() {
        return nc.bg(this.AttributeType);
    }

    @Override
    public final void reset() {
        super.reset();
        this.eob = null;
        this.eoc = 0.0f;
        this.eod = 0.0f;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" AttributeType='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' LargeSkillFunctionType='");
        stringBuilder.append(this.nv(this.enZ));
        stringBuilder.append("' SmallSkillFunctionType='");
        stringBuilder.append(this.nv(this.eoa));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected boolean o() {
        this.bG = null;
        this.bH = null;
        float f2 = this.ezX.aty().bWI().aup().q(this.AttributeType);
        float f3 = this.UA();
        if (f3 < 0.0f) {
            dkh.c(5, "SFAttributeMovementConstraint", "checkConstraint() Invalid requiredvalue provided for attribute '" + this.getAttributeName() + "': " + f3);
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_REQUIRED_VALUE_INVALID;
            return false;
        }
        boolean bl2 = true;
        if (!bl2) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_TOO_SMALL;
            this.bH = new hbe[3];
            this.bH[0] = new lns(this.getAttributeName());
            this.bH[1] = new r(f3);
            this.bH[2] = new r(f2);
        }
        return bl2;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        dcj dcj2 = (dcj)lfn2;
        dcj2.fU(this.AttributeType);
        dcj2.ns(this.enZ);
        dcj2.nt(this.eoa);
    }

    private float nu(int n2) {
        if (!djw.am(0, n2)) {
            dkh.c(5, "SFAttributeMovementConstraint", "computeSkillFunction() Skillfunction '" + this.nv(n2) + "' is not defined.");
            return 0.0f;
        }
        return djw.c((kor)this.ezX, n2);
    }

    private float UA() {
        if (this.eoc == 0.0f) {
            this.eoc = this.nu(this.enZ);
            if (this.ezX.aty().bWI().KL() && nc.bc(this.AttributeType)) {
                this.eoc *= 0.01f;
            }
        }
        if (this.eod == 0.0f) {
            this.eod = this.nu(this.eoa);
            if (this.ezX.aty().bWI().KL() && nc.bc(this.AttributeType)) {
                this.eod *= 0.01f;
            }
        }
        if (this.eob == null) {
            this.eob = this.ezX.aty().bWI().iH();
        }
        if (this.eob.LI().bXZ()) {
            return this.eoc;
        }
        return this.eod;
    }

    private String nv(int n2) {
        return dzg.nv(n2);
    }

    @Override
    public void P() {
        if (knm.kCd) {
            return;
        }
        float f2 = this.UA();
        if (f2 <= 0.0f) {
            dkh.c(5, "SFAttributeMovementConstraint", "doConsume() RequiredAttributeValue is invalid: " + f2);
            return;
        }
        efr efr2 = this.ezX.aty().bWI().aup().jt(this.AttributeType);
        if (efr2 == null) {
            dkh.c(5, "SFAttributeMovementConstraint", "doConsume() Attribute '" + nc.bg(this.AttributeType) + "' was not found.");
            return;
        }
        if (efr2.OX() >= f2) {
            efr2.fw(-f2);
        } else if (efr2.OX() > 0.0f) {
            efr2.cL(0.0f);
        }
    }

    @Override
    public void xc() {
        if (this.dwC == 0.0) {
            return;
        }
        double d2 = this.ezX.getMessageDelegator().yx().TotalTime;
        while (this.dwC <= d2) {
            this.dwC += 1.0;
            this.P();
        }
    }

    @Override
    public void nz() {
        this.dwC = this.ezX.getMessageDelegator().yx().TotalTime + 1.0;
        if (this.ezX.cdE()) {
            this.ezX.aty().bWI().yf().l(this.AttributeType, false);
        }
    }

    @Override
    public void nA() {
        this.dwC = 0.0;
        if (this.ezX.cdE()) {
            this.ezX.aty().bWI().yf().l(this.AttributeType, true);
        }
    }
}


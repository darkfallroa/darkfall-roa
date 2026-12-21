// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;

public class axi
extends axn
implements axp,
aze {
    private static final float hbp = 1.0f;
    private int AttributeType = 0;
    private int hbq = 0;
    private int hbr = 0;
    private cnx hbs = null;
    private float hbt = 0.0f;
    private float hbu = 0.0f;
    private double hbv = 0.0;

    public axi() {
        this.hcb = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_MOVEMENT_CONSTRAINT;
    }

    public void ani(int n) {
        this.AttributeType = n;
    }

    public void anm(int n) {
        this.hbq = n;
    }

    public void ann(int n) {
        this.hbr = n;
    }

    public String getAttributeName() {
        return SFAttributeTypes.adx(this.AttributeType);
    }

    @Override
    public final void reset() {
        super.reset();
        this.hbs = null;
        this.hbt = 0.0f;
        this.hbu = 0.0f;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" AttributeType='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' LargeSkillFunctionType='");
        stringBuilder.append(this.anp(this.hbq));
        stringBuilder.append("' SmallSkillFunctionType='");
        stringBuilder.append(this.anp(this.hbr));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        float f = this.hce.ioi().isy().gvx().adf(this.AttributeType);
        float f2 = this.cdw();
        if (f2 < 0.0f) {
            nhv.aav(5, "SFAttributeMovementConstraint", "checkConstraint() Invalid requiredvalue provided for attribute '" + this.getAttributeName() + "': " + f2);
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_REQUIRED_VALUE_INVALID;
            return false;
        }
        boolean bl = true;
        if (!bl) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_TOO_SMALL;
            this.hcg = new nlg[3];
            this.hcg[0] = new nly(this.getAttributeName());
            this.hcg[1] = new nlp(f2);
            this.hcg[2] = new nlp(f);
        }
        return bl;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axi axi2 = (axi)axn2;
        axi2.ani(this.AttributeType);
        axi2.anm(this.hbq);
        axi2.ann(this.hbr);
    }

    private float ano(int n) {
        if (!dhk.aef(0, n)) {
            nhv.aav(5, "SFAttributeMovementConstraint", "computeSkillFunction() Skillfunction '" + this.anp(n) + "' is not defined.");
            return 0.0f;
        }
        return dhk.aad((dhf)this.hce, n);
    }

    private float cdw() {
        if (this.hbt == 0.0f) {
            this.hbt = this.ano(this.hbq);
            if (this.hce.ioi().isy().dpd() && SFAttributeTypes.adt(this.AttributeType)) {
                this.hbt *= 0.01f;
            }
        }
        if (this.hbu == 0.0f) {
            this.hbu = this.ano(this.hbr);
            if (this.hce.ioi().isy().dpd() && SFAttributeTypes.adt(this.AttributeType)) {
                this.hbu *= 0.01f;
            }
        }
        if (this.hbs == null) {
            this.hbs = this.hce.ioi().isy().hah();
        }
        if (this.hbs.goy().gof()) {
            return this.hbt;
        }
        return this.hbu;
    }

    private String anp(int n) {
        return SFSkillFunctionConstants.anp(n);
    }

    @Override
    public void cdy() {
        if (ddt.txt) {
            return;
        }
        float f = this.cdw();
        if (f <= 0.0f) {
            nhv.aav(5, "SFAttributeMovementConstraint", "doConsume() RequiredAttributeValue is invalid: " + f);
            return;
        }
        afu afu2 = this.hce.ioi().isy().gvx().adb(this.AttributeType);
        if (afu2 == null) {
            nhv.aav(5, "SFAttributeMovementConstraint", "doConsume() Attribute '" + SFAttributeTypes.adx(this.AttributeType) + "' was not found.");
            return;
        }
        if (afu2.aom() >= f) {
            afu2.aaj(-f);
        } else if (afu2.aom() > 0.0f) {
            afu2.aak(0.0f);
        }
    }

    @Override
    public void bgf() {
        if (this.hbv == 0.0) {
            return;
        }
        double d = this.hce.getMessageDelegator().fcs().TotalTime;
        while (this.hbv <= d) {
            this.hbv += 1.0;
            this.cdy();
        }
    }

    @Override
    public void cef() {
        this.hbv = this.hce.getMessageDelegator().fcs().TotalTime + 1.0;
        if (this.hce.ioy()) {
            this.hce.ioi().isy().hao().aab(this.AttributeType, false, " From Atribute Movement Constraint : " + this.hce.getSkillName());
        }
    }

    @Override
    public void ceg() {
        this.hbv = 0.0;
        if (this.hce.ioy()) {
            this.hce.ioi().isy().hao().aab(this.AttributeType, true, " From Attribute Movement Constraint : " + this.hce.getSkillName());
        }
    }
}


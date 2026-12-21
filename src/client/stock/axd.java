// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class axd
extends axn {
    private int AttributeType = 0;
    private boolean hbe = false;

    public axd() {
        this.hcb = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_BOOLEAN_VALUE_CONSTRAINT;
    }

    public int cdo() {
        return this.AttributeType;
    }

    public void ani(int n) {
        this.AttributeType = n;
    }

    public boolean cdp() {
        return this.hbe;
    }

    public void aff(boolean bl) {
        this.hbe = bl;
    }

    public final String cdq() {
        return SFAttributeTypes.adx(this.AttributeType);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" AttributeType='");
        stringBuilder.append(this.cdq());
        stringBuilder.append("' RequiredAttributeValue=");
        stringBuilder.append(this.hbe);
        return stringBuilder.toString();
    }

    @Override
    protected boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        boolean bl = this.hce.ioi().isy().gvx().ada(this.AttributeType);
        if (bl == this.hbe) {
            return true;
        }
        if (this.AttributeType == 10928) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_NEWBIE_PROTECTION_PREVENTS_SKILL;
            this.hcg = new nlg[1];
            this.hcg[0] = new nly(this.hce.ios());
        } else {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_WRONG;
            this.hcg = new nlg[3];
            this.hcg[0] = new nly(this.cdq());
            this.hcg[1] = new nlh(this.hbe);
            this.hcg[2] = new nlh(bl);
        }
        return false;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axd axd2 = (axd)axn2;
        axd2.ani(this.AttributeType);
        axd2.aff(this.hbe);
    }
}


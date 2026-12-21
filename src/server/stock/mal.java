// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class mal
extends lfn {
    private int AttributeType = 0;
    private boolean lEP = false;

    public mal() {
        this.kXG = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_BOOLEAN_VALUE_CONSTRAINT;
    }

    public int DY() {
        return this.AttributeType;
    }

    public void fU(int n2) {
        this.AttributeType = n2;
    }

    public boolean cuN() {
        return this.lEP;
    }

    public void pR(boolean bl2) {
        this.lEP = bl2;
    }

    public final String getAttributeName() {
        return nc.bg(this.AttributeType);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" AttributeType='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' RequiredAttributeValue=");
        stringBuilder.append(this.lEP);
        return stringBuilder.toString();
    }

    @Override
    protected boolean o() {
        this.bG = null;
        this.bH = null;
        boolean bl2 = this.ezX.aty().bWI().aup().pr(this.AttributeType);
        if (bl2 == this.lEP) {
            return true;
        }
        if (this.AttributeType == 10928) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_NEWBIE_PROTECTION_PREVENTS_SKILL;
            this.bH = new hbe[1];
            this.bH[0] = new lns(this.ezX.cdz());
        } else {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_VALUE_WRONG;
            this.bH = new hbe[3];
            this.bH[0] = new lns(this.getAttributeName());
            this.bH[1] = new gya(this.lEP);
            this.bH[2] = new gya(bl2);
        }
        return false;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        mal mal2 = (mal)lfn2;
        mal2.fU(this.AttributeType);
        mal2.pR(this.lEP);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class bty
extends lfn
implements anc {
    protected int aGI = 0;
    protected boolean cQP = false;

    public bty() {
        this.kXG = SFConstraintConstants$ConstraintTypes.EVENT_CONSTRAINT;
    }

    public final int getEventType() {
        return this.aGI;
    }

    public final void setEventType(int n2) {
        this.aGI = n2;
    }

    public boolean equals(Object object) {
        assert (this.ezX != null);
        if (object instanceof bty) {
            bty bty2 = (bty)object;
            if (this.ezX.gQ() == bty2.ckV().gQ() && this.aGI == bty2.getEventType()) {
                return true;
            }
        }
        return false;
    }

    public final String Wr() {
        return aid.dQ(this.aGI);
    }

    public void b(kcj kcj2) {
        this.bG = null;
        this.bH = null;
        if (kcj2 == null) {
            return;
        }
        if (this.aGI != kcj2.Type) {
            return;
        }
        this.cQP = true;
        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_EVENT_OCCURED;
    }

    @Override
    public final void nz() {
        assert (this.ezX.aty() != null);
        assert (this.ezX.aty().bWI() != null);
        this.cQP = false;
        this.ezX.aty().bWI().atM().a(this);
    }

    @Override
    public final void nA() {
        assert (this.ezX.aty() != null);
        assert (this.ezX.aty().bWI() != null);
        this.ezX.aty().bWI().atM().b(this);
    }

    @Override
    protected final boolean o() {
        return this.cQP;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        bty bty2 = (bty)lfn2;
        bty2.setEventType(this.aGI);
    }
}


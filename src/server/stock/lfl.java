// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public abstract class lfl
extends gsz {
    private List kXF = kvs.Il(2);

    public lfl(drx drx2) {
        super(drx2);
    }

    public final void c(int n2, SFGUID sFGUID, int n3) {
        this.a(n2, sFGUID, n3, true);
    }

    public final void a(int n2, SFGUID sFGUID, int n3, boolean bl2) {
        if (n2 <= 0) {
            dkh.c(5, "SFEventManagerCreature", "notifyEventOccured() EventType is invalid.");
            return;
        }
        if (sFGUID == null) {
            dkh.c(5, "SFEventManagerCreature", "notifyEventOccured() CauseObjectGUID is null.");
            return;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFEventManagerCreature", "notifyEventOccured() CauseResourceType is invalid.");
            return;
        }
        kcj kcj2 = new kcj();
        kcj2.Type = n2;
        kcj2.kjk = this.MessageDelegator.yx().TotalTime;
        kcj2.IW = sFGUID;
        kcj2.TargetObjectGUID = this.acg.getGUID();
        kcj2.NG = n3;
        kcj2.TargetResourceType = this.acg.br();
        this.a(kcj2, bl2);
    }

    public final void a(bty bty2) {
        assert (bty2 != null);
        assert (bty2.getEventType() > 0);
        if (this.kXF.contains(bty2)) {
            dkh.c(5, "SFEventManagerCreature", "registerEventConstraint() Constraint for skill '" + bty2.ckV().getName() + "' has already been registered: " + bty2);
            return;
        }
        this.kXF.add(bty2);
    }

    public final void b(bty bty2) {
        assert (bty2 != null);
        assert (bty2.getEventType() > 0);
        if (!this.kXF.contains(bty2)) {
            dkh.c(5, "SFEventManagerCreature", "unregisterEventConstraint() Constraint for skill '" + bty2.ckV().getName() + "' was not found: " + bty2);
            return;
        }
        this.kXF.remove(bty2);
    }

    protected final void f(kcj kcj2) {
        assert (kcj2 != null);
        if (this.kXF.isEmpty()) {
            return;
        }
        int n2 = this.kXF.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            bty bty2 = (bty)this.kXF.get(i2);
            if (bty2.getEventType() != kcj2.Type) continue;
            bty2.b(kcj2);
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public abstract class bsi
extends bsh {
    private List mtc = ner.dwb(2);

    public bsi(css css2) {
        super(css2);
    }

    public final void aab(int n, SFGUID sFGUID, int n2) {
        this.aaa(n, sFGUID, n2, true);
    }

    public final void aaa(int n, SFGUID sFGUID, int n2, boolean bl) {
        if (n <= 0) {
            nhv.aav(5, "SFEventManagerCreature", "notifyEventOccured() EventType is invalid.");
            return;
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFEventManagerCreature", "notifyEventOccured() CauseObjectGUID is null.");
            return;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFEventManagerCreature", "notifyEventOccured() CauseResourceType is invalid.");
            return;
        }
        bse bse2 = new bse();
        bse2.Type = n;
        bse2.mrz = this.MessageDelegator.fcs().TotalTime;
        bse2.hjk = sFGUID;
        bse2.TargetObjectGUID = this.msw.getGUID();
        bse2.hjl = n2;
        bse2.TargetResourceType = this.msw.getResourceType();
        this.aaa(bse2, bl);
    }

    public final void aaa(axy axy2) {
        assert (axy2 != null);
        assert (axy2.cfm() > 0);
        if (this.mtc.contains(axy2)) {
            nhv.aav(5, "SFEventManagerCreature", "registerEventConstraint() Constraint for skill '" + axy2.cem().ioq() + "' has already been registered: " + String.valueOf(axy2));
            return;
        }
        this.mtc.add(axy2);
    }

    public final void aab(axy axy2) {
        assert (axy2 != null);
        assert (axy2.cfm() > 0);
        if (!this.mtc.contains(axy2)) {
            nhv.aav(5, "SFEventManagerCreature", "unregisterEventConstraint() Constraint for skill '" + axy2.cem().ioq() + "' was not found: " + String.valueOf(axy2));
            return;
        }
        this.mtc.remove(axy2);
    }

    protected final void aae(bse bse2) {
        assert (bse2 != null);
        if (this.mtc.isEmpty()) {
            return;
        }
        int n = this.mtc.size();
        for (int i = 0; i < n; ++i) {
            axy axy2 = (axy)this.mtc.get(i);
            if (axy2.cfm() != bse2.Type) continue;
            axy2.aab(bse2);
        }
    }
}


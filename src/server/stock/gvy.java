// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class gvy
extends liu {
    private int hKm = -1;
    private boolean ba = false;
    private LinkedList hKn;
    private LinkedList hKo = kvs.cgD();

    public gvy() {
        super(SFPersistenceWorkerType.REQUEST_MULTIPLE_SAVES);
    }

    public void xJ(int n2) {
        int n3;
        Object object;
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerRequestMultipleSaves", "setMaxPending: Can't set MaxPending while working");
            assert (false);
            return;
        }
        this.hKm = n2;
        if (this.hKo.size() > this.hKm) {
            object = this.hKo.iterator();
            for (n3 = this.hKo.size() - this.hKm; n3 > 0; --n3) {
                est est2 = (est)object.next();
                object.remove();
                this.b(est2);
            }
        }
        if (this.hKo.size() < this.hKm) {
            for (n3 = this.hKm - this.hKo.size(); n3 > 0; --n3) {
                object = (est)this.c(new est());
                this.hKo.add(object);
            }
        }
    }

    public void l(SFGUID[] sFGUIDArray) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerRequestMultipleSaves", "setTargets: Can't set targets while working");
            assert (false);
            return;
        }
        this.hKn = kvs.cgD();
        if (sFGUIDArray != null) {
            for (SFGUID sFGUID : sFGUIDArray) {
                this.hKn.add(sFGUID);
            }
        }
    }

    public void l(Collection collection) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerRequestMultipleSaves", "setTargets: Can't set targets while working");
            assert (false);
            return;
        }
        this.hKn = kvs.cgD();
        this.hKn.addAll(collection);
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
        }
        est est2 = (est)jqk2;
        this.hKo.add(est2);
        this.z();
    }

    @Override
    protected void x() {
        this.ba = false;
    }

    @Override
    protected void y() {
        if (this.hKm <= 0) {
            this.pI("MaxPending isn't set");
            return;
        }
        if (this.hKn == null) {
            this.pI("Targets aren't set");
            return;
        }
        if (this.hKn.isEmpty()) {
            this.pI(null);
            return;
        }
        this.z();
    }

    private void z() {
        while (!this.hKo.isEmpty() && this.hKn != null && !this.hKn.isEmpty()) {
            est est2 = (est)this.hKo.pollFirst();
            SFGUID sFGUID = (SFGUID)this.hKn.pollFirst();
            if (this.hKn.isEmpty()) {
                this.hKn = null;
            }
            est2.c(sFGUID);
            this.d(est2);
        }
        if (this.hKn == null && !this.cms()) {
            this.pI(this.ba ? "Child Error" : null);
        }
    }
}


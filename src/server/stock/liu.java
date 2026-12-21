// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public abstract class liu
extends jqk {
    private List llh;

    public liu(SFPersistenceWorkerType sFPersistenceWorkerType) {
        super(sFPersistenceWorkerType);
    }

    @Override
    public String toString() {
        String string = super.toString();
        string = this.llh != null ? string + " ChildWorkers " + this.llh.size() : string + " ChildWorkers none";
        return string;
    }

    public final void KM(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append(' ');
        }
        String string = stringBuilder.toString();
        dkh.c(1, "SFCombinedPersistenceWorker", "displayRecursive: " + stringBuilder + this);
        for (int i3 = 0; i3 < this.cmr(); ++i3) {
            jqk jqk2 = this.KN(i3);
            if (jqk2 instanceof liu) {
                ((liu)jqk2).KM(n2 + 2);
                continue;
            }
            dkh.c(1, "SFCombinedPersistenceWorker", "displayRecursive:   " + stringBuilder + jqk2);
        }
    }

    protected final void d(jqk jqk2) {
        if (!this.bTA()) {
            dkh.c(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "startChildWorker: Not working");
            assert (false);
            return;
        }
        if (jqk2.bTA()) {
            dkh.c(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "startChildWorker: Child already working");
            assert (false);
            return;
        }
        if (this.llh == null) {
            this.llh = kvs.cgy();
        }
        this.llh.add(jqk2);
        jqk2.jOc = this;
        jqk2.start();
    }

    protected final int cmr() {
        if (this.llh == null) {
            return 0;
        }
        return this.llh.size();
    }

    protected final jqk KN(int n2) {
        return (jqk)this.llh.get(n2);
    }

    protected final boolean cms() {
        return this.cmr() > 0;
    }

    @Override
    protected void pI(String string) {
        if (this.cmr() != 0) {
            dkh.c(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "workCompleted: Still have active child workers");
            assert (false);
            return;
        }
        super.pI(string);
    }

    protected abstract void a(jqk var1, boolean var2);

    final void g(jqk jqk2) {
        if (!this.bTA()) {
            dkh.c(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "notifyChildCompleted: Not working. Child: " + jqk2);
            assert (false);
            return;
        }
        if (!this.llh.remove(jqk2)) {
            dkh.c(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "notifyChildCompleted: Couldn't find Child " + jqk2);
            assert (false);
            return;
        }
        if (jqk2.bTC()) {
            dkh.c(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "notifyChildCompleted: Child " + jqk2 + " completed with error " + jqk2.bTD());
        }
        jqk2.jOc = null;
        this.a(jqk2, jqk2.bTC());
    }
}


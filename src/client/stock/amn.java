// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public abstract class amn
extends amt {
    private List faj;

    public amn(SFPersistenceWorkerType sFPersistenceWorkerType) {
        super(sFPersistenceWorkerType);
    }

    @Override
    public String toString() {
        Object object = super.toString();
        object = this.faj != null ? (String)object + " ChildWorkers " + this.faj.size() : (String)object + " ChildWorkers none";
        return object;
    }

    public final void aiq(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            stringBuilder.append(' ');
        }
        String string = stringBuilder.toString();
        nhv.aav(1, "SFCombinedPersistenceWorker", "displayRecursive: " + String.valueOf(stringBuilder) + String.valueOf(this));
        for (int i = 0; i < this.blc(); ++i) {
            amt amt2 = this.air(i);
            if (amt2 instanceof amn) {
                ((amn)amt2).aiq(n + 2);
                continue;
            }
            nhv.aav(1, "SFCombinedPersistenceWorker", "displayRecursive:   " + String.valueOf(stringBuilder) + String.valueOf(amt2));
        }
    }

    protected final void aaa(amt amt2) {
        if (!this.bmc()) {
            nhv.aav(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "startChildWorker: Not working");
            assert (false);
            return;
        }
        if (amt2.bmc()) {
            nhv.aav(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "startChildWorker: Child already working");
            assert (false);
            return;
        }
        if (this.faj == null) {
            this.faj = ner.rzj();
        }
        this.faj.add(amt2);
        amt2.ffw = this;
        amt2.bmb();
    }

    protected final int blc() {
        if (this.faj == null) {
            return 0;
        }
        return this.faj.size();
    }

    protected final amt air(int n) {
        return (amt)this.faj.get(n);
    }

    protected final boolean bld() {
        return this.blc() > 0;
    }

    @Override
    public void adx(String string) {
        if (this.blc() != 0) {
            nhv.aav(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "workCompleted: Still have active child workers");
            assert (false);
            return;
        }
        super.adx(string);
    }

    protected abstract void aaa(amt var1, boolean var2);

    final void aab(amt amt2) {
        if (!this.bmc()) {
            nhv.aav(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "notifyChildCompleted: Not working. Child: " + String.valueOf(amt2));
            assert (false);
            return;
        }
        if (!this.faj.remove(amt2)) {
            nhv.aav(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "notifyChildCompleted: Couldn't find Child " + String.valueOf(amt2));
            assert (false);
            return;
        }
        if (amt2.bme()) {
            nhv.aav(5, "SFPersistenceWorker(" + this.getClass().getSimpleName() + ")", "notifyChildCompleted: Child " + String.valueOf(amt2) + " completed with error " + amt2.bmf());
        }
        amt2.ffw = null;
        this.aaa(amt2, amt2.bme());
    }
}


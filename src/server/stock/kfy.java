// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class kfy
extends liu {
    private LinkedList aY = kvs.cgD();
    private LinkedList Xn = kvs.cgD();
    private boolean ba;

    public void o(Collection collection) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadAllLocalStorage", "setLocalStorageGUIDs: Can't set local storage GUIDs while working");
            assert (false);
            return;
        }
        this.aY.addAll(collection);
    }

    public kfy() {
        super(SFPersistenceWorkerType.LOAD_ALL_LOCAL_STORAGE);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i2 = 0; i2 < 10; ++i2) {
            this.Xn.add(this.c(new axa()));
        }
    }

    @Override
    public void cleanUp() {
        for (axa axa2 : this.Xn) {
            this.b(axa2);
        }
        this.Xn.clear();
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
            if (jqk2 instanceof axa) {
                axa axa2 = (axa)jqk2;
                this.Xn.add(axa2);
            }
        } else {
            axa axa3 = (axa)jqk2;
            this.Xn.add(axa3);
        }
        this.z();
    }

    @Override
    protected void x() {
        this.ba = false;
    }

    @Override
    protected void y() {
        this.z();
    }

    private final void z() {
        if (!this.ba) {
            while (!this.Xn.isEmpty() && !this.aY.isEmpty()) {
                axa axa2 = (axa)this.Xn.pollFirst();
                axa2.ci((SFGUID)this.aY.pollFirst());
                this.d(axa2);
            }
        }
        if (this.ba) {
            if (this.Xn.size() == 10) {
                this.pI("Child Error");
            }
            return;
        }
        if (!this.aY.isEmpty()) {
            return;
        }
        if (this.Xn.size() < 10) {
            return;
        }
        this.pI(this.ba ? "Child Error" : null);
    }
}


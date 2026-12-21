// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class lqz
extends liu {
    private LinkedList aY = kvs.cgD();
    private LinkedList lsA = kvs.cgD();
    private boolean ba;

    public lqz() {
        super(SFPersistenceWorkerType.LOAD_ALL_CLAN_COMPONENTS);
    }

    public void r(Collection collection) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadAllClanComponents", "setClanComponentGUIDs: Can't set GUIDs while working");
            assert (false);
            return;
        }
        this.aY.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i2 = 0; i2 < 40; ++i2) {
            this.lsA.add(this.c(new gcq()));
        }
    }

    @Override
    public void cleanUp() {
        for (gcq gcq2 : this.lsA) {
            this.b(gcq2);
        }
        this.lsA.clear();
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
        } else {
            this.lsA.add((gcq)jqk2);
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
            while (!this.lsA.isEmpty() && !this.aY.isEmpty()) {
                gcq gcq2 = (gcq)this.lsA.pollFirst();
                gcq2.aK((SFGUID)this.aY.pollFirst());
                this.d(gcq2);
            }
        }
        if (this.lsA.size() == 40 && (this.ba || this.aY.isEmpty())) {
            this.pI(this.ba ? "Child Error" : null);
        }
    }
}


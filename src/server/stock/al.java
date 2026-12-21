// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class al
extends liu {
    private LinkedList aY = kvs.cgD();
    private LinkedList aZ = kvs.cgD();
    private boolean ba;

    public al() {
        super(SFPersistenceWorkerType.LOAD_ALL_CLAN_CONQUESTS);
    }

    public void a(Collection collection) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadAllClanConquests", "setClanConquestGUIDs: can't set clan Conquest GUIDs while working");
            assert (false);
            return;
        }
        this.aY.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i2 = 0; i2 < 40; ++i2) {
            this.aZ.add(this.c(new abi()));
        }
    }

    @Override
    public void cleanUp() {
        for (abi abi2 : this.aZ) {
            this.b(abi2);
        }
        this.aZ.clear();
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
        } else {
            this.aZ.add((abi)jqk2);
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
            while (!this.aZ.isEmpty() && !this.aY.isEmpty()) {
                abi abi2 = (abi)this.aZ.pollFirst();
                abi2.aK((SFGUID)this.aY.pollFirst());
                this.d(abi2);
            }
        }
        if (this.aZ.size() == 40 && (this.ba || this.aY.isEmpty())) {
            this.pI(this.ba ? "Child Error" : null);
        }
    }
}


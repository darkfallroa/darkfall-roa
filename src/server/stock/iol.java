// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class iol
extends liu {
    private Set dYd;
    private LinkedList jaz;
    private LinkedList jaA = kvs.cgD();
    private boolean ba;
    private final int dXV;

    public iol(int n2) {
        super(SFPersistenceWorkerType.SAVE_ALL_CHARACTERS);
        this.dXV = n2;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.jaA.isEmpty()) {
            for (int i2 = 0; i2 < 10; ++i2) {
                this.jaA.add(this.c(new jsf()));
            }
        }
    }

    @Override
    public void cleanUp() {
        for (jsf jsf2 : this.jaA) {
            this.b(jsf2);
        }
        super.cleanUp();
    }

    private final void bHV() {
        while (!this.jaA.isEmpty() && !this.jaz.isEmpty()) {
            SFGUID sFGUID = (SFGUID)this.jaz.pollFirst();
            kof kof2 = this.MessageDelegator.aKm().bkz().br(sFGUID);
            if (kof2 == null || !(kof2 instanceof jis)) {
                dkh.c(5, "SFPersistenceWorkerSaveAllPSO", "saveMore(): Object with GUID " + sFGUID + " isn't a valid PSO");
                continue;
            }
            jsf jsf2 = (jsf)this.jaA.pollFirst();
            jsf2.a((jis)kof2, false, true);
            this.d(jsf2);
        }
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
        }
        this.jaA.add((jsf)jqk2);
        this.bHV();
        if (!this.cms()) {
            this.pI(this.ba ? "Child Error" : null);
        }
    }

    @Override
    protected void x() {
        this.dYd = null;
        this.jaz = null;
        this.ba = false;
    }

    @Override
    protected void y() {
        int n2 = 50000 + this.dXV * 10000;
        int n3 = n2 + 10000;
        this.dYd = kvs.cgK();
        this.jaz = kvs.cgD();
        for (int i2 = n2; i2 < n3; ++i2) {
            SFGUID sFGUID = new SFGUID(this.getGUID().getNodeID(), i2, SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.persistenceID());
            kof kof2 = this.MessageDelegator.aKm().bkz().br(sFGUID);
            if (kof2 == null || !(kof2 instanceof jis)) continue;
            this.dYd.add(sFGUID);
        }
        this.jaz.addAll(this.dYd);
        this.bHV();
        if (!this.cms()) {
            this.pI(this.ba ? "Child Error" : null);
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class gyx
extends liu {
    private LinkedList hOp = kvs.cgD();
    private LinkedList hOq = kvs.cgD();
    private LinkedList hOr = kvs.cgD();
    private LinkedList hOs = kvs.cgD();
    private boolean ba = false;

    public gyx() {
        super(SFPersistenceWorkerType.LOAD_ALL_CLANS);
    }

    public void m(Collection collection) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadAllClans", "setClanGUIDs: Can't set clan GUIDs while working");
            assert (false);
            return;
        }
        this.hOp.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        while (this.hOr.size() < 120) {
            lxa lxa2 = (lxa)this.c(new lxa());
            this.hOr.add(lxa2);
        }
    }

    @Override
    public void cleanUp() {
        for (jqk jqk2 : this.hOr) {
            this.b(jqk2);
        }
        this.hOr.clear();
        for (jqk jqk2 : this.hOs) {
            this.b(jqk2);
        }
        this.hOs.clear();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
        }
        if (jqk2 instanceof lxa) {
            lxa lxa2 = (lxa)jqk2;
            if (!bl2) {
                this.hOq.add(new gms(lxa2.crE(), lxa2.crF()));
            }
            this.hOr.add(lxa2);
        } else if (jqk2 instanceof aor) {
            aor aor2 = (aor)jqk2;
            this.hOs.add((aor)jqk2);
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

    private void z() {
        if (!this.ba) {
            jqk jqk2;
            int n2 = 0;
            while (!this.hOp.isEmpty() && !this.hOr.isEmpty()) {
                jqk2 = (lxa)this.hOr.pollFirst();
                ((lxa)jqk2).nc((SFGUID)this.hOp.pollFirst());
                this.d(jqk2);
                if (++n2 < 2 || !this.cms()) continue;
                break;
            }
            while (!this.hOq.isEmpty() && !this.hOs.isEmpty()) {
                jqk2 = (aor)this.hOs.pollFirst();
                gms gms2 = (gms)this.hOq.pollFirst();
                ((aor)jqk2).bA(new SFGUID(((w)gms2.fGJ).L.getNodeID(), bvd.cZd.getObjectSpaceGUID(), bvd.cZd.getObjectGUID()));
                ((aor)jqk2).a((dox)gms2.fGJ, (SFGUID)gms2.fGI);
                this.d(jqk2);
            }
        }
        if (!this.cms()) {
            this.pI(this.ba ? "Child error" : null);
        }
    }
}


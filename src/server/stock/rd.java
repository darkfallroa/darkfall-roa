// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class rd
extends etv {
    private Map LK;
    private int LL = 0;

    public rd() {
        super(SFPersistenceWorkerType.REMOVE_PHYSICAL_OBJECTS);
    }

    public final void a(boolean bl2, lwx ... lwxArray) {
        if (this.LK == null) {
            this.LK = kvs.cgJ();
        }
        this.a(bl2, lwxArray, this.LK);
    }

    private final void a(boolean bl2, lwx[] lwxArray, Map map2) {
        int n2 = this.getGUID().getNodeID();
        for (lwx lwx2 : lwxArray) {
            if (bl2 && lwx2.Mb.getNodeID() == n2) continue;
            Set set = (Set)map2.get(lwx2.Mb.getNodeID());
            if (set == null) {
                set = kvs.cgA();
                map2.put(lwx2.Mb.getNodeID(), set);
            }
            set.add(lwx2.Mb);
            if (lwx2.lAa == null) continue;
            this.a(bl2, lwx2.lAa, map2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7174: {
                this.a((doz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void x() {
        this.LK = null;
        this.LL = 0;
    }

    @Override
    protected void y() {
        if (this.LK == null) {
            this.pI("GUIDs is null");
            assert (false);
            return;
        }
        for (Integer n2 : this.LK.keySet()) {
            ey ey2 = (ey)this.MessageDelegator.a(7173, this.getGUID(), bvd.i(bvd.cEh, n2));
            Set set = (Set)this.LK.get(n2);
            ey2.ie = set.toArray(new SFGUID[set.size()]);
            this.MessageDelegator.d(ey2);
            ++this.LL;
        }
        if (this.LL == 0) {
            this.pI(null);
        }
    }

    private final void a(doz doz2) {
        if (!this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerRemovePhysicalObjects", "handlePersistenceManagerItemRemovalResponse(): Not working");
            assert (false);
            return;
        }
        --this.LL;
        if (this.LL <= 0) {
            this.pI(null);
        }
    }
}


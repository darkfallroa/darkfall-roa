// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dlp
extends esw {
    private final kez aFA;
    private Map evi = kvs.cgz();
    private Map evj = kvs.cgz();
    private int jV = 1;

    public dlp(kez kez2) {
        this.aFA = kez2;
    }

    public void a(ko ko2, boolean bl2, boolean bl3) {
        if (ko2 == null) {
            dkh.c(5, "SFClientEngineRelationManager", "addClientEngineRelation() RSO is null.");
            return;
        }
        if (!bl2 && bl2 == bl3) {
            dkh.c(5, "SFClientEngineRelationManager", "addClientEngineRelation() CreateStartPointObserver == CreateEndPointObserver == false");
            return;
        }
        if (this.evi.containsKey(ko2.getGUID())) {
            dkh.c(5, "SFClientEngineRelationManager", "addClientEngineRelation() RelationStateObject " + ko2.getGUID() + " is already added to the map.");
            assert (false);
            return;
        }
        gs gs2 = new gs();
        gs2.lq = ko2;
        this.evi.put(ko2.getGUID(), gs2);
        if (bl2) {
            gs2.lr = this.jV++;
            this.evj.put(gs2.lr, gs2);
            this.f(gs2.lr, ko2.rG());
        }
        if (bl3) {
            if (this.GUID.getNodeID() != ko2.rH().getNodeID()) {
                ko2.F(true);
                if (gs2.eW()) {
                    this.aFA.a(gs2.lq);
                    this.fw(gs2.lq.getGUID());
                }
            } else {
                gs2.ls = this.jV++;
                this.evj.put(gs2.ls, gs2);
                this.f(gs2.ls, ko2.rH());
            }
        }
    }

    public boolean fv(SFGUID sFGUID) {
        return this.evi.containsKey(sFGUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 12294: {
                this.a((kae)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void fw(SFGUID sFGUID) {
        gs gs2 = (gs)this.evi.remove(sFGUID);
        if (gs2 == null) {
            dkh.c(5, "SFClientEngineRelationManager", "removeClientEngineRelation() RelationStateObject " + sFGUID + " was not found.");
            return;
        }
        gs2.lq = null;
    }

    private void a(kae kae2) {
        if (kae2.ac() == -1) {
            dkh.c(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() MessageTag is invalid.");
            return;
        }
        if (kae2.jXC == null) {
            dkh.c(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() ObservedObjectGUID is null.");
            return;
        }
        int n2 = kae2.ac();
        gs gs2 = (gs)this.evj.remove(n2);
        if (gs2 == null) {
            dkh.c(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() No relationinfo mapped to messagetag " + n2);
            dkh.c(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() ObjectGUID=" + kae2.jXC);
            return;
        }
        if (gs2.lr == n2) {
            gs2.lr = 0;
        } else if (gs2.ls == n2) {
            gs2.ls = 0;
        } else {
            dkh.c(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() Invalid messagetag provided: " + n2);
            dkh.c(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() StartPointMessageTag=" + gs2.lr + " EndPointMessageTag=" + gs2.ls);
            return;
        }
        if (gs2.eW()) {
            this.aFA.a(gs2.lq);
            this.fw(gs2.lq.getGUID());
        }
    }

    private void f(int n2, SFGUID sFGUID) {
        assert (n2 != -1);
        assert (sFGUID != null);
        kz kz2 = (kz)this.MessageDelegator.a(12292, this.GUID, sFGUID.getOSGUID());
        kz2.j(n2);
        kz2.ri = 2;
        kz2.rj = sFGUID;
        this.MessageDelegator.w(kz2);
    }
}


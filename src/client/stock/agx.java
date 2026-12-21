// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class agx
extends cgf {
    private final alg dfl;
    private Map dfm = ner.rzk();
    private Map dfn = ner.rzk();
    private int dah = 1;

    public agx(alg alg2) {
        this.dfl = alg2;
    }

    public void aaa(auo auo2, boolean bl, boolean bl2) {
        if (auo2 == null) {
            nhv.aav(5, "SFClientEngineRelationManager", "addClientEngineRelation() RSO is null.");
            return;
        }
        if (!bl && bl == bl2) {
            nhv.aav(5, "SFClientEngineRelationManager", "addClientEngineRelation() CreateStartPointObserver == CreateEndPointObserver == false");
            return;
        }
        if (this.dfm.containsKey(auo2.cci())) {
            nhv.aav(5, "SFClientEngineRelationManager", "addClientEngineRelation() RelationStateObject " + String.valueOf(auo2.cci()) + " is already added to the map.");
            assert (false);
            return;
        }
        ajo ajo2 = new ajo();
        ajo2.eez = auo2;
        this.dfm.put(auo2.cci(), ajo2);
        if (bl) {
            ajo2.efa = this.dah++;
            this.dfn.put(ajo2.efa, ajo2);
            this.aac(ajo2.efa, auo2.ccb());
        }
        if (bl2) {
            if (this.GUID.getNodeID() != auo2.ccc().getNodeID()) {
                auo2.aey(true);
                if (ajo2.bds()) {
                    this.dfl.aaa(ajo2.eez);
                    this.acr(ajo2.eez.cci());
                }
            } else {
                ajo2.efb = this.dah++;
                this.dfn.put(ajo2.efb, ajo2);
                this.aac(ajo2.efb, auo2.ccc());
            }
        }
    }

    public boolean acq(SFGUID sFGUID) {
        return this.dfm.containsKey(sFGUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12294: {
                this.aaa((get)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void acr(SFGUID sFGUID) {
        ajo ajo2 = (ajo)this.dfm.remove(sFGUID);
        if (ajo2 == null) {
            nhv.aav(5, "SFClientEngineRelationManager", "removeClientEngineRelation() RelationStateObject " + String.valueOf(sFGUID) + " was not found.");
            return;
        }
        ajo2.eez = null;
    }

    private void aaa(get get2) {
        if (get2.hqo() == -1) {
            nhv.aav(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() MessageTag is invalid.");
            return;
        }
        if (get2.aixj == null) {
            nhv.aav(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() ObservedObjectGUID is null.");
            return;
        }
        int n = get2.hqo();
        ajo ajo2 = (ajo)this.dfn.remove(n);
        if (ajo2 == null) {
            nhv.aav(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() No relationinfo mapped to messagetag " + n);
            nhv.aav(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() ObjectGUID=" + String.valueOf(get2.aixj));
            return;
        }
        if (ajo2.efa == n) {
            ajo2.efa = 0;
        } else if (ajo2.efb == n) {
            ajo2.efb = 0;
        } else {
            nhv.aav(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() Invalid messagetag provided: " + n);
            nhv.aav(5, "SFClientEngineRelationManager", "handleObserveStatusMessage() StartPointMessageTag=" + ajo2.efa + " EndPointMessageTag=" + ajo2.efb);
            return;
        }
        if (ajo2.bds()) {
            this.dfl.aaa(ajo2.eez);
            this.acr(ajo2.eez.cci());
        }
    }

    private void aac(int n, SFGUID sFGUID) {
        assert (n != -1);
        assert (sFGUID != null);
        gep gep2 = (gep)this.MessageDelegator.aap(12292, this.GUID, sFGUID.getOSGUID());
        gep2.blt(n);
        gep2.aake = 2;
        gep2.aakf = sFGUID;
        this.MessageDelegator.abd(gep2);
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class app
extends amu {
    private mcc[] fun;
    private Map fuo = ner.rzt();
    private int fup = 0;
    private String fte;

    public app() {
        super(SFPersistenceWorkerType.COLLECT_INVENTORY_ATTRIBUTES);
    }

    public void aaa(mcc ... mccArray) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerCollectInventoryAttributes", "setInventoryItems: Can't set inventory items while working");
            assert (false);
            return;
        }
        this.fun = mccArray;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7172: {
                this.aaa((ght)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void bmk() {
        this.fuo.clear();
        this.fup = 0;
        this.fte = null;
    }

    @Override
    protected void bmj() {
        if (this.fun == null) {
            this.adx("InventoryItems is null");
            return;
        }
        if (this.fun.length == 0) {
            this.adx(null);
            return;
        }
        for (mcc object : this.fun) {
            this.aac(object);
        }
        for (Integer n : this.fuo.keySet()) {
            apq apq2 = (apq)this.fuo.get(n);
            ghs ghs2 = (ghs)this.MessageDelegator.aap(7171, this.getGUID(), new SFGUID(n, net.tzr.getObjectSpaceGUID(), net.tzr.getObjectGUID()));
            ghs2.aihv = apq2.fur.keySet().toArray(new SFGUID[apq2.fur.size()]);
            this.MessageDelegator.abc(ghs2);
            ++this.fup;
        }
    }

    private final void aaa(ght ght2) {
        apq apq2 = (apq)this.fuo.get(ght2.aej().getNodeID());
        if (apq2 == null) {
            this.fte = "Got item attribute response from unexpected node " + ght2.aej().getNodeID();
            nhv.aav(5, "SFPersistenceWorkerCollectInventoryAttributes", "handlePersistenceManagerItemAttributeResponseMessage: " + this.fte);
        } else {
            for (int i = 0; i < ght2.ajct.length; ++i) {
                apq2.fur.put(ght2.ajct[i].GUID, ght2.ajct[i].caq);
            }
        }
        --this.fup;
        if (this.fup > 0) {
            return;
        }
        for (mcc mcc2 : this.fun) {
            this.aab(mcc2);
        }
        this.adx(this.fte);
    }

    private final void aab(mcc mcc2) {
        if (mcc2.ili.getNodeID() != this.getGUID().getNodeID()) {
            apq apq2 = (apq)this.fuo.get(mcc2.ili.getNodeID());
            if (apq2 == null) {
                nhv.aav(5, "SFPersistenceWorkerWriteOnlineCharacterData", "updateItemFromAttributeRequestMap: Missing AttributeRequestForNode with nodeid " + mcc2.ili.getNodeID() + " for item " + String.valueOf(mcc2));
            } else {
                afm[] afmArray = (afm[])apq2.fur.remove(mcc2.ili);
                if (afmArray == null) {
                    nhv.aav(5, "SFPersistenceWorkerWriteOnlineCharacterData", "updateItemFromAttributeRequestMap: Missing attributes for item " + String.valueOf(mcc2));
                } else {
                    if (mcc2.caq != null) {
                        nhv.aav(5, "SFPersistenceWorkerWriteOnlineCharacterData", "updateItemFromAttributeRequestMap: Overwriting attributes for item " + String.valueOf(mcc2));
                    }
                    mcc2.caq = afmArray;
                }
                if (apq2.fur.isEmpty()) {
                    this.fuo.remove(mcc2.ili.getNodeID());
                }
            }
        }
        if (mcc2.bjda != null) {
            for (int i = 0; i < mcc2.bjda.length; ++i) {
                this.aab(mcc2.bjda[i]);
            }
        }
    }

    private final void aac(mcc mcc2) {
        if (mcc2.ili.getNodeID() != this.getGUID().getNodeID()) {
            apq apq2 = (apq)this.fuo.get(mcc2.ili.getNodeID());
            if (apq2 == null) {
                apq2 = new apq(this);
                apq2.NodeID = mcc2.ili.getNodeID();
                this.fuo.put(apq2.NodeID, apq2);
            }
            apq2.fur.put(mcc2.ili, null);
        }
        if (mcc2.bjda != null) {
            for (int i = 0; i < mcc2.bjda.length; ++i) {
                this.aac(mcc2.bjda[i]);
            }
        }
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jfh
extends etv {
    private lwx[] hgg;
    private Map jxN = kvs.cgJ();
    private int jxO = 0;
    private String ml;

    public jfh() {
        super(SFPersistenceWorkerType.COLLECT_INVENTORY_ATTRIBUTES);
    }

    public void a(lwx ... lwxArray) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerCollectInventoryAttributes", "setInventoryItems: Can't set inventory items while working");
            assert (false);
            return;
        }
        this.hgg = lwxArray;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7172: {
                this.a((bco)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void x() {
        this.jxN.clear();
        this.jxO = 0;
        this.ml = null;
    }

    @Override
    protected void y() {
        if (this.hgg == null) {
            this.pI("InventoryItems is null");
            return;
        }
        if (this.hgg.length == 0) {
            this.pI(null);
            return;
        }
        for (lwx object : this.hgg) {
            this.d(object);
        }
        for (Integer n2 : this.jxN.keySet()) {
            uy uy2 = (uy)this.jxN.get(n2);
            fou fou2 = (fou)this.MessageDelegator.a(7171, this.getGUID(), new SFGUID(n2, bvd.cEh.getObjectSpaceGUID(), bvd.cEh.getObjectGUID()));
            fou2.ie = uy2.Tj.keySet().toArray(new SFGUID[uy2.Tj.size()]);
            this.MessageDelegator.d(fou2);
            ++this.jxO;
        }
    }

    private final void a(bco bco2) {
        uy uy2 = (uy)this.jxN.get(bco2.cC().getNodeID());
        if (uy2 == null) {
            this.ml = "Got item attribute response from unexpected node " + bco2.cC().getNodeID();
            dkh.c(5, "SFPersistenceWorkerCollectInventoryAttributes", "handlePersistenceManagerItemAttributeResponseMessage: " + this.ml);
        } else {
            for (int i2 = 0; i2 < bco2.bxY.length; ++i2) {
                uy2.Tj.put(bco2.bxY[i2].GUID, bco2.bxY[i2].jZ);
            }
        }
        --this.jxO;
        if (this.jxO > 0) {
            return;
        }
        for (lwx lwx2 : this.hgg) {
            this.c(lwx2);
        }
        this.pI(this.ml);
    }

    private final void c(lwx lwx2) {
        if (lwx2.Mb.getNodeID() != this.getGUID().getNodeID()) {
            uy uy2 = (uy)this.jxN.get(lwx2.Mb.getNodeID());
            if (uy2 == null) {
                dkh.c(5, "SFPersistenceWorkerWriteOnlineCharacterData", "updateItemFromAttributeRequestMap: Missing AttributeRequestForNode with nodeid " + lwx2.Mb.getNodeID() + " for item " + lwx2);
            } else {
                dsy[] dsyArray = (dsy[])uy2.Tj.remove(lwx2.Mb);
                if (dsyArray == null) {
                    dkh.c(5, "SFPersistenceWorkerWriteOnlineCharacterData", "updateItemFromAttributeRequestMap: Missing attributes for item " + lwx2);
                } else {
                    if (lwx2.jZ != null) {
                        dkh.c(5, "SFPersistenceWorkerWriteOnlineCharacterData", "updateItemFromAttributeRequestMap: Overwriting attributes for item " + lwx2);
                    }
                    lwx2.jZ = dsyArray;
                }
                if (uy2.Tj.isEmpty()) {
                    this.jxN.remove(lwx2.Mb.getNodeID());
                }
            }
        }
        if (lwx2.lAa != null) {
            for (int i2 = 0; i2 < lwx2.lAa.length; ++i2) {
                this.c(lwx2.lAa[i2]);
            }
        }
    }

    private final void d(lwx lwx2) {
        if (lwx2.Mb.getNodeID() != this.getGUID().getNodeID()) {
            uy uy2 = (uy)this.jxN.get(lwx2.Mb.getNodeID());
            if (uy2 == null) {
                uy2 = new uy(this, null);
                uy2.NodeID = lwx2.Mb.getNodeID();
                this.jxN.put(uy2.NodeID, uy2);
            }
            uy2.Tj.put(lwx2.Mb, null);
        }
        if (lwx2.lAa != null) {
            for (int i2 = 0; i2 < lwx2.lAa.length; ++i2) {
                this.d(lwx2.lAa[i2]);
            }
        }
    }
}


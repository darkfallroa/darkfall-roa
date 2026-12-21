// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class hzx
extends epa {
    private static final int iHv = 5;
    private static final int hgt = 10;
    private itz iHw = null;
    private ft[] ctM = null;
    private SFGUID iHx = null;
    private int iHy = 0;
    private buk iHz = null;
    private buk[] cJx = null;
    private final boolean iHA = false;
    private int iHB = 0;
    private int iHC = 0;

    public hzx() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.EQUIPMENT_CREATOR;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFEquipmentCreatorFO", "doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9229) {
            dkh.c(5, "SFEquipmentCreatorFO", "doFunction() Invalid message received: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.iHw = (itz)ayz2;
        this.ctM = this.iHw.ctM;
        if (this.ctM == null || this.ctM.length == 0) {
            dkh.c(5, "SFEquipmentCreatorFO", "doFunction() EquipmentItems array is null or empty.");
            this.aAC();
            return;
        }
        this.iHx = this.gi(this.iHw.TargetObjectGUID);
        if (this.iHx == null) {
            dkh.c(5, "SFEquipmentCreatorFO", "doFunction() TargetObjectInventoryGUID is null.");
            this.aAC();
            return;
        }
        this.iHy = this.gj(this.iHw.TargetObjectGUID);
        if (this.iHy <= 0) {
            dkh.c(5, "SFEquipmentCreatorFO", "doFunction() TargetObjectResourceType is invalid.");
            this.aAC();
            return;
        }
        if (this.iHw.jhq && !this.iHw.ctN) {
            int n3 = this.ctM.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (this.ctM[i2].ResourceType <= 0) {
                    dkh.c(5, "SFEquipmentCreatorFO", "doFunction() ResourceType " + i2 + " is invalid.");
                    continue;
                }
                int n4 = 0;
                n4 = this.ctM[i2].jW <= 0 ? lft.Jm(this.ctM[i2].ResourceType) : this.ctM[i2].jW;
                this.b(this.iHx, 10 + i2, this.ctM[i2].ResourceType, n4);
            }
            return;
        }
        this.cJx = new buk[this.ctM.length];
        if (this.iHw.ctN) {
            this.b(5, lft.lcy, this.iHw.TargetObjectGUID, 1);
        }
        int n5 = this.ctM.length;
        for (int i3 = 0; i3 < n5; ++i3) {
            if (this.ctM[i3].ResourceType <= 0) {
                dkh.c(5, "SFEquipmentCreatorFO", "doFunction() ResourceType " + i3 + " is invalid.");
                continue;
            }
            if (this.iHw.ctO) {
                this.b(10 + i3, this.ctM[i3].ResourceType, bvd.cVs, this.ctM[i3].jW);
                continue;
            }
            this.b(10 + i3, this.ctM[i3].ResourceType, this.iHw.TargetObjectGUID, this.ctM[i3].jW);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 11266: {
                this.a((irc)sFMessageBase);
                break;
            }
            case 7946: {
                this.a((kvq)sFMessageBase);
                break;
            }
            case 7994: {
                this.a((bpj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void bAb() {
        assert (this.ctM.length == this.cJx.length);
        int n2 = this.ctM.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.cJx[i2] == null || !this.ctM[i2].jX) continue;
            cex cex2 = (cex)ResourceTree.pi(this.ctM[i2].ResourceType);
            if (cex2.zt()) {
                this.f(this.iHx, i2, this.cJx[i2].getGUID());
                ++this.iHC;
                continue;
            }
            dkh.c(5, "SFEquipmentCreatorFO", "attachEquipmentItems() Resource '" + this.ctM[i2].getResourceName() + "' can't be attached.");
        }
        if (this.iHC == 0) {
            if (this.iHw.Cq()) {
                this.a(this.iHw, true);
            }
            this.aAC();
        }
    }

    private void bAc() {
        assert (this.iHB == this.ctM.length);
        if (this.cJx == null) {
            if (this.iHw.Cq()) {
                this.a(this.iHw, true);
            }
            this.aAC();
            return;
        }
        ArrayList arrayList = kvs.Il(this.cJx.length);
        ArrayList arrayList2 = kvs.Il(this.cJx.length);
        int n2 = this.cJx.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.cJx[i2] == null) continue;
            this.cJx[i2].jo(0);
            arrayList.add(this.ctM[i2]);
            arrayList2.add(this.cJx[i2]);
        }
        if (arrayList2.isEmpty()) {
            if (this.iHw.Cq()) {
                this.a(this.iHw, true);
            }
            this.aAC();
            return;
        }
        this.ctM = new ft[arrayList.size()];
        arrayList.toArray(this.ctM);
        this.cJx = new buk[arrayList2.size()];
        arrayList2.toArray(this.cJx);
        ng[] ngArray = new ng[this.cJx.length];
        int n3 = ngArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            ngArray[n2] = new ng();
            ngArray[n2].GT = this.cJx[n2];
        }
        if (this.iHw.ctN) {
            assert (this.iHz != null);
            fbe fbe2 = new fbe();
            fbe2.GT = this.iHz;
            fbe2.fUk = ngArray;
            htg htg2 = new htg();
            htg2.hqw = this.MessageDelegator.DT();
            htg2.ada = this.GUID;
            htg2.hqx = this.iHy;
            htg2.hqy = this.iHy;
            htg2.aNO = this.iHx;
            htg2.Mc = this.iHx;
            htg2.gZk = new ng[]{fbe2};
            this.b(htg2);
        } else {
            htg htg3 = new htg();
            htg3.hqw = this.MessageDelegator.DT();
            htg3.ada = this.GUID;
            htg3.hqx = this.iHy;
            htg3.hqy = this.iHy;
            htg3.aNO = this.iHx;
            htg3.Mc = this.iHx;
            htg3.gZk = ngArray;
            this.b(htg3);
        }
    }

    private bee q(gcu gcu2) {
        assert (gcu2 != null);
        if (!ResourceTree.isDescendant(gcu2.br(), lft.kZn) && !ResourceTree.isDescendant(gcu2.br(), lft.kZm)) {
            return null;
        }
        Integer n2 = (Integer)hsj.bvS().get(gcu2.br());
        if (n2 == null) {
            return null;
        }
        SFRecipeTransmutation sFRecipeTransmutation = (SFRecipeTransmutation)hsj.bvQ().get(n2);
        if (sFRecipeTransmutation == null) {
            dkh.c(5, "SFEquipmentCreatorFO", "getTransmutedAttribute() Could not find recipe with type: " + n2);
            dkh.c(5, "SFEquipmentCreatorFO", "getTransmutedAttribute() RecipeType is mapped to resource '" + gcu2.getResourceName() + "'");
            return null;
        }
        assert (sFRecipeTransmutation.TargetResourceType == gcu2.br());
        bee bee2 = new bee();
        bee2.setType(1616);
        bee2.hg(0);
        bee2.cc(50.0f);
        bee2.j(sFRecipeTransmutation.getIngredientResourceTypeCopies());
        return bee2;
    }

    private void a(kvq kvq2) {
        switch (kvq2.FO) {
            case 3: {
                if (kvq2.ac() == -1) {
                    dkh.c(5, "SFEquipmentCreatorFO", "handleInventoryOperationReceiptMessage() MessageTag is invalid.");
                    return;
                }
                --this.iHC;
                if (this.iHC != 0) break;
                if (this.iHw.Cq()) {
                    this.a(this.iHw, true);
                }
                this.aAC();
                break;
            }
            default: {
                dkh.c(5, "SFEquipmentCreatorFO", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
            }
        }
    }

    private void a(bpj bpj2) {
        if (bpj2.ac() == -1) {
            dkh.c(5, "SFEquipmentCreatorFO", "handleInventoryResourceAddResponse() MessageTag is invalid.");
            return;
        }
        int n2 = bpj2.ac() - 10;
        if (bpj2.cKw) {
            ++this.iHB;
            if (this.iHB == this.ctM.length) {
                this.bAc();
            }
            return;
        }
        if (this.cJx == null) {
            this.cJx = new buk[this.ctM.length];
        }
        if (this.iHw.ctO) {
            this.b(10 + n2, this.ctM[n2].ResourceType, bvd.cVs, this.ctM[n2].jW);
        } else {
            this.b(10 + n2, this.ctM[n2].ResourceType, this.iHw.TargetObjectGUID, this.ctM[n2].jW);
        }
    }

    private void a(ejw ejw2) {
        if (ejw2.ac() == -1) {
            dkh.c(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() MessageTag is invalid.");
            return;
        }
        if (ejw2.ac() == 5) {
            assert (this.iHw.ctN);
            gcu gcu2 = ejw2.aDe;
            if (gcu2 == null) {
                dkh.c(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() Container resource received from resourcemanager is null.");
                this.aAC();
                return;
            }
            this.iHz = this.g(gcu2);
            if (this.iHz == null) {
                dkh.c(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() Could not create inventoryitem for resource '" + gcu2.getResourceName() + "'");
                this.aAC();
                return;
            }
            this.MessageDelegator.a(gcu2);
        } else {
            int n2 = ejw2.ac() - 10;
            gcu gcu3 = ejw2.aDe;
            if (gcu3 == null) {
                dkh.c(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() Resource received from resourcemanager is null.");
                dkh.c(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() Resource '" + this.ctM[n2].getResourceName() + "' could not be created.");
            } else {
                this.cJx[n2] = this.g(gcu3);
                if (this.cJx[n2] == null) {
                    dkh.c(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() Could not create inventoryitem for resource '" + gcu3.getResourceName() + "'");
                } else {
                    this.a(gcu3, this.ctM[n2]);
                    this.MessageDelegator.a(gcu3);
                }
            }
            ++this.iHB;
            if (this.iHB == this.ctM.length) {
                this.bAc();
            }
        }
    }

    private void a(irc irc2) {
        if (irc2.efw == null) {
            dkh.c(5, "SFEquipmentCreatorFO", "handleTransactionResponse() Info is null.");
            return;
        }
        if (irc2.efw.hqw != null) {
            this.MessageDelegator.gA(irc2.efw.hqw);
        }
        if (irc2.aXH) {
            this.bAb();
        } else {
            if (this.iHw.Cq()) {
                this.a(this.iHw, false);
            }
            this.aAC();
        }
    }

    private void f(SFGUID sFGUID, int n2, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (n2 >= 0);
        assert (sFGUID2 != null);
        chw chw2 = (chw)this.MessageDelegator.a(7942, this.GUID, sFGUID);
        chw2.bu = n2;
        chw2.Mb = sFGUID2;
        chw2.cRt = 0;
        this.MessageDelegator.w(chw2);
    }

    private void b(SFGUID sFGUID, int n2, int n3, int n4) {
        assert (sFGUID != null);
        assert (n2 >= 0);
        assert (n3 >= 0);
        assert (n4 > 0);
        knv knv2 = (knv)this.MessageDelegator.a(7993, this.GUID, sFGUID);
        knv2.bu = n2;
        knv2.ResourceType = n3;
        knv2.jW = n4;
        this.MessageDelegator.w(knv2);
    }

    private void a(gcu gcu2, ft ft2) {
        assert (gcu2 != null);
        assert (ft2 != null);
        dsy dsy22 = this.q(gcu2);
        if (dsy22 != null) {
            gcu2.aup().d(dsy22);
        }
        if (ft2.jZ == null) {
            return;
        }
        block7: for (dsy dsy22 : ft2.jZ) {
            if (gcu2.aup().jr(dsy22.getType())) {
                dsy dsy3 = gcu2.aup().js(dsy22.getType());
                switch (dsy3.getDataType()) {
                    case 0: {
                        ((exf)dsy3).hL(((exf)dsy22).getBooleanValue());
                        continue block7;
                    }
                    case 2: {
                        ((efr)dsy3).cL(((efr)dsy22).OX());
                        continue block7;
                    }
                    case 3: {
                        ((biu)dsy3).hT(((biu)dsy22).NS());
                        continue block7;
                    }
                    case 6: {
                        ((avv)dsy3).M(((avv)dsy22).FD());
                        continue block7;
                    }
                    case 7: {
                        ((eme)dsy3).ib(((eme)dsy22).getStringValue());
                        continue block7;
                    }
                    default: {
                        dkh.c(5, "SFEquipmentCreatorFO", "updateResourceAttributes() Update of attribute '" + dsy22.getName() + "' failed for resource '" + gcu2.getResourceName() + "'");
                        dkh.c(5, "SFEquipmentCreatorFO", "updateResourceAttributes() " + dsy22.NU());
                        break;
                    }
                }
                continue;
            }
            gcu2.aup().d(dsy22.FE());
        }
    }
}


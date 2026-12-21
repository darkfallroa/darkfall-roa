// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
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
        this.fuB = SFFunctionConstants.FunctionObjectTypes.EQUIPMENT_CREATOR;
    }

    public final void a(int n, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)"doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9229) {
            dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("doFunction() Invalid message received: " + ayz2.getClass().getName()));
            this.aAC();
            return;
        }
        this.iHw = (itz)ayz2;
        this.ctM = this.iHw.ctM;
        if (this.ctM == null || this.ctM.length == 0) {
            dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)"doFunction() EquipmentItems array is null or empty.");
            this.aAC();
            return;
        }
        this.iHx = this.gi(this.iHw.TargetObjectGUID);
        if (this.iHx == null) {
            dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)"doFunction() TargetObjectInventoryGUID is null.");
            this.aAC();
            return;
        }
        this.iHy = this.gj(this.iHw.TargetObjectGUID);
        if (this.iHy <= 0) {
            dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)"doFunction() TargetObjectResourceType is invalid.");
            this.aAC();
            return;
        }
        if (this.iHw.jhq && !this.iHw.ctN) {
            int n2 = this.ctM.length;
            for (int i = 0; i < n2; ++i) {
                if (this.ctM[i].ResourceType <= 0) {
                    dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("doFunction() ResourceType " + i + " is invalid."));
                    continue;
                }
                int n3 = 0;
                n3 = this.ctM[i].jW <= 0 ? lft.Jm(this.ctM[i].ResourceType) : this.ctM[i].jW;
                this.b(this.iHx, 10 + i, this.ctM[i].ResourceType, n3);
            }
            return;
        }
        this.cJx = new buk[this.ctM.length];
        if (this.iHw.ctN) {
            this.b(5, lft.lcy, this.iHw.TargetObjectGUID, 1);
        }
        int n4 = this.ctM.length;
        for (int i = 0; i < n4; ++i) {
            if (this.ctM[i].ResourceType <= 0) {
                dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("doFunction() ResourceType " + i + " is invalid."));
                continue;
            }
            if (this.iHw.ctO) {
                this.b(10 + i, this.ctM[i].ResourceType, bvd.cVs, this.ctM[i].jW);
                continue;
            }
            this.b(10 + i, this.ctM[i].ResourceType, this.iHw.TargetObjectGUID, this.ctM[i].jW);
        }
    }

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
        int n = this.ctM.length;
        for (int i = 0; i < n; ++i) {
            if (this.cJx[i] == null || !this.ctM[i].jX) continue;
            cex cex2 = (cex)ResourceTree.pi(this.ctM[i].ResourceType);
            if (cex2.zt()) {
                this.f(this.iHx, i, this.cJx[i].getGUID());
                ++this.iHC;
                continue;
            }
            dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("attachEquipmentItems() Resource '" + this.ctM[i].getResourceName() + "' can't be attached."));
        }
        if (this.iHC == 0) {
            if (this.iHw.Cq()) {
                this.a((ayz)this.iHw, true);
            }
            this.aAC();
        }
    }

    private void bAc() {
        assert (this.iHB == this.ctM.length);
        if (this.cJx == null) {
            if (this.iHw.Cq()) {
                this.a((ayz)this.iHw, true);
            }
            this.aAC();
            return;
        }
        ArrayList arrayList = kvs.Il((int)this.cJx.length);
        ArrayList arrayList2 = kvs.Il((int)this.cJx.length);
        int n = this.cJx.length;
        for (int i = 0; i < n; ++i) {
            if (this.cJx[i] == null) continue;
            this.cJx[i].jo(0);
            arrayList.add(this.ctM[i]);
            arrayList2.add(this.cJx[i]);
        }
        if (arrayList2.isEmpty()) {
            if (this.iHw.Cq()) {
                this.a((ayz)this.iHw, true);
            }
            this.aAC();
            return;
        }
        this.ctM = new ft[arrayList.size()];
        arrayList.toArray(this.ctM);
        this.cJx = new buk[arrayList2.size()];
        arrayList2.toArray(this.cJx);
        ng[] ngArray = new ng[this.cJx.length];
        int n2 = ngArray.length;
        for (n = 0; n < n2; ++n) {
            ngArray[n] = new ng();
            ngArray[n].GT = this.cJx[n];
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
            this.b((gkl)htg2);
        } else {
            htg htg3 = new htg();
            htg3.hqw = this.MessageDelegator.DT();
            htg3.ada = this.GUID;
            htg3.hqx = this.iHy;
            htg3.hqy = this.iHy;
            htg3.aNO = this.iHx;
            htg3.Mc = this.iHx;
            htg3.gZk = ngArray;
            this.b((gkl)htg3);
        }
    }

    private bee q(gcu gcu2) {
        assert (gcu2 != null);
        if (!ResourceTree.isDescendant(gcu2.br(), lft.kZn) && !ResourceTree.isDescendant(gcu2.br(), lft.kZm)) {
            return null;
        }
        Integer n = (Integer)hsj.bvS().get(gcu2.br());
        if (n == null) {
            return null;
        }
        SFRecipeTransmutation sFRecipeTransmutation = (SFRecipeTransmutation)hsj.bvQ().get(n);
        if (sFRecipeTransmutation == null) {
            dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("getTransmutedAttribute() Could not find recipe with type: " + n));
            dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("getTransmutedAttribute() RecipeType is mapped to resource '" + gcu2.getResourceName() + "'"));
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
                    dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)"handleInventoryOperationReceiptMessage() MessageTag is invalid.");
                    return;
                }
                --this.iHC;
                if (this.iHC != 0) break;
                if (this.iHw.Cq()) {
                    this.a((ayz)this.iHw, true);
                }
                this.aAC();
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO));
            }
        }
    }

    private void a(bpj bpj2) {
        if (bpj2.ac() == -1) {
            dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)"handleInventoryResourceAddResponse() MessageTag is invalid.");
            return;
        }
        int n = bpj2.ac() - 10;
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
            this.b(10 + n, this.ctM[n].ResourceType, bvd.cVs, this.ctM[n].jW);
        } else {
            this.b(10 + n, this.ctM[n].ResourceType, this.iHw.TargetObjectGUID, this.ctM[n].jW);
        }
    }

    private void a(ejw ejw2) {
        if (ejw2.ac() == -1) {
            dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)"handleResourceCreateResponse() MessageTag is invalid.");
            return;
        }
        if (ejw2.ac() == 5) {
            assert (this.iHw.ctN);
            gcu gcu2 = ejw2.aDe;
            if (gcu2 == null) {
                dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)"handleResourceCreateResponse() Container resource received from resourcemanager is null.");
                this.aAC();
                return;
            }
            this.iHz = this.g(gcu2);
            if (this.iHz == null) {
                dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("handleResourceCreateResponse() Could not create inventoryitem for resource '" + gcu2.getResourceName() + "'"));
                this.aAC();
                return;
            }
            this.MessageDelegator.a((kof)gcu2);
        } else {
            int n = ejw2.ac() - 10;
            gcu gcu3 = ejw2.aDe;
            if (gcu3 == null) {
                dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)"handleResourceCreateResponse() Resource received from resourcemanager is null.");
                dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("handleResourceCreateResponse() Resource '" + this.ctM[n].getResourceName() + "' could not be created."));
            } else {
                this.cJx[n] = this.g(gcu3);
                if (this.cJx[n] == null) {
                    dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("handleResourceCreateResponse() Could not create inventoryitem for resource '" + gcu3.getResourceName() + "'"));
                } else {
                    this.a(gcu3, this.ctM[n]);
                    this.MessageDelegator.a((kof)gcu3);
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
            dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)"handleTransactionResponse() Info is null.");
            return;
        }
        if (irc2.efw.hqw != null) {
            this.MessageDelegator.gA(irc2.efw.hqw);
        }
        if (irc2.aXH) {
            DfFigurineReturn.afterCommit(this, this.iHw, this.iHx, this.cJx);
            this.bAb();
        } else {
            if (this.iHw.Cq()) {
                this.a((ayz)this.iHw, false);
            }
            this.aAC();
        }
    }

    private void f(SFGUID sFGUID, int n, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (n >= 0);
        assert (sFGUID2 != null);
        chw chw2 = (chw)this.MessageDelegator.a(7942, this.GUID, sFGUID);
        chw2.bu = n;
        chw2.Mb = sFGUID2;
        chw2.cRt = 0;
        this.MessageDelegator.w((SFMessageBase)chw2);
    }

    private void b(SFGUID sFGUID, int n, int n2, int n3) {
        assert (sFGUID != null);
        assert (n >= 0);
        assert (n2 >= 0);
        assert (n3 > 0);
        knv knv2 = (knv)this.MessageDelegator.a(7993, this.GUID, sFGUID);
        knv2.bu = n;
        knv2.ResourceType = n2;
        knv2.jW = n3;
        this.MessageDelegator.w((SFMessageBase)knv2);
    }

    private void a(gcu gcu2, ft ft2) {
        assert (gcu2 != null);
        assert (ft2 != null);
        bee bee22 = this.q(gcu2);
        if (bee22 != null) {
            gcu2.aup().d((dsy)bee22);
        }
        if (ft2.jZ == null) {
            return;
        }
        block7: for (dsy dsy2 : ft2.jZ) {
            if (gcu2.aup().jr(dsy2.getType())) {
                dsy dsy3 = gcu2.aup().js(dsy2.getType());
                switch (dsy3.getDataType()) {
                    case 0: {
                        ((exf)dsy3).hL(((exf)dsy2).getBooleanValue());
                        continue block7;
                    }
                    case 2: {
                        ((efr)dsy3).cL(((efr)dsy2).OX());
                        continue block7;
                    }
                    case 3: {
                        ((biu)dsy3).hT(((biu)dsy2).NS());
                        continue block7;
                    }
                    case 6: {
                        ((avv)dsy3).M(((avv)dsy2).FD());
                        continue block7;
                    }
                    case 7: {
                        ((eme)dsy3).ib(((eme)dsy2).getStringValue());
                        continue block7;
                    }
                    default: {
                        dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("updateResourceAttributes() Update of attribute '" + dsy2.getName() + "' failed for resource '" + gcu2.getResourceName() + "'"));
                        dkh.c((int)5, (String)"SFEquipmentCreatorFO", (String)("updateResourceAttributes() " + dsy2.NU()));
                        break;
                    }
                }
                continue;
            }
            gcu2.aup().d(dsy2.FE());
        }
    }
}


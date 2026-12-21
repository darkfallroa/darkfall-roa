// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bya
extends bvy {
    private static final int nqx = 5;
    private static final int nqy = 10;
    private fnr nqz = null;
    private ddr[] nra = null;
    private SFGUID nrb = null;
    private int nrc = 0;
    private cdi nrd = null;
    private cdi[] nre = null;
    private final boolean nrf = false;
    private int nrg = 0;
    private int nrh = 0;

    public bya() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.EQUIPMENT_CREATOR;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFEquipmentCreatorFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9229) {
            nhv.aav(5, "SFEquipmentCreatorFO", "doFunction() Invalid message received: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.nqz = (fnr)foo2;
        this.nra = this.nqz.nra;
        if (this.nra == null || this.nra.length == 0) {
            nhv.aav(5, "SFEquipmentCreatorFO", "doFunction() EquipmentItems array is null or empty.");
            this.fdb();
            return;
        }
        this.nrb = this.app(this.nqz.TargetObjectGUID);
        if (this.nrb == null) {
            nhv.aav(5, "SFEquipmentCreatorFO", "doFunction() TargetObjectInventoryGUID is null.");
            this.fdb();
            return;
        }
        this.nrc = this.apr(this.nqz.TargetObjectGUID);
        if (this.nrc <= 0) {
            nhv.aav(5, "SFEquipmentCreatorFO", "doFunction() TargetObjectResourceType is invalid.");
            this.fdb();
            return;
        }
        if (this.nqz.ahuw && !this.nqz.agxe) {
            int n2 = this.nra.length;
            for (int i = 0; i < n2; ++i) {
                if (this.nra[i].ResourceType <= 0) {
                    nhv.aav(5, "SFEquipmentCreatorFO", "doFunction() ResourceType " + i + " is invalid.");
                    continue;
                }
                int n3 = 0;
                n3 = this.nra[i].gjm <= 0 ? SFResourceConstants.brr(this.nra[i].ResourceType) : this.nra[i].gjm;
                this.aaa(this.nrb, 10 + i, this.nra[i].ResourceType, n3);
            }
            return;
        }
        this.nre = new cdi[this.nra.length];
        if (this.nqz.agxe) {
            this.aaa(5, SFResourceConstants.urs, this.nqz.TargetObjectGUID, 1);
        }
        int n4 = this.nra.length;
        for (int i = 0; i < n4; ++i) {
            if (this.nra[i].ResourceType <= 0) {
                nhv.aav(5, "SFEquipmentCreatorFO", "doFunction() ResourceType " + i + " is invalid.");
                continue;
            }
            if (this.nqz.agxf) {
                this.aaa(10 + i, this.nra[i].ResourceType, net.boxl, this.nra[i].gjm);
                continue;
            }
            this.aaa(10 + i, this.nra[i].ResourceType, this.nqz.TargetObjectGUID, this.nra[i].gjm);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 11266: {
                this.aaa((hdk)sFMessageBase);
                break;
            }
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            case 7994: {
                this.aab((fwv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ffg() {
        assert (this.nra.length == this.nre.length);
        int n = this.nra.length;
        for (int i = 0; i < n; ++i) {
            if (this.nre[i] == null || !this.nra[i].twr) continue;
            njb njb2 = (njb)ResourceTree.dxj(this.nra[i].ResourceType);
            if (njb2.ftx()) {
                this.aad(this.nrb, i, this.nre[i].getGUID());
                ++this.nrh;
                continue;
            }
            nhv.aav(5, "SFEquipmentCreatorFO", "attachEquipmentItems() Resource '" + this.nra[i].getResourceName() + "' can't be attached.");
        }
        if (this.nrh == 0) {
            if (this.nqz.lbw()) {
                this.aaa(this.nqz, true);
            }
            this.fdb();
        }
    }

    private void ffh() {
        assert (this.nrg == this.nra.length);
        if (this.nre == null) {
            if (this.nqz.lbw()) {
                this.aaa(this.nqz, true);
            }
            this.fdb();
            return;
        }
        ArrayList arrayList = ner.dwb(this.nre.length);
        ArrayList arrayList2 = ner.dwb(this.nre.length);
        int n = this.nre.length;
        for (int i = 0; i < n; ++i) {
            if (this.nre[i] == null) continue;
            this.nre[i].ami(0);
            arrayList.add(this.nra[i]);
            arrayList2.add(this.nre[i]);
        }
        if (arrayList2.isEmpty()) {
            if (this.nqz.lbw()) {
                this.aaa(this.nqz, true);
            }
            this.fdb();
            return;
        }
        this.nra = new ddr[arrayList.size()];
        arrayList.toArray(this.nra);
        this.nre = new cdi[arrayList2.size()];
        arrayList2.toArray(this.nre);
        ceo[] ceoArray = new ceo[this.nre.length];
        int n2 = ceoArray.length;
        for (n = 0; n < n2; ++n) {
            ceoArray[n] = new ceo();
            ceoArray[n].orf = this.nre[n];
        }
        if (this.nqz.agxe) {
            assert (this.nrd != null);
            ccp ccp2 = new ccp();
            ccp2.orf = this.nrd;
            ccp2.ogr = ceoArray;
            dro dro2 = new dro();
            dro2.yzr = this.MessageDelegator.kbu();
            dro2.afs = this.GUID;
            dro2.yzs = this.nrc;
            dro2.yzt = this.nrc;
            dro2.odg = this.nrb;
            dro2.gpb = this.nrb;
            dro2.yzv = new ceo[]{ccp2};
            this.aaa(dro2);
        } else {
            dro dro3 = new dro();
            dro3.yzr = this.MessageDelegator.kbu();
            dro3.afs = this.GUID;
            dro3.yzs = this.nrc;
            dro3.yzt = this.nrc;
            dro3.odg = this.nrb;
            dro3.gpb = this.nrb;
            dro3.yzv = ceoArray;
            this.aaa(dro3);
        }
    }

    private aft aal(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject != null);
        if (!ResourceTree.adz(sFPhysicalObject.getResourceType(), SFResourceConstants.ugo) && !ResourceTree.adz(sFPhysicalObject.getResourceType(), SFResourceConstants.ugn)) {
            return null;
        }
        Integer n = (Integer)SFGamelogicInfo.scg().get(sFPhysicalObject.getResourceType());
        if (n == null) {
            return null;
        }
        SFRecipeTransmutation sFRecipeTransmutation = (SFRecipeTransmutation)SFGamelogicInfo.sce().get(n);
        if (sFRecipeTransmutation == null) {
            nhv.aav(5, "SFEquipmentCreatorFO", "getTransmutedAttribute() Could not find recipe with type: " + n);
            nhv.aav(5, "SFEquipmentCreatorFO", "getTransmutedAttribute() RecipeType is mapped to resource '" + sFPhysicalObject.gwa() + "'");
            return null;
        }
        assert (sFRecipeTransmutation.TargetResourceType == sFPhysicalObject.getResourceType());
        aft aft2 = new aft();
        aft2.setType(1616);
        aft2.aeo(0);
        aft2.aai(50.0f);
        aft2.aaa(sFRecipeTransmutation.getIngredientResourceTypeCopies());
        return aft2;
    }

    private void aaa(fwl fwl2) {
        switch (fwl2.rjq) {
            case 3: {
                if (fwl2.hqo() == -1) {
                    nhv.aav(5, "SFEquipmentCreatorFO", "handleInventoryOperationReceiptMessage() MessageTag is invalid.");
                    return;
                }
                --this.nrh;
                if (this.nrh != 0) break;
                if (this.nqz.lbw()) {
                    this.aaa(this.nqz, true);
                }
                this.fdb();
                break;
            }
            default: {
                nhv.aav(5, "SFEquipmentCreatorFO", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }

    private void aab(fwv fwv2) {
        if (fwv2.hqo() == -1) {
            nhv.aav(5, "SFEquipmentCreatorFO", "handleInventoryResourceAddResponse() MessageTag is invalid.");
            return;
        }
        int n = fwv2.hqo() - 10;
        if (fwv2.aikm) {
            ++this.nrg;
            if (this.nrg == this.nra.length) {
                this.ffh();
            }
            return;
        }
        if (this.nre == null) {
            this.nre = new cdi[this.nra.length];
        }
        if (this.nqz.agxf) {
            this.aaa(10 + n, this.nra[n].ResourceType, net.boxl, this.nra[n].gjm);
        } else {
            this.aaa(10 + n, this.nra[n].ResourceType, this.nqz.TargetObjectGUID, this.nra[n].gjm);
        }
    }

    private void aaa(gny gny2) {
        if (gny2.hqo() == -1) {
            nhv.aav(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() MessageTag is invalid.");
            return;
        }
        if (gny2.hqo() == 5) {
            assert (this.nqz.agxe);
            SFPhysicalObject sFPhysicalObject = gny2.ajmn;
            if (sFPhysicalObject == null) {
                nhv.aav(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() Container resource received from resourcemanager is null.");
                this.fdb();
                return;
            }
            this.nrd = this.aag(sFPhysicalObject);
            if (this.nrd == null) {
                nhv.aav(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() Could not create inventoryitem for resource '" + sFPhysicalObject.gwa() + "'");
                this.fdb();
                return;
            }
            this.MessageDelegator.aaa(sFPhysicalObject);
        } else {
            int n = gny2.hqo() - 10;
            SFPhysicalObject sFPhysicalObject = gny2.ajmn;
            if (sFPhysicalObject == null) {
                nhv.aav(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() Resource received from resourcemanager is null.");
                nhv.aav(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() Resource '" + this.nra[n].getResourceName() + "' could not be created.");
            } else {
                this.nre[n] = this.aag(sFPhysicalObject);
                if (this.nre[n] == null) {
                    nhv.aav(5, "SFEquipmentCreatorFO", "handleResourceCreateResponse() Could not create inventoryitem for resource '" + sFPhysicalObject.gwa() + "'");
                } else {
                    if (!SFResourceConstants.buv(sFPhysicalObject.getResourceType())) {
                        this.aaa(sFPhysicalObject, this.nra[n]);
                    }
                    this.MessageDelegator.aaa(sFPhysicalObject);
                }
            }
            ++this.nrg;
            if (this.nrg == this.nra.length) {
                this.ffh();
            }
        }
    }

    private void aaa(hdk hdk2) {
        if (hdk2.yzi == null) {
            nhv.aav(5, "SFEquipmentCreatorFO", "handleTransactionResponse() Info is null.");
            return;
        }
        if (hdk2.yzi.yzr != null) {
            this.MessageDelegator.bel(hdk2.yzi.yzr);
        }
        if (hdk2.aigr) {
            this.ffg();
        } else {
            if (this.nqz.lbw()) {
                this.aaa(this.nqz, false);
            }
            this.fdb();
        }
    }

    private void aad(SFGUID sFGUID, int n, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (n >= 0);
        assert (sFGUID2 != null);
        fuu fuu2 = (fuu)this.MessageDelegator.aap(7942, this.GUID, sFGUID);
        fuu2.nhn = n;
        fuu2.ili = sFGUID2;
        fuu2.gpe = 0;
        this.MessageDelegator.abd(fuu2);
    }

    private void aaa(SFGUID sFGUID, int n, int n2, int n3) {
        assert (sFGUID != null);
        assert (n >= 0);
        assert (n2 >= 0);
        assert (n3 > 0);
        fwu fwu2 = (fwu)this.MessageDelegator.aap(7993, this.GUID, sFGUID);
        fwu2.nhn = n;
        fwu2.ResourceType = n2;
        fwu2.gjm = n3;
        this.MessageDelegator.abd(fwu2);
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, ddr ddr2) {
        afm afm22 = this.aal(sFPhysicalObject);
        if (afm22 != null) {
            sFPhysicalObject.gvx().aab(afm22);
        }
        if (ddr2 != null && ddr2.caq != null && ddr2.caq.length > 0) {
            nhv.aav(3, "SFEquipmentCreatorFO", "updateResourceAttributes() applying " + ddr2.caq.length + " attribute(s) to '" + sFPhysicalObject.gwa() + "'");
        }
        if (ddr2 == null || ddr2.caq == null) {
            return;
        }
        block8: for (afm afm22 : ddr2.caq) {
            if (sFPhysicalObject.gvx().acw(afm22.getType())) {
                afm afm3 = sFPhysicalObject.gvx().acx(afm22.getType());
                switch (afm3.ane()) {
                    case 0: {
                        ((afs)afm3).acc(((afs)afm22).aoa());
                        continue block8;
                    }
                    case 2: {
                        ((afu)afm3).aak(((afu)afm22).aom());
                        continue block8;
                    }
                    case 3: {
                        ((afx)afm3).aet(((afx)afm22).aop());
                        continue block8;
                    }
                    case 6: {
                        ((agj)afm3).aat(((agj)afm22).aqe());
                        continue block8;
                    }
                    case 7: {
                        ((agi)afm3).ach(((agi)afm22).aqc());
                        continue block8;
                    }
                    case 8: {
                        ((SFRuneBookPositions)afm3).aaa(((SFRuneBookPositions)afm22).aqa());
                        continue block8;
                    }
                    default: {
                        nhv.aav(5, "SFEquipmentCreatorFO", "updateResourceAttributes() Update of attribute '" + afm22.anh() + "' failed for resource '" + sFPhysicalObject.gwa() + "'");
                        nhv.aav(5, "SFEquipmentCreatorFO", "updateResourceAttributes() " + afm22.anm());
                        break;
                    }
                }
                continue;
            }
            sFPhysicalObject.gvx().aab(afm22.anj());
        }
    }
}


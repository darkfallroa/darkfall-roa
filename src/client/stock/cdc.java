// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFContainerViewManager;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public abstract class cdc
extends cdb {
    private Map oim = null;
    private final Set oin = ner.rzl();

    public cdc() {
        this(32);
    }

    public cdc(int n) {
        super(n);
        this.oim = ner.rzk();
    }

    public final float fms() {
        if (!(this.oid instanceof cuv)) {
            return 0.0f;
        }
        cuv cuv2 = (cuv)this.oid;
        dgu dgu2 = (dgu)cuv2.hfv().aab(SFSessionConstants$SessionTypes.SESSION_VENDOR);
        if (dgu2 == null) {
            return 1.0f;
        }
        if (dgu2.ilj() == null) {
            nhv.aav(5, "SFInventoryClient", "getVendorBuyAdjustmentValue() VendorObject is null.");
            return 1.0f;
        }
        if (dgu2.ilj().hvf() == null) {
            nhv.aav(5, "SFInventoryClient", "getVendorBuyAdjustmentValue() InteractionManager is null.");
            return 1.0f;
        }
        return dgu2.ilj().hvf().ffz();
    }

    @Override
    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.fmv();
        this.fmu();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12294: {
                this.handleObserverObserveStatusMessage((get)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(fwj fwj2) {
        switch (fwj2.kor()) {
            case 8015: {
                this.aaa((fvp)fwj2);
                break;
            }
            case 7959: 
            case 7960: 
            case 7969: 
            case 7999: 
            case 8009: 
            case 8010: 
            case 8011: 
            case 8012: 
            case 8014: {
                assert (this.oid != null);
                fwj2.bfa(this.oid.getGUID());
                this.MessageDelegator.abg(fwj2);
                break;
            }
            case 7977: {
                this.aaa((fvj)fwj2);
                break;
            }
            default: {
                super.aaa(fwj2);
            }
        }
    }

    @Override
    protected final void aaa(SFGUID sFGUID, int n, afm afm2) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (afm2 != null);
        cdi cdi2 = this.asa(sFGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryClient", "handleItemAttribute() No item with WiretapGUID=" + String.valueOf(sFGUID) + " was found.");
            return;
        }
        block0 : switch (n) {
            case 1: 
            case 2: {
                switch (afm2.ane()) {
                    case 1: {
                        this.aaa(cdi2, sFGUID, n, (aft)afm2);
                        break block0;
                    }
                    case 2: {
                        this.aaa(cdi2, sFGUID, n, (afu)afm2);
                        break block0;
                    }
                    case 3: {
                        this.aaa(cdi2, sFGUID, n, (afx)afm2);
                        break block0;
                    }
                    case 6: {
                        this.aaa(cdi2, sFGUID, n, (agj)afm2);
                        break block0;
                    }
                    case 7: {
                        this.aaa(cdi2, sFGUID, n, (agi)afm2);
                        break block0;
                    }
                    case 0: {
                        this.aaa(cdi2, sFGUID, n, (afs)afm2);
                        break block0;
                    }
                    case 8: {
                        this.aaa(cdi2, sFGUID, n, (SFRuneBookPositions)afm2);
                        break block0;
                    }
                }
                nhv.aav(5, "SFInventoryClient", "handleItemAttribute() Unhandled datatype provided: '" + afm2.ani() + "'");
                return;
            }
            default: {
                nhv.aav(5, "SFInventoryClient", "handleItemAttribute() Invalid EventType provided: " + n);
                return;
            }
        }
    }

    @Override
    protected void fmp() {
        assert (this.Initialized);
        super.fmp();
        cem cem2 = this.oie.fri();
        this.oie.fqu();
        this.aaa(cem2, this.oie.fri());
        this.oie.frn();
    }

    protected boolean fmt() {
        return false;
    }

    private void aaa(cem cem2, cem cem3) {
        assert (cem2 != null);
        assert (cem3 != null);
        if (!cem2.frx()) {
            return;
        }
        List list = cem2.frv();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            Object object;
            cem cem4 = (cem)list.get(i);
            if (cem4.frw() instanceof cco) {
                object = this.oie.atn(cem4.frw().getGUID());
                if (object == null) {
                    object = cem4.frz();
                }
                this.aaa(cem4, (cem)object);
                continue;
            }
            if (cem4.frw() instanceof cdi) {
                object = (cdi)cem4.frw();
                this.aaa((cdi)object, cem3);
                if (!((cdi)object).fnx()) continue;
                cem cem5 = this.oie.atn(((ceh)object).getGUID());
                this.aaa(cem4, cem5);
                continue;
            }
            nhv.aav(5, "SFInventoryPlayerClient", "addChildNodeItems() Invalid itembase found: " + String.valueOf(cem4.frw()));
            assert (false);
        }
    }

    private void aaa(fvj fvj2) {
        Object object;
        if (fvj2.nwj == null) {
            nhv.aav(5, "SFInventoryClient", "handleDynamicContainerContentRequest() DynamicContainerGUID is null.");
            return;
        }
        cej[] cejArray = null;
        cem cem2 = this.oie.frb();
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryClient", "handleDynamicContainerContentRequest() Could not find dynamic container " + String.valueOf(fvj2.nwj));
        } else if (!cem2.frw().getGUID().equals(fvj2.nwj)) {
            nhv.aav(5, "SFInventoryClient", "handleDynamicContainerContentRequest() DynamicContainer.GUID=" + String.valueOf(cem2.frw().getGUID()));
            nhv.aav(5, "SFInventoryClient", "handleDynamicContainerContentRequest() Request.DynamicContainerGUID=" + String.valueOf(fvj2.nwj));
        } else {
            object = cem2.frv();
            if (object == null) {
                nhv.aav(5, "SFInventoryClient", "handleDynamicContainerContentRequest() Dynamic container is empty: " + String.valueOf(cem2));
            } else {
                cejArray = new cej[object.size()];
                int n = object.size();
                for (int i = 0; i < n; ++i) {
                    cem cem3 = (cem)object.get(i);
                    cdi cdi2 = (cdi)cem3.frw();
                    cejArray[i] = cdi2.fnr();
                }
            }
        }
        object = (fvk)this.MessageDelegator.aap(7978, this.GUID, fvj2.aej());
        ((fvk)object).nwj = fvj2.nwj;
        ((fvk)object).oba = cejArray;
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aaa(cdi cdi2, SFGUID sFGUID, int n, aft aft2) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (aft2 != null);
        cdi2.aag(aft2);
        this.aab(1, cdi2);
    }

    private void aaa(cdi cdi2, SFGUID sFGUID, int n, afu afu2) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (afu2 != null);
        afu afu3 = cdi2.adb(afu2.getType());
        if (afu3 != null && afu3.aom() == afu2.aom()) {
            return;
        }
        cdi2.aag(afu2);
        int n2 = afu2.getType();
        if (n2 == 1104) {
            this.oie.frn();
        }
        this.aaa(1, cdi2);
        this.aab(1, cdi2);
        if (SFAttributeTypes.aeh(n2)) {
            if (cdi2.dpb()) {
                this.oie.frl();
            }
        } else if (SFAttributeTypes.ael(n2)) {
            boolean bl = false;
            if (cdi2.cbl()) {
                bl = false;
            } else if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.ugx)) {
                bl = true;
            }
            if (bl) {
                css css2 = (css)this.oid;
                css2.ach(cdi2);
            }
        } else if (n2 == 1232 || n2 == 1234) {
            if (cdi2.dpb() && SFResourceConstants.brk(cdi2.getResourceType())) {
                this.oie.frl();
            }
            if (!cdi2.cbl() && ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.ugx)) {
                css css3 = (css)this.oid;
                css3.ach(cdi2);
            }
        }
    }

    private void aaa(cdi cdi2, SFGUID sFGUID, int n, afx afx2) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (afx2 != null);
        afx afx3 = cdi2.adi(afx2.getType());
        if (afx3 != null && afx3.aop() == afx2.aop()) {
            return;
        }
        cdi2.aag(afx2);
        this.aaa(1, cdi2);
        this.aab(1, cdi2);
    }

    private void asd(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this.oid != null);
        assert (sFGUID != null);
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryClient", "handleItemObserved() Could not find item " + String.valueOf(sFGUID));
            return;
        }
        cfg cfg2 = SFInventoryConstants.bbz(cdi2.getResourceType());
        if (cfg2 != null && cfg2.osq.length > 0) {
            cdi2.asn(this.MessageDelegator.kbu());
            this.aaa(cdi2.getGUID(), cdi2.fno(), cfg2.osq, cfg2.oss, cfg2.ost);
        }
    }

    private void aaa(cdi cdi2, SFGUID sFGUID, int n, afs afs2) {
        cdi2.aag(afs2);
        this.aab(1, cdi2);
    }

    private void aaa(cdi cdi2, SFGUID sFGUID, int n, agi agi2) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (agi2 != null);
        cdi2.aag(agi2);
        this.aab(1, cdi2);
    }

    private void aaa(cdi cdi2, SFGUID sFGUID, int n, SFRuneBookPositions sFRuneBookPositions) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (sFRuneBookPositions != null);
        cdi2.aag(sFRuneBookPositions);
        this.aab(1, cdi2);
    }

    private void aaa(cdi cdi2, SFGUID sFGUID, int n, agj agj2) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (agj2 != null);
        cdi2.aag(agj2);
        this.aab(1, cdi2);
    }

    private void handleObserverObserveStatusMessage(get get2) {
        assert (this.Initialized);
        assert (this.oid != null);
        if (get2.aixj == null) {
            nhv.aav(5, "SFInventoryClient", "handleObserverObserveStatusMessage() ObservedObjectGUID is null.");
            return;
        }
        if (!this.oie.atl(get2.aixj)) {
            nhv.aav(5, "SFInventoryClient", "handleObserverObserveStatusMessage() Could not find observed item " + String.valueOf(get2.aixj));
            return;
        }
        if (!this.oin.contains(get2.aixj)) {
            nhv.aav(5, "SFInventoryClient", "handleObserverObserveStatusMessage() StatusObserver for item " + String.valueOf(get2.aixj) + " is not registered.");
            assert (false);
            return;
        }
        this.asd(get2.aixj);
        this.oin.remove(get2.aixj);
    }

    public final cdi ase(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryClient", "getInventoryItem() ItemGUID is null.");
            return null;
        }
        ceh ceh2 = this.ary(sFGUID);
        if (ceh2 == null) {
            return null;
        }
        if (ceh2 instanceof cdi) {
            return (cdi)ceh2;
        }
        nhv.aav(5, "SFInventoryClient", "getInventoryItem() Item " + String.valueOf(sFGUID) + " is not an inventoryitem: " + ceh2.getClass().getName());
        return null;
    }

    protected void aaa(cdi cdi2, ato ato2) {
    }

    protected void aak(cdi cdi2) {
    }

    private void aaa(cdi cdi2, cem cem2) {
        nlg[] nlgArray;
        assert (cdi2 != null);
        assert (cdi2.fno() == null);
        assert (cem2 != null);
        this.aab((ceh)cdi2, cem2);
        if (!this.Initialized || this.oid == null) {
            return;
        }
        this.aab(1, cdi2);
        if (this.fmt()) {
            nlgArray = new nlg[]{new nly(cdi2.getDisplayName()), new nly(String.valueOf(cdi2.byd()))};
            this.aao(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_ADDED, nlgArray);
        }
        if ((nlgArray = SFInventoryConstants.bbz(cdi2.getResourceType())) != null) {
            this.asf(cdi2.getGUID());
            if (this.oin.contains(cdi2.getGUID())) {
                nhv.aav(5, "SFInventoryClient", "addInventoryItem() There already exists a statusobserver for " + String.valueOf(cdi2));
                assert (false);
                return;
            }
            this.oin.add(cdi2.getGUID());
        }
        this.oie.frn();
    }

    private void aaa(ato ato2) {
        assert (ato2 != null);
        cdi cdi2 = new cdi();
        cdi2.ath(ato2.GUID);
        cdi2.aai(ato2.ResourceType);
        cdi2.ami(ato2.gpd);
        cdi2.akx(ato2.gjm);
        cdi2.abp(ato2.god);
        njb njb2 = (njb)ResourceTree.dxj(cdi2.getResourceType());
        if (njb2 == null) {
            nhv.aav(5, "SFInventoryClient", "createInventoryItem() No ResourceListItem mapped to resourcetype " + cdi2.getResourceType());
            assert (false);
            return;
        }
        if (ResourceTree.adz(njb2.getType(), SFResourceConstants.ulq)) {
            float f = SFResourceConstants.bsm(njb2.getType());
            if (f <= 0.0f) {
                nhv.aav(5, "SFInventoryClient", "createInventoryItem() Quality is invalid for '" + njb2.getName() + "'");
            } else {
                afu afu2 = new afu();
                afu2.setType(1088);
                afu2.aak(f);
                cdi2.aag(afu2);
            }
        }
        cdi2.aac(njb2.fnn());
        if (this.arx(cdi2.getGUID())) {
            nhv.aav(5, "SFInventoryClient", "createInventoryItem() Inventory " + String.valueOf(this.GUID) + " already contains item " + String.valueOf(cdi2.getGUID()));
            nhv.aav(5, "SFInventoryClient", "createInventoryItem() " + String.valueOf(cdi2));
            assert (false);
            return;
        }
        cem cem2 = this.oie.atn(ato2.gpb);
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryClient", "createInventoryItem() ContainerItem " + String.valueOf(ato2.gpb) + " was not found for item " + String.valueOf(cdi2.getGUID()));
            return;
        }
        this.aaa(cdi2, cem2);
        if ((ato2.goz & 1) > 0) {
            this.aaa(cdi2, ato2);
        }
    }

    private void aaa(cdi cdi2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        cem cem2 = this.oie.atn(cdi2.getGUID());
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryClient", "changeParentItem() ItemNode for item " + String.valueOf(cdi2.getGUID()) + " was not found.");
            return;
        }
        cem cem3 = this.oie.atn(sFGUID);
        if (cem3 == null) {
            nhv.aav(5, "SFInventoryClient", "changeParentItem() ItemNode for new parentitem " + String.valueOf(sFGUID) + " was not found.");
            return;
        }
        assert (cem2.fru() != null);
        assert (cem2.fru().aal(cem2));
        this.aab(1, cdi2);
        cem cem4 = cem2.fru();
        cem4.aam(cem2);
        cem3.aaj(cem2);
        if (sFGUID2 != null) {
            cdi2.ati(this.asb(sFGUID2));
        } else {
            cdi2.ati(null);
        }
        this.aaa(1, cem4.frw());
        this.aaa(1, cem3.frw());
    }

    private void aal(cdi cdi2) {
        assert (cdi2 != null);
        this.aab(1, cdi2);
        this.aak(cdi2);
        this.arz(cdi2.getGUID());
        if (cdi2.fnx() && this.ask(cdi2.getGUID()) != null) {
            this.asl(cdi2.getGUID());
        }
        if (!this.Initialized) {
            return;
        }
        if (this.fmt()) {
            nlg[] nlgArray = new nlg[]{new nly(cdi2.getDisplayName()), new nly(String.valueOf(cdi2.byd()))};
            this.aao(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_REMOVED, nlgArray);
        }
        if (this.oin.contains(cdi2.getGUID())) {
            this.oin.remove(cdi2.getGUID());
            this.asg(cdi2.getGUID());
        }
        if (cdi2.fno() != null) {
            this.abq(cdi2.getGUID(), cdi2.fno());
            this.MessageDelegator.bel(cdi2.fno());
            cdi2.asn(null);
        }
        this.oie.frn();
        if (this.oid instanceof cuv) {
            ((cuv)this.oid).hag().fos().asm(cdi2.getGUID());
        }
    }

    private void aaa(cdi cdi2, float f) {
        assert (cdi2 != null);
        cdi2.abp(f);
        if (cdi2.fnx()) {
            this.aaa(1, cdi2);
        }
        this.aab(1, cdi2);
    }

    public final void aam(int n, SFGUID sFGUID) {
        assert (n > 0);
        assert (sFGUID != null);
        cem cem2 = this.oie.atn(sFGUID);
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryClient", "notifyParentItemObservers() ItemNode for item " + String.valueOf(sFGUID) + " was not found.");
            assert (false);
            return;
        }
        assert (cem2.fru() != null);
        this.bbp(n);
        this.aaa(n, cem2.fru().frw());
    }

    protected final void aaa(int n, ceh ceh2) {
        assert (n > 0);
        assert (ceh2 != null);
        if (ceh2 instanceof cco) {
            SFContainerViewManager sFContainerViewManager = (SFContainerViewManager)this.oim.get(ceh2.getGUID());
            if (sFContainerViewManager != null) {
                sFContainerViewManager.bbk(n);
            }
        } else if (ceh2 instanceof cdi) {
            SFContainerViewManager sFContainerViewManager;
            cdi cdi2 = (cdi)ceh2;
            if (cdi2.fnx() && (sFContainerViewManager = (SFContainerViewManager)this.oim.get(ceh2.getGUID())) != null) {
                sFContainerViewManager.bbk(n);
            }
        } else {
            nhv.aav(5, "SFInventoryClient", "notifyContainerViewManagerObservers() Item " + String.valueOf(ceh2.getGUID()) + " has invalid type: " + ceh2.getClass().getSimpleName());
            return;
        }
    }

    public final void aab(int n, ceh ceh2) {
        assert (n > 0);
        assert (ceh2 != null);
        cem cem2 = this.oie.atn(ceh2.getGUID());
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryClient", "notifyParentItemObservers() ItemNode for item " + String.valueOf(ceh2.getGUID()) + " was not found.");
            assert (false);
            return;
        }
        assert (cem2.fru() != null);
        this.bbp(n);
        this.aaa(n, cem2.fru().frw());
    }

    protected final void aao(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void fmu() {
        Iterator iterator = this.oin.iterator();
        while (iterator.hasNext()) {
            this.asg((SFGUID)iterator.next());
        }
        this.oin.clear();
    }

    private void asf(SFGUID sFGUID) {
        assert (sFGUID != null);
        gep gep2 = (gep)this.MessageDelegator.aap(12292, this.GUID, net.bowd);
        gep2.aake = 1;
        gep2.aakf = sFGUID;
        this.MessageDelegator.abd(gep2);
    }

    private void asg(SFGUID sFGUID) {
        assert (sFGUID != null);
        gev gev2 = (gev)this.MessageDelegator.aap(12293, this.GUID, net.bowd);
        gev2.aakf = sFGUID;
        this.MessageDelegator.abd(gev2);
    }

    public final SFGUID ash(SFGUID sFGUID) {
        assert (this.oim != null);
        return this.aav(sFGUID, true);
    }

    private final void aaa(fvp fvp2) {
        if (fvp2.ewp == null) {
            return;
        }
        if (fvp2.aihq == null || fvp2.aihq.length == 0) {
            return;
        }
        cem cem2 = this.oie.atn(fvp2.ewp);
        if (cem2 == null || !cem2.frx()) {
            return;
        }
        HashMap hashMap = new HashMap();
        for (int n : fvp2.aihq) {
            this.aaa(hashMap, cem2, n);
        }
        fvq fvq2 = (fvq)this.MessageDelegator.aap(8016, this.GUID, fvp2.aej());
        fvq2.ahwg = fvp2.ewp;
        fvq2.aihr = hashMap;
        this.MessageDelegator.abd(fvq2);
    }

    private boolean aaa(Map map2, cem cem2, int n) {
        boolean bl = false;
        for (cem cem3 : cem2.frv()) {
            if (!(cem3.frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)cem3.frw();
            if (SFGamelogicInfo.sby().adz(cdi2.getResourceType(), n)) {
                map2.put(cem3.frw().getGUID(), cdi2.fnq());
                bl = true;
            }
            if (!cem3.frx() || !this.aaa(map2, cem3, n)) continue;
            if (!map2.containsKey(cem3.frw().getGUID())) {
                map2.put(cem3.frw().getGUID(), cdi2.fnq());
            }
            bl = true;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final SFGUID aav(SFGUID sFGUID, boolean bl) {
        Object object;
        assert (this.oim != null);
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryClient", "createContainerViewManager() ItemGUID is null.");
            return null;
        }
        if (this.oim.containsKey(sFGUID)) {
            this.asl(sFGUID);
            return null;
        }
        cem cem2 = this.oie.atn(sFGUID);
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryClient", "createContainerViewManager() Item " + String.valueOf(sFGUID) + " was not found.");
            return null;
        }
        assert (cem2.frw() != null);
        assert (cem2.frw().getGUID() != null);
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = null;
        nlg nlg2 = null;
        if (this.oie.fri().frw().getGUID().equals(sFGUID)) {
            sFInventoryConstants$InventoryType = this.fmg();
            nlg2 = sFInventoryConstants$InventoryType == SFInventoryConstants$InventoryType.INVENTORY_LOOT_DROPPED_ITEM ? SFResourceConstants.bru(this.fmd().getResourceType()) : SFInventoryConstants$InventoryType.getInventoryUtterance(sFInventoryConstants$InventoryType);
        } else if (this.oie.frc() != null && this.oie.frc().getGUID().equals(sFGUID)) {
            sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_ENCHANTMENT;
            nlg2 = SFInventoryConstants$InventoryType.getInventoryUtterance(sFInventoryConstants$InventoryType);
        } else if (this.oie.fre() != null && this.oie.fre().getGUID().equals(sFGUID)) {
            sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_RESEARCH;
            nlg2 = SFInventoryConstants$InventoryType.getInventoryUtterance(sFInventoryConstants$InventoryType);
        } else if (this.oie.frg() != null && this.oie.frg().getGUID().equals(sFGUID)) {
            sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_PAPERDOLL;
            nlg2 = SFInventoryConstants$InventoryType.getInventoryUtterance(sFInventoryConstants$InventoryType);
        } else {
            if (!(cem2.frw() instanceof cdi)) {
                nhv.aav(5, "SFInventoryClient", "createContainerViewManager() Item " + String.valueOf(sFGUID) + " is not an inventoryitem: " + cem2.frw().getClass().getName());
                return null;
            }
            object = (cdi)cem2.frw();
            if (SFGamelogicInfo.sby().adz(((cdi)object).getResourceType(), SFResourceConstants.urt)) {
                sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_RUNE_BOOK;
                nlg2 = new nmc(((cdi)object).fnw().fjh());
            } else {
                if (!((cdi)object).fnx()) {
                    nhv.aav(5, "SFInventoryClient", "createContainerViewManager() Item " + String.valueOf(sFGUID) + " is not a container.");
                    return null;
                }
                sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_GENERIC;
                nlg2 = ((cdi)object).fnw();
            }
        }
        object = new SFContainerViewManager();
        ((SFObject)object).setGUID(this.MessageDelegator.kbu());
        ((SFContainerViewManager)object).aab(sFInventoryConstants$InventoryType);
        ((SFContainerViewManager)object).aaa(this);
        ((SFContainerViewManager)object).arw(sFGUID);
        ((SFContainerViewManager)object).aae(nlg2);
        ((SFContainerViewManager)object).akn(false);
        ((SFContainerViewManager)object).ako(bl);
        this.MessageDelegator.aaa((SFObject)object);
        this.oim.put(((SFContainerViewManager)object).cbp(), object);
        return ((SFObject)object).getGUID();
    }

    public final void asi(SFGUID sFGUID) {
        assert (this.oim != null);
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryClient", "createDynamicContainerViewManager() ItemGUID is null.");
            return;
        }
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_EXCHANGE;
        nlg nlg2 = SFInventoryConstants$InventoryType.getInventoryUtterance(sFInventoryConstants$InventoryType);
        SFContainerViewManager sFContainerViewManager = new SFContainerViewManager();
        sFContainerViewManager.setGUID(this.MessageDelegator.kbu());
        sFContainerViewManager.aab(sFInventoryConstants$InventoryType);
        sFContainerViewManager.aaa(this);
        sFContainerViewManager.arw(sFGUID);
        sFContainerViewManager.aae(nlg2);
        sFContainerViewManager.akn(true);
        sFContainerViewManager.ako(true);
        this.MessageDelegator.aaa(sFContainerViewManager);
        this.oim.put(sFContainerViewManager.cbp(), sFContainerViewManager);
    }

    public final SFContainerViewManager asj(SFGUID sFGUID) {
        assert (this.oim != null);
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryClient", "getContainerViewManager() ContainerViewManagerGUID is null.");
            return null;
        }
        for (SFContainerViewManager sFContainerViewManager : this.oim.values()) {
            if (!sFContainerViewManager.getGUID().equals(sFGUID)) continue;
            return sFContainerViewManager;
        }
        nhv.aav(5, "SFInventoryClient", "getContainerViewManager() ContainerViewManager " + String.valueOf(sFGUID) + " was not found.");
        return null;
    }

    public final SFGUID ask(SFGUID sFGUID) {
        assert (this.oim != null);
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryClient", "getContainerViewManagerGUID() ItemGUID is null.");
            return null;
        }
        SFContainerViewManager sFContainerViewManager = (SFContainerViewManager)this.oim.get(sFGUID);
        if (sFContainerViewManager != null) {
            return sFContainerViewManager.getGUID();
        }
        return null;
    }

    public final void fmv() {
        Iterator iterator = this.oim.values().iterator();
        while (iterator.hasNext()) {
            SFContainerViewManager sFContainerViewManager = (SFContainerViewManager)iterator.next();
            if (!this.arx(sFContainerViewManager.cbp())) {
                nhv.aav(5, "SFInventoryClient", "removeAllContainerViewManagers() Item " + String.valueOf(sFContainerViewManager.cbp()) + " was not found but viewmanager exists.");
                assert (false);
            }
            sFContainerViewManager.fli();
            iterator.remove();
        }
    }

    public final void asl(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryClient", "removeContainerViewManager() ItemGUID is null.");
            return;
        }
        if (!this.oim.containsKey(sFGUID)) {
            return;
        }
        SFContainerViewManager sFContainerViewManager = (SFContainerViewManager)this.oim.remove(sFGUID);
        sFContainerViewManager.fli();
        if (this.oim.isEmpty() && SFInventoryConstants.bbs(this.fmf())) {
            ((cdt)this.oid).fpe();
        }
    }

    @Override
    protected final void aaa(asq asq2) {
        assert (asq2 != null);
        switch (asq2.glt) {
            case 24: {
                this.aab((ato)asq2);
                break;
            }
            case 13: {
                this.aaa((atf)asq2);
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }

    protected void aab(cdi cdi2, ato ato2) {
        assert (cdi2 != null);
        assert (ato2 != null);
        cdi2.ami(ato2.gpd);
        if ((ato2.goz & 2) > 0) {
            this.aab(1, cdi2);
        }
        if ((ato2.goz & 0x40) > 0) {
            this.aaa(cdi2, this.asb(ato2.gpb), ato2.gpc);
        }
        if ((ato2.goz & 0x80) > 0) {
            this.aaa(cdi2, ato2.gjm);
        }
        if ((ato2.goz & 0x100) > 0) {
            this.aaa(cdi2, ato2.god);
        }
    }

    private cem eyo(int n) {
        switch (n) {
            case 1: {
                return this.oie.frb();
            }
            case 2: {
                return this.oie.frd();
            }
            case 5: {
                return this.oie.frf();
            }
            case 3: {
                return this.oie.frh();
            }
        }
        return null;
    }

    private void aaa(atf atf2) {
        Object object;
        cem cem2;
        assert (atf2 != null);
        atf2.GUID = this.asb(atf2.GUID);
        cem cem3 = cem2 = (atf2.goz & 1) > 0 ? this.eyo(atf2.goc) : null;
        if (cem2 != null && cem2.frw() != null && atf2.GUID.equals(cem2.frw().getGUID())) {
            object = (cco)cem2.frw();
            ((cco)object).god = atf2.god;
            this.aaa(1, (ceh)object);
        } else if ((atf2.goz & 1) > 0) {
            switch (atf2.goc) {
                case 1: {
                    object = new cct();
                    ((ceh)object).ath(atf2.GUID);
                    ((cco)object).god = atf2.god;
                    cem cem4 = new cem();
                    cem4.aab((ceh)object);
                    ((ceh)object).aab(cem4);
                    assert (!this.arx(((ceh)object).getGUID()));
                    assert (this.oie.frb() == null);
                    this.oie.aad(cem4);
                    break;
                }
                case 2: {
                    object = new ccu();
                    ((ceh)object).ath(atf2.GUID);
                    ((cco)object).god = atf2.god;
                    cem cem5 = new cem();
                    cem5.aab((ceh)object);
                    ((ceh)object).aab(cem5);
                    assert (!this.arx(((ceh)object).getGUID()));
                    assert (this.oie.frd() == null);
                    this.oie.aae(cem5);
                    break;
                }
                case 5: {
                    object = new cex();
                    ((ceh)object).ath(atf2.GUID);
                    ((cco)object).god = atf2.god;
                    cem cem6 = new cem();
                    cem6.aab((ceh)object);
                    ((ceh)object).aab(cem6);
                    this.oie.aaf(cem6);
                    break;
                }
                case 3: {
                    object = new cew();
                    ((ceh)object).ath(atf2.GUID);
                    ((cco)object).god = atf2.god;
                    cem cem7 = new cem();
                    cem7.aab((ceh)object);
                    ((ceh)object).aab(cem7);
                    assert (!this.arx(((ceh)object).getGUID()));
                    assert (this.oie.frh() == null);
                    this.oie.aag(cem7);
                    break;
                }
                default: {
                    nhv.aav(5, "SFInventoryClient", "handleContainerItemPropertyUpdate(ADD) Invalid containertype provided: " + atf2.goc);
                    assert (false);
                    return;
                }
            }
        }
        if ((atf2.goz & 0x100) > 0) {
            object = (cco)this.ary(atf2.GUID);
            if (object == null) {
                nhv.aav(5, "SFInventoryClient", "handleContainerItemPropertyUpdate() Could not find containeritem " + String.valueOf(atf2.GUID));
                assert (false);
                return;
            }
            ((cco)object).god = atf2.god;
            this.aaa(1, (ceh)object);
        }
        if ((atf2.goz & 4) > 0) {
            switch (atf2.goc) {
                case 1: {
                    object = this.oie.frb();
                    if (object == null) {
                        nhv.aav(5, "SFInventoryClient", "handleContainerItemPropertyUpdate() Could not find dynamic container " + String.valueOf(atf2.GUID));
                        return;
                    }
                    if (!((cem)object).frw().getGUID().equals(atf2.GUID)) {
                        nhv.aav(5, "SFInventoryClient", "handleContainerItemPropertyUpdate() DynamicContainer.GUID=" + String.valueOf(((cem)object).frw().getGUID()));
                        nhv.aav(5, "SFInventoryClient", "handleContainerItemPropertyUpdate() PropertyUpdate.GUID=" + String.valueOf(atf2.GUID));
                        return;
                    }
                    this.oie.frk();
                    break;
                }
                default: {
                    nhv.aav(5, "SFInventoryClient", "handleContainerItemPropertyUpdate(REMOVE) Invalid containertype provided: " + atf2.goc);
                    assert (false);
                    return;
                }
            }
        }
    }

    private void aab(ato ato2) {
        cdi cdi2;
        assert (ato2 != null);
        if (ato2.gpd == 0) {
            nhv.aav(5, "SFInventoryClient", "handleInventoryItemPropertyUpdate() PersistentID is 0 in " + String.valueOf(ato2));
        }
        ato2.GUID = this.asb(ato2.GUID);
        if ((ato2.goz & 1) > 0) {
            ato2.gpb = this.asb(ato2.gpb);
            cdi2 = this.ase(ato2.GUID);
            if (cdi2 != null) {
                nhv.aav(5, "SFInventoryClient", "handleInventoryItemPropertyUpdate(ADD) Item already exists: " + String.valueOf(cdi2));
                assert (false);
            } else {
                this.aaa(ato2);
            }
        }
        if ((ato2.goz & 2) > 0) {
            ato2.gpb = this.asb(ato2.gpb);
            if (!this.arx(ato2.GUID)) {
                this.aaa(ato2);
            }
        }
        if ((ato2.goz & 8) > 0) {
            cdi2 = this.ase(ato2.GUID);
            if (cdi2 == null) {
                nhv.aav(5, "SFInventoryClient", "handleInventoryItemPropertyUpdate(UPDATE) Item " + String.valueOf(ato2.GUID) + " was not found.");
                return;
            }
            this.aab(cdi2, ato2);
        }
        if ((ato2.goz & 4) > 0) {
            cdi2 = this.ase(ato2.GUID);
            if (cdi2 == null) {
                nhv.aav(5, "SFInventoryClient", "handleInventoryItemPropertyUpdate(REMOVE) Item " + String.valueOf(ato2.GUID) + " was not found.");
                return;
            }
            this.aal(cdi2);
        }
    }

    private void aaa(cdi cdi2, int n) {
        assert (cdi2 != null);
        int n2 = cdi2.byd();
        cdi2.akx(n);
        this.aab(1, cdi2);
        int n3 = cdi2.byd() - n2;
        if (n3 > 0) {
            nlg[] nlgArray = new nlg[]{new nly(cdi2.getDisplayName()), new nly(String.valueOf(n3)), new nly(String.valueOf(cdi2.byd()))};
            this.aao(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_ADDED_CHANGE_QUANTITY, nlgArray);
        }
    }
}


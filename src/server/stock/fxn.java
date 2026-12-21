// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class fxn
extends kna {
    private Map gYH = null;
    private final Set gYI = kvs.cgA();

    public fxn() {
        this(32);
    }

    public fxn(int n2) {
        super(n2);
        this.gYH = kvs.cgz();
    }

    public final float aYk() {
        if (!(this.fGQ instanceof dll)) {
            return 0.0f;
        }
        dll dll2 = (dll)this.fGQ;
        ljf ljf2 = (ljf)dll2.aqI().c(SFSessionConstants$SessionTypes.SESSION_VENDOR);
        if (ljf2 == null) {
            return 1.0f;
        }
        if (ljf2.cmC() == null) {
            dkh.c(5, "SFInventoryClient", "getVendorBuyAdjustmentValue() VendorObject is null.");
            return 1.0f;
        }
        if (ljf2.cmC().bhC() == null) {
            dkh.c(5, "SFInventoryClient", "getVendorBuyAdjustmentValue() InteractionManager is null.");
            return 1.0f;
        }
        return ljf2.cmC().bhC().cee();
    }

    @Override
    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.aic();
        this.aYm();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 12294: {
                this.handleObserverObserveStatusMessage((kae)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(jnu jnu2) {
        switch (jnu2.caC()) {
            case 7959: 
            case 7960: 
            case 7969: 
            case 7999: {
                assert (this.fGQ != null);
                jnu2.hD(this.fGQ.getGUID());
                this.MessageDelegator.y(jnu2);
                break;
            }
            case 7977: {
                this.a((ac)jnu2);
                break;
            }
            default: {
                super.a(jnu2);
            }
        }
    }

    @Override
    protected final void a(SFGUID sFGUID, int n2, dsy dsy2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (dsy2 != null);
        buk buk2 = this.mb(sFGUID);
        if (buk2 == null) {
            dkh.c(5, "SFInventoryClient", "handleItemAttribute() No item with WiretapGUID=" + sFGUID + " was found.");
            return;
        }
        block0 : switch (n2) {
            case 1: 
            case 2: {
                switch (dsy2.getDataType()) {
                    case 1: {
                        this.a(buk2, sFGUID, n2, (bee)dsy2);
                        break block0;
                    }
                    case 2: {
                        this.a(buk2, sFGUID, n2, (efr)dsy2);
                        break block0;
                    }
                    case 3: {
                        this.a(buk2, sFGUID, n2, (biu)dsy2);
                        break block0;
                    }
                    case 6: {
                        this.a(buk2, sFGUID, n2, (avv)dsy2);
                        break block0;
                    }
                    case 7: {
                        this.a(buk2, sFGUID, n2, (eme)dsy2);
                        break block0;
                    }
                }
                dkh.c(5, "SFInventoryClient", "handleItemAttribute() Unhandled datatype provided: '" + dsy2.auq() + "'");
                return;
            }
            default: {
                dkh.c(5, "SFInventoryClient", "handleItemAttribute() Invalid EventType provided: " + n2);
                return;
            }
        }
    }

    @Override
    protected void hE() {
        assert (this.Initialized);
        super.hE();
        aji aji2 = this.kBf.api();
        this.kBf.reset();
        this.a(aji2, this.kBf.api());
        this.kBf.apm();
    }

    protected boolean aYl() {
        return false;
    }

    private void a(aji aji2, aji aji3) {
        assert (aji2 != null);
        assert (aji3 != null);
        if (!aji2.xB()) {
            return;
        }
        List list = aji2.xz();
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object;
            aji aji4 = (aji)list.get(i2);
            if (aji4.xA() instanceof cip) {
                object = this.kBf.fp(aji4.xA().getGUID());
                if (object == null) {
                    object = aji4.xD();
                }
                this.a(aji4, (aji)object);
                continue;
            }
            if (aji4.xA() instanceof buk) {
                object = (buk)aji4.xA();
                this.a((buk)object, aji3);
                if (!((buk)object).zv()) continue;
                aji aji5 = this.kBf.fp(((jyq)object).getGUID());
                this.a(aji4, aji5);
                continue;
            }
            dkh.c(5, "SFInventoryPlayerClient", "addChildNodeItems() Invalid itembase found: " + aji4.xA());
            assert (false);
        }
    }

    private void a(ac ac2) {
        Object object;
        if (ac2.aI == null) {
            dkh.c(5, "SFInventoryClient", "handleDynamicContainerContentRequest() DynamicContainerGUID is null.");
            return;
        }
        gkw[] gkwArray = null;
        aji aji2 = this.kBf.apd();
        if (aji2 == null) {
            dkh.c(5, "SFInventoryClient", "handleDynamicContainerContentRequest() Could not find dynamic container " + ac2.aI);
        } else if (!aji2.xA().getGUID().equals(ac2.aI)) {
            dkh.c(5, "SFInventoryClient", "handleDynamicContainerContentRequest() DynamicContainer.GUID=" + aji2.xA().getGUID());
            dkh.c(5, "SFInventoryClient", "handleDynamicContainerContentRequest() Request.DynamicContainerGUID=" + ac2.aI);
        } else {
            object = aji2.xz();
            if (object == null) {
                dkh.c(5, "SFInventoryClient", "handleDynamicContainerContentRequest() Dynamic container is empty: " + aji2);
            } else {
                gkwArray = new gkw[object.size()];
                int n2 = object.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    aji aji3 = (aji)object.get(i2);
                    buk buk2 = (buk)aji3.xA();
                    gkwArray[i2] = buk2.WX();
                }
            }
        }
        object = (hgu)this.MessageDelegator.a(7978, this.GUID, ac2.cC());
        ((hgu)object).aI = ac2.aI;
        ((hgu)object).lv = gkwArray;
        this.MessageDelegator.w((SFMessageBase)object);
    }

    private void a(buk buk2, SFGUID sFGUID, int n2, bee bee2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (bee2 != null);
        buk2.c(bee2);
        this.b(1, buk2);
    }

    private void a(buk buk2, SFGUID sFGUID, int n2, efr efr2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (efr2 != null);
        efr efr3 = buk2.jt(efr2.getType());
        if (efr3 != null && efr3.OX() == efr2.OX()) {
            return;
        }
        buk2.c((dsy)efr2);
        int n3 = efr2.getType();
        if (n3 == 1104) {
            this.kBf.apm();
        }
        this.a(1, buk2);
        this.b(1, buk2);
        if (nc.bq(n3)) {
            if (buk2.Xa()) {
                this.kBf.apk();
            }
        } else if (nc.bs(n3)) {
            boolean bl2 = false;
            if (buk2.WU()) {
                bl2 = false;
            } else if (ResourceTree.isDescendant(buk2.br(), lft.kZw)) {
                bl2 = true;
            }
            if (bl2) {
                drx drx2 = (drx)this.fGQ;
                drx2.l(buk2);
            }
        }
    }

    private void a(buk buk2, SFGUID sFGUID, int n2, biu biu2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (biu2 != null);
        biu biu3 = buk2.ju(biu2.getType());
        if (biu3 != null && biu3.NS() == biu2.NS()) {
            return;
        }
        buk2.c(biu2);
        this.a(1, buk2);
        this.b(1, buk2);
    }

    private void hw(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this.fGQ != null);
        assert (sFGUID != null);
        buk buk2 = this.e(sFGUID);
        if (buk2 == null) {
            dkh.c(5, "SFInventoryClient", "handleItemObserved() Could not find item " + sFGUID);
            return;
        }
        fln fln2 = gsr.xr(buk2.br());
        if (fln2 != null && fln2.ggS.length > 0) {
            buk2.dL(this.MessageDelegator.DT());
            this.a(buk2.getGUID(), buk2.WT(), fln2.ggS, fln2.fXI, fln2.fXJ);
        }
    }

    private void a(buk buk2, SFGUID sFGUID, int n2, eme eme2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (eme2 != null);
        buk2.c(eme2);
        this.b(1, buk2);
    }

    private void a(buk buk2, SFGUID sFGUID, int n2, avv avv2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (avv2 != null);
        buk2.c(avv2);
        this.b(1, buk2);
    }

    private void handleObserverObserveStatusMessage(kae kae2) {
        assert (this.Initialized);
        assert (this.fGQ != null);
        if (kae2.jXC == null) {
            dkh.c(5, "SFInventoryClient", "handleObserverObserveStatusMessage() ObservedObjectGUID is null.");
            return;
        }
        if (!this.kBf.fn(kae2.jXC)) {
            dkh.c(5, "SFInventoryClient", "handleObserverObserveStatusMessage() Could not find observed item " + kae2.jXC);
            return;
        }
        if (!this.gYI.contains(kae2.jXC)) {
            dkh.c(5, "SFInventoryClient", "handleObserverObserveStatusMessage() StatusObserver for item " + kae2.jXC + " is not registered.");
            assert (false);
            return;
        }
        this.hw(kae2.jXC);
        this.gYI.remove(kae2.jXC);
    }

    public final buk e(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryClient", "getInventoryItem() ItemGUID is null.");
            return null;
        }
        jyq jyq2 = this.fo(sFGUID);
        if (jyq2 == null) {
            return null;
        }
        if (jyq2 instanceof buk) {
            return (buk)jyq2;
        }
        dkh.c(5, "SFInventoryClient", "getInventoryItem() Item " + sFGUID + " is not an inventoryitem: " + jyq2.getClass().getName());
        return null;
    }

    protected void a(buk buk2, gpo gpo2) {
    }

    protected void r(buk buk2) {
    }

    private void a(buk buk2, aji aji2) {
        hbe[] hbeArray;
        assert (buk2 != null);
        assert (buk2.WT() == null);
        assert (aji2 != null);
        this.b((jyq)buk2, aji2);
        if (!this.Initialized || this.fGQ == null) {
            return;
        }
        this.b(1, buk2);
        if (this.aYl()) {
            hbeArray = new hbe[]{new lns(buk2.getDisplayName())};
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_ADDED, hbeArray);
        }
        if ((hbeArray = gsr.xr(buk2.br())) != null) {
            this.dY(buk2.getGUID());
            if (this.gYI.contains(buk2.getGUID())) {
                dkh.c(5, "SFInventoryClient", "addInventoryItem() There already exists a statusobserver for " + buk2);
                assert (false);
                return;
            }
            this.gYI.add(buk2.getGUID());
        }
        this.kBf.apm();
    }

    private void a(gpo gpo2) {
        assert (gpo2 != null);
        buk buk2 = new buk();
        buk2.setGUID(gpo2.GUID);
        buk2.S(gpo2.ResourceType);
        buk2.jo(gpo2.ka);
        buk2.aa(gpo2.jW);
        buk2.setWeight(gpo2.oN);
        cex cex2 = (cex)ResourceTree.pi(buk2.br());
        if (cex2 == null) {
            dkh.c(5, "SFInventoryClient", "createInventoryItem() No ResourceListItem mapped to resourcetype " + buk2.br());
            assert (false);
            return;
        }
        if (ResourceTree.isDescendant(cex2.getType(), lft.laI)) {
            float f2 = lft.JC(cex2.getType());
            if (f2 <= 0.0f) {
                dkh.c(5, "SFInventoryClient", "createInventoryItem() Quality is invalid for '" + cex2.getName() + "'");
            } else {
                efr efr2 = new efr();
                efr2.setType(1088);
                efr2.cL(f2);
                buk2.c((dsy)efr2);
            }
        }
        buk2.a(cex2.zr());
        if (this.lZ(buk2.getGUID())) {
            dkh.c(5, "SFInventoryClient", "createInventoryItem() Inventory " + this.GUID + " already contains item " + buk2.getGUID());
            dkh.c(5, "SFInventoryClient", "createInventoryItem() " + buk2);
            assert (false);
            return;
        }
        aji aji2 = this.kBf.fp(gpo2.Mc);
        if (aji2 == null) {
            dkh.c(5, "SFInventoryClient", "createInventoryItem() ContainerItem " + gpo2.Mc + " was not found for item " + buk2.getGUID());
            return;
        }
        this.a(buk2, aji2);
        if ((gpo2.aGI & 1) > 0) {
            this.a(buk2, gpo2);
        }
    }

    private void a(buk buk2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        aji aji2 = this.kBf.fp(buk2.getGUID());
        if (aji2 == null) {
            dkh.c(5, "SFInventoryClient", "changeParentItem() ItemNode for item " + buk2.getGUID() + " was not found.");
            return;
        }
        aji aji3 = this.kBf.fp(sFGUID);
        if (aji3 == null) {
            dkh.c(5, "SFInventoryClient", "changeParentItem() ItemNode for new parentitem " + sFGUID + " was not found.");
            return;
        }
        assert (aji2.xy() != null);
        assert (aji2.xy().d(aji2));
        this.b(1, buk2);
        aji aji4 = aji2.xy();
        aji4.e(aji2);
        aji3.b(aji2);
        if (sFGUID2 != null) {
            buk2.ez(this.eI(sFGUID2));
        } else {
            buk2.ez(null);
        }
        this.a(1, aji4.xA());
        this.a(1, aji3.xA());
    }

    private void s(buk buk2) {
        assert (buk2 != null);
        this.b(1, buk2);
        this.r(buk2);
        this.ma(buk2.getGUID());
        if (buk2.zv() && this.hB(buk2.getGUID()) != null) {
            this.hC(buk2.getGUID());
        }
        if (!this.Initialized) {
            return;
        }
        if (this.aYl()) {
            hbe[] hbeArray = new hbe[]{new lns(buk2.getDisplayName())};
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_REMOVED, hbeArray);
        }
        if (this.gYI.contains(buk2.getGUID())) {
            this.gYI.remove(buk2.getGUID());
            this.hx(buk2.getGUID());
        }
        if (buk2.WT() != null) {
            this.X(buk2.getGUID(), buk2.WT());
            this.MessageDelegator.gA(buk2.WT());
            buk2.dL(null);
        }
        this.kBf.apm();
        if (this.fGQ instanceof dll) {
            ((dll)this.fGQ).eR().aKh().eX(buk2.getGUID());
        }
    }

    private void a(buk buk2, float f2) {
        assert (buk2 != null);
        buk2.setWeight(f2);
        if (buk2.zv()) {
            this.a(1, buk2);
        }
        this.b(1, buk2);
    }

    public final void j(int n2, SFGUID sFGUID) {
        assert (n2 > 0);
        assert (sFGUID != null);
        aji aji2 = this.kBf.fp(sFGUID);
        if (aji2 == null) {
            dkh.c(5, "SFInventoryClient", "notifyParentItemObservers() ItemNode for item " + sFGUID + " was not found.");
            assert (false);
            return;
        }
        assert (aji2.xy() != null);
        this.cS(n2);
        this.a(n2, aji2.xy().xA());
    }

    protected final void a(int n2, jyq jyq2) {
        assert (n2 > 0);
        assert (jyq2 != null);
        if (jyq2 instanceof cip) {
            abk abk2 = (abk)this.gYH.get(jyq2.getGUID());
            if (abk2 != null) {
                abk2.cS(n2);
            }
        } else if (jyq2 instanceof buk) {
            abk abk3;
            buk buk2 = (buk)jyq2;
            if (buk2.zv() && (abk3 = (abk)this.gYH.get(jyq2.getGUID())) != null) {
                abk3.cS(n2);
            }
        } else {
            dkh.c(5, "SFInventoryClient", "notifyContainerViewManagerObservers() Item " + jyq2.getGUID() + " has invalid type: " + jyq2.getClass().getSimpleName());
            return;
        }
    }

    protected final void b(int n2, jyq jyq2) {
        assert (n2 > 0);
        assert (jyq2 != null);
        aji aji2 = this.kBf.fp(jyq2.getGUID());
        if (aji2 == null) {
            dkh.c(5, "SFInventoryClient", "notifyParentItemObservers() ItemNode for item " + jyq2.getGUID() + " was not found.");
            assert (false);
            return;
        }
        assert (aji2.xy() != null);
        this.cS(n2);
        this.a(n2, aji2.xy().xA());
    }

    protected final void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe[] hbeArray) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, bvd.cXO);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void aYm() {
        Iterator iterator = this.gYI.iterator();
        while (iterator.hasNext()) {
            this.hx((SFGUID)iterator.next());
        }
        this.gYI.clear();
    }

    private void dY(SFGUID sFGUID) {
        assert (sFGUID != null);
        kz kz2 = (kz)this.MessageDelegator.a(12292, this.GUID, bvd.cUM);
        kz2.ri = 1;
        kz2.rj = sFGUID;
        this.MessageDelegator.w(kz2);
    }

    private void hx(SFGUID sFGUID) {
        assert (sFGUID != null);
        hki hki2 = (hki)this.MessageDelegator.a(12293, this.GUID, bvd.cUM);
        hki2.rj = sFGUID;
        this.MessageDelegator.w(hki2);
    }

    public final SFGUID hy(SFGUID sFGUID) {
        assert (this.gYH != null);
        return this.n(sFGUID, true);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final SFGUID n(SFGUID sFGUID, boolean bl2) {
        Object object;
        assert (this.gYH != null);
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryClient", "createContainerViewManager() ItemGUID is null.");
            return null;
        }
        if (this.gYH.containsKey(sFGUID)) {
            this.hC(sFGUID);
            return null;
        }
        aji aji2 = this.kBf.fp(sFGUID);
        if (aji2 == null) {
            dkh.c(5, "SFInventoryClient", "createContainerViewManager() Item " + sFGUID + " was not found.");
            return null;
        }
        assert (aji2.xA() != null);
        assert (aji2.xA().getGUID() != null);
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = null;
        hbe hbe2 = null;
        if (this.kBf.api().xA().getGUID().equals(sFGUID)) {
            sFInventoryConstants$InventoryType = this.ccU();
            hbe2 = SFInventoryConstants$InventoryType.getInventoryUtterance(sFInventoryConstants$InventoryType);
        } else if (this.kBf.ape() != null && this.kBf.ape().getGUID().equals(sFGUID)) {
            sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_ENCHANTMENT;
            hbe2 = SFInventoryConstants$InventoryType.getInventoryUtterance(sFInventoryConstants$InventoryType);
        } else if (this.kBf.apg() != null && this.kBf.apg().getGUID().equals(sFGUID)) {
            sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_PAPERDOLL;
            hbe2 = SFInventoryConstants$InventoryType.getInventoryUtterance(sFInventoryConstants$InventoryType);
        } else {
            if (!(aji2.xA() instanceof buk)) {
                dkh.c(5, "SFInventoryClient", "createContainerViewManager() Item " + sFGUID + " is not an inventoryitem: " + aji2.xA().getClass().getName());
                return null;
            }
            object = (buk)aji2.xA();
            if (!((buk)object).zv()) {
                dkh.c(5, "SFInventoryClient", "createContainerViewManager() Item " + sFGUID + " is not a container.");
                return null;
            }
            sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_GENERIC;
            hbe2 = ((buk)object).WY();
        }
        object = new abk();
        ((kof)object).setGUID(this.MessageDelegator.DT());
        ((abk)object).a(sFInventoryConstants$InventoryType);
        ((abk)object).a(this);
        ((abk)object).aM(sFGUID);
        ((abk)object).d(hbe2);
        ((abk)object).ay(false);
        ((abk)object).az(bl2);
        this.MessageDelegator.a((kof)object);
        this.gYH.put(((abk)object).rL(), object);
        return ((kof)object).getGUID();
    }

    public final void hz(SFGUID sFGUID) {
        assert (this.gYH != null);
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryClient", "createDynamicContainerViewManager() ItemGUID is null.");
            return;
        }
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_EXCHANGE;
        hbe hbe2 = SFInventoryConstants$InventoryType.getInventoryUtterance(sFInventoryConstants$InventoryType);
        abk abk2 = new abk();
        abk2.setGUID(this.MessageDelegator.DT());
        abk2.a(sFInventoryConstants$InventoryType);
        abk2.a(this);
        abk2.aM(sFGUID);
        abk2.d(hbe2);
        abk2.ay(true);
        abk2.az(true);
        this.MessageDelegator.a(abk2);
        this.gYH.put(abk2.rL(), abk2);
    }

    public final abk hA(SFGUID sFGUID) {
        assert (this.gYH != null);
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryClient", "getContainerViewManager() ContainerViewManagerGUID is null.");
            return null;
        }
        for (abk abk2 : this.gYH.values()) {
            if (!abk2.getGUID().equals(sFGUID)) continue;
            return abk2;
        }
        dkh.c(5, "SFInventoryClient", "getContainerViewManager() ContainerViewManager " + sFGUID + " was not found.");
        return null;
    }

    public final SFGUID hB(SFGUID sFGUID) {
        assert (this.gYH != null);
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryClient", "getContainerViewManagerGUID() ItemGUID is null.");
            return null;
        }
        abk abk2 = (abk)this.gYH.get(sFGUID);
        if (abk2 != null) {
            return abk2.getGUID();
        }
        return null;
    }

    public final void aic() {
        Iterator iterator = this.gYH.values().iterator();
        while (iterator.hasNext()) {
            abk abk2 = (abk)iterator.next();
            if (!this.lZ(abk2.rL())) {
                dkh.c(5, "SFInventoryClient", "removeAllContainerViewManagers() Item " + abk2.rL() + " was not found but viewmanager exists.");
                assert (false);
            }
            abk2.nA();
            iterator.remove();
        }
    }

    public final void hC(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryClient", "removeContainerViewManager() ItemGUID is null.");
            return;
        }
        if (!this.gYH.containsKey(sFGUID)) {
            return;
        }
        abk abk2 = (abk)this.gYH.remove(sFGUID);
        abk2.nA();
        if (this.gYH.isEmpty() && gsr.xl(this.rY())) {
            ((jdv)this.fGQ).atG();
        }
    }

    @Override
    protected final void b(enm enm2) {
        assert (enm2 != null);
        switch (enm2.ftF) {
            case 24: {
                this.b((gpo)enm2);
                break;
            }
            case 13: {
                this.a((cdp)enm2);
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }

    protected void b(buk buk2, gpo gpo2) {
        assert (buk2 != null);
        assert (gpo2 != null);
        buk2.jo(gpo2.ka);
        if ((gpo2.aGI & 2) > 0) {
            this.b(1, buk2);
        }
        if ((gpo2.aGI & 0x40) > 0) {
            this.a(buk2, this.eI(gpo2.Mc), gpo2.dFL);
        }
        if ((gpo2.aGI & 0x80) > 0) {
            this.a(buk2, gpo2.jW);
        }
        if ((gpo2.aGI & 0x100) > 0) {
            this.a(buk2, gpo2.oN);
        }
    }

    private void a(cdp cdp2) {
        Object object;
        assert (cdp2 != null);
        cdp2.GUID = this.eI(cdp2.GUID);
        if ((cdp2.aGI & 1) > 0) {
            switch (cdp2.dzG) {
                case 1: {
                    object = new lbi();
                    ((jyq)object).setGUID(cdp2.GUID);
                    ((cip)object).oN = cdp2.oN;
                    aji aji2 = new aji();
                    aji2.a((jyq)object);
                    ((jyq)object).l(aji2);
                    assert (!this.lZ(((jyq)object).getGUID()));
                    assert (this.kBf.apd() == null);
                    this.kBf.g(aji2);
                    break;
                }
                case 2: {
                    object = new lnh();
                    ((jyq)object).setGUID(cdp2.GUID);
                    ((cip)object).oN = cdp2.oN;
                    aji aji3 = new aji();
                    aji3.a((jyq)object);
                    ((jyq)object).l(aji3);
                    assert (!this.lZ(((jyq)object).getGUID()));
                    assert (this.kBf.apf() == null);
                    this.kBf.h(aji3);
                    break;
                }
                case 3: {
                    object = new ewq();
                    ((jyq)object).setGUID(cdp2.GUID);
                    ((cip)object).oN = cdp2.oN;
                    aji aji4 = new aji();
                    aji4.a((jyq)object);
                    ((jyq)object).l(aji4);
                    assert (!this.lZ(((jyq)object).getGUID()));
                    assert (this.kBf.aph() == null);
                    this.kBf.i(aji4);
                    break;
                }
                default: {
                    dkh.c(5, "SFInventoryClient", "handleContainerItemPropertyUpdate(ADD) Invalid containertype provided: " + cdp2.dzG);
                    assert (false);
                    return;
                }
            }
        }
        if ((cdp2.aGI & 0x100) > 0) {
            object = (cip)this.fo(cdp2.GUID);
            if (object == null) {
                dkh.c(5, "SFInventoryClient", "handleContainerItemPropertyUpdate() Could not find containeritem " + cdp2.GUID);
                assert (false);
                return;
            }
            ((cip)object).oN = cdp2.oN;
            this.a(1, (jyq)object);
        }
        if ((cdp2.aGI & 4) > 0) {
            switch (cdp2.dzG) {
                case 1: {
                    object = this.kBf.apd();
                    if (object == null) {
                        dkh.c(5, "SFInventoryClient", "handleContainerItemPropertyUpdate() Could not find dynamic container " + cdp2.GUID);
                        return;
                    }
                    if (!((aji)object).xA().getGUID().equals(cdp2.GUID)) {
                        dkh.c(5, "SFInventoryClient", "handleContainerItemPropertyUpdate() DynamicContainer.GUID=" + ((aji)object).xA().getGUID());
                        dkh.c(5, "SFInventoryClient", "handleContainerItemPropertyUpdate() PropertyUpdate.GUID=" + cdp2.GUID);
                        return;
                    }
                    this.kBf.apj();
                    break;
                }
                default: {
                    dkh.c(5, "SFInventoryClient", "handleContainerItemPropertyUpdate(REMOVE) Invalid containertype provided: " + cdp2.dzG);
                    assert (false);
                    return;
                }
            }
        }
    }

    private void b(gpo gpo2) {
        buk buk2;
        assert (gpo2 != null);
        if (gpo2.ka == 0) {
            dkh.c(5, "SFInventoryClient", "handleInventoryItemPropertyUpdate() PersistentID is 0 in " + gpo2);
        }
        gpo2.GUID = this.eI(gpo2.GUID);
        if ((gpo2.aGI & 1) > 0) {
            gpo2.Mc = this.eI(gpo2.Mc);
            buk2 = this.e(gpo2.GUID);
            if (buk2 != null) {
                dkh.c(5, "SFInventoryClient", "handleInventoryItemPropertyUpdate(ADD) Item already exists: " + buk2);
                assert (false);
            } else {
                this.a(gpo2);
            }
        }
        if ((gpo2.aGI & 2) > 0) {
            gpo2.Mc = this.eI(gpo2.Mc);
            if (!this.lZ(gpo2.GUID)) {
                this.a(gpo2);
            }
        }
        if ((gpo2.aGI & 8) > 0) {
            buk2 = this.e(gpo2.GUID);
            if (buk2 == null) {
                dkh.c(5, "SFInventoryClient", "handleInventoryItemPropertyUpdate(UPDATE) Item " + gpo2.GUID + " was not found.");
                return;
            }
            this.b(buk2, gpo2);
        }
        if ((gpo2.aGI & 4) > 0) {
            buk2 = this.e(gpo2.GUID);
            if (buk2 == null) {
                dkh.c(5, "SFInventoryClient", "handleInventoryItemPropertyUpdate(REMOVE) Item " + gpo2.GUID + " was not found.");
                return;
            }
            this.s(buk2);
        }
    }

    private void a(buk buk2, int n2) {
        assert (buk2 != null);
        float f2 = buk2.eo();
        buk2.aa(n2);
        this.b(1, buk2);
    }
}


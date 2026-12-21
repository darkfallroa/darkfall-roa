// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class gxu
extends kna {
    private int hMN = 0;
    private final Map hMO = kvs.cgz();
    private boolean hMP = false;
    private final HashSet hMQ = new HashSet();

    public gxu(int n) {
        super(n);
    }

    public final int blu() {
        return this.hMN;
    }

    public final void ya(int n) {
    }

    @Override
    protected void a(jnu jnu2) {
        switch (jnu2.caC()) {
            case 7940: {
                this.a((acy)jnu2);
                break;
            }
            case 7953: {
                this.a((gyo)jnu2);
                break;
            }
            case 7962: {
                this.a((bvp)jnu2);
                break;
            }
            case 7966: {
                this.a((gnb)jnu2);
                break;
            }
            case 7967: {
                this.a((ggo)jnu2);
                break;
            }
            case 7964: {
                this.a((fuk)jnu2);
                break;
            }
            case 7981: {
                this.a((kja)jnu2);
                break;
            }
            case 7974: {
                this.a((ikh)jnu2);
                break;
            }
            case 7983: {
                this.a((dqo)jnu2);
                break;
            }
            case 7987: {
                this.a((ejt)jnu2);
                break;
            }
            case 7988: {
                this.a((acu)jnu2);
                break;
            }
            case 7990: {
                this.a((ers)jnu2);
                break;
            }
            case 7991: {
                this.a((gnn)jnu2);
                break;
            }
            case 7992: {
                this.a((fah)jnu2);
                break;
            }
            case 7993: {
                this.a((knv)jnu2);
                break;
            }
            default: {
                super.a(jnu2);
            }
        }
    }

    private void a(ejt ejt2) {
        switch (ejt2.dzG) {
            case 1: {
                this.blx();
                break;
            }
            case 2: {
                lnh lnh2 = this.kBf.ape();
                if (lnh2 == null) {
                    dkh.c((int)5, (String)"SFInventoryServer", (String)"handleClearContainerMessage() EnchantmentContainer is null.");
                    return;
                }
                this.a((cip)lnh2, true);
                break;
            }
            case 3: {
                this.asV();
                break;
            }
            case 4: {
                if (ejt2.Mc == null) {
                    dkh.c((int)5, (String)"SFInventoryServer", (String)"handleClearContainerMessage() ContainerItemGUID is null.");
                    return;
                }
                buk buk2 = this.e(ejt2.Mc);
                if (buk2 == null) {
                    dkh.c((int)5, (String)"SFInventoryServer", (String)("handleClearContainerMessage() Could not find item " + ejt2.Mc));
                    return;
                }
                if (!buk2.zv()) {
                    dkh.c((int)5, (String)"SFInventoryServer", (String)("handleClearContainerMessage() Item " + buk2.getGUID() + " is not a container."));
                    dkh.c((int)5, (String)"SFInventoryServer", (String)("handleClearContainerMessage() " + buk2));
                    return;
                }
                this.D(buk2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleQueryContentRemoveMessage() Invalid containertype provided: " + ejt2.dzG));
                return;
            }
        }
    }

    private void a(acu acu2) {
        boolean bl = true;
        if (acu2.Mc == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemTransferCheckRequest() ContainerItemGUID is null.");
            bl = false;
        } else if (acu2.ahH <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemTransferCheckRequest() DepthOfSubTree is invalid.");
            bl = false;
        } else if (acu2.ahI <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemTransferCheckRequest() ItemCountInSubTree is invalid.");
            bl = false;
        } else if (acu2.ahJ <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemTransferCheckRequest() ItemResourceType is invalid.");
            bl = false;
        } else {
            bl = this.a(acu2.Mc, acu2.ahH, acu2.ahI, acu2.ahJ);
        }
        ktk ktk2 = (ktk)this.MessageDelegator.a(7989, this.GUID, acu2.cC());
        ktk2.kKo = bl;
        this.MessageDelegator.w((SFMessageBase)ktk2);
    }

    private void a(dqo dqo2) {
        if (dqo2.cDe == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleQueryContentRemoveMessage() ResourceQueryInfo is null.");
            return;
        }
        iup iup2 = dqo2.cDe;
        if (iup2.brV() == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleQueryContentRemoveMessage() InventoryGUID is null.");
            return;
        }
        if (!iup2.brV().equals((Object)this.GUID)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleQueryContentRemoveMessage() QueryInfo.InventoryGUID=" + iup2.brV()));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleQueryContentRemoveMessage() Inventory.GUID=" + this.GUID));
            return;
        }
        if (iup2.br() <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleQueryContentRemoveMessage() ResourceType is invalid.");
            return;
        }
        if (iup2.eo() <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleQueryContentRemoveMessage() Quantity is invalid.");
            return;
        }
        gkw[] gkwArray = iup2.apb();
        ajo[] ajoArray = iup2.bKv();
        if (gkwArray == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleQueryContentRemoveMessage() ItemInfos array is null.");
            return;
        }
        if (ajoArray == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleQueryContentRemoveMessage() ItemLockIDs array is null.");
            return;
        }
        if (gkwArray.length != ajoArray.length) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleQueryContentRemoveMessage() ItemInfos.length=" + gkwArray.length));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleQueryContentRemoveMessage() ItemLockIDs.length=" + ajoArray.length));
            return;
        }
        int n = gkwArray.length;
        for (int i = 0; i < n; ++i) {
            if (gkwArray[i].GUID == null) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleQueryContentRemoveMessage() GUID is null for iteminfo " + i));
                return;
            }
            if (gkwArray[i].ResourceType <= 0) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleQueryContentRemoveMessage() ResourceType is invalid for iteminfo " + i));
                return;
            }
            if (gkwArray[i].jW <= 0) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleQueryContentRemoveMessage() Quantity is invalid for iteminfo " + i));
                return;
            }
            if (!this.kBf.fn(gkwArray[i].GUID)) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleQueryContentRemoveMessage() Could not find item " + gkwArray[i]));
                return;
            }
            if (this.kBg.b(gkwArray[i].GUID, ajoArray[i])) continue;
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleQueryContentRemoveMessage() ItemLock " + i + " is not valid for iteminfo " + gkwArray[i]));
            return;
        }
        this.c(iup2);
    }

    private void a(fuk fuk2) {
        if (fuk2.ResourceTypes == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleQueryInfoRequest() ResourceTypes array is null.");
            return;
        }
        if (fuk2.aMt == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleQueryInfoRequest() Quantities array is null.");
            return;
        }
        if (fuk2.ResourceTypes.length != fuk2.aMt.length) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleQueryInfoRequest() ResourceTypes array and Quantities array have different length.");
            return;
        }
        SFInventoryConstants.ItemStateTypes itemStateTypes = SFInventoryConstants.ItemStateTypes.getItemStateType((int)fuk2.gUu);
        if (itemStateTypes == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleQueryInfoRequest() ItemStateType is invalid.");
            return;
        }
        iup[] iupArray = this.kBh.a(fuk2.ResourceTypes, fuk2.aMt, itemStateTypes, fuk2.gUv);
        boolean bl = false;
        if (iupArray == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleQueryInfoRequest() Could not perform any query.");
            bl = true;
        } else {
            int n = iupArray.length;
            for (int i = 0; i < n; ++i) {
                if (iupArray[i] != null) continue;
                bl = true;
                break;
            }
        }
        csc csc2 = (csc)this.MessageDelegator.a(7965, this.GUID, fuk2.cC());
        this.MessageDelegator.a((SFMessageBase)fuk2, (SFMessageBase)csc2);
        csc2.ResourceTypes = fuk2.ResourceTypes;
        csc2.aMt = fuk2.aMt;
        csc2.dYw = bl;
        if (!bl) {
            csc2.dYx = iupArray;
        }
        this.MessageDelegator.w((SFMessageBase)csc2);
    }

    private void a(bvp bvp2) {
        if (bvp2.cy) {
            boolean bl = this.kBg.bns();
            if (!bl) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSystemLockRequestMessage() SystemLock could not be set on inventory " + this.GUID));
                return;
            }
        } else {
            boolean bl = this.kBg.bnr();
            if (!bl) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSystemLockRequestMessage() SystemLock could not be released from inventory " + this.GUID));
                return;
            }
        }
    }

    private boolean a(SFGUID sFGUID, int n, int n2, int n3) {
        buk buk2;
        if (!DfGridInventory.accept(this, sFGUID, n3)) {
            return false;
        }
        if (!DfGridInventory.transfer(this, sFGUID)) {
            return false;
        }
        assert (this.Initialized);
        aji aji2 = this.kBf.fp(sFGUID);
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("performTransferCheck() Could not find item " + sFGUID));
            return false;
        }
        if (aji2.xA() instanceof buk && !(buk2 = (buk)aji2.xA()).zv()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("performTransferCheck() Item " + buk2.getGUID() + " is not a container."));
            return false;
        }
        int n4 = aji2.getDepth();
        if (n4 + n > 5) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"performTransferCheck() Max depth of subtree is exceeded.");
            dkh.c((int)5, (String)"SFInventoryServer", (String)("performTransferCheck() TargetContainerDepth=" + n4 + " DepthOfSubTree=" + n));
            return false;
        }
        int n5 = this.kBf.aoX().size();
        if (n5 + n2 > 2000) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"performTransferCheck() Max number of items in inventory is reached.");
            return false;
        }
        int n6 = this.kBh.sM(n3);
        if (n6 >= 999) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"performTransferCheck() Max number of equal items in inventory is reached.");
            return false;
        }
        return true;
    }

    public final boolean x(buk buk2) {
        assert (this.Initialized);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"addInventoryItem() Item is null.");
            return false;
        }
        if (this.kBf.fn(buk2.getGUID())) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addInventoryItem() Item " + buk2.getGUID() + " already exists."));
            return false;
        }
        return this.a(buk2, this.kBf.api(), false);
    }

    @Override
    public final boolean a(jyq jyq2, aji aji2) {
        assert (!this.Initialized);
        if (jyq2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"addItemForVerification() ItemBase is null.");
            return false;
        }
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"addItemForVerification() ParentNode is null.");
            return false;
        }
        if (this.kBf.fn(jyq2.getGUID())) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addItemForVerification Item " + jyq2.getGUID() + " already exists."));
            return false;
        }
        if (jyq2 instanceof buk) {
            return this.a((buk)jyq2, aji2, true);
        }
        return super.a(jyq2, aji2);
    }

    public final buk e(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"getInventoryItem() ItemGUID is null.");
            return null;
        }
        jyq jyq2 = this.kBf.fo(sFGUID);
        if (jyq2 == null) {
            return null;
        }
        if (jyq2 instanceof buk) {
            return (buk)jyq2;
        }
        dkh.c((int)5, (String)"SFInventoryServer", (String)("getInventoryItem() Item " + sFGUID + " is not an inventoryitem: " + jyq2.getClass().getName()));
        return null;
    }

    public final boolean it(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"removeInventoryItem() ItemGUID is null.");
            return false;
        }
        buk buk2 = this.e(sFGUID);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"removeInventoryItem() Item is null");
            return false;
        }
        return this.y(buk2);
    }

    public final boolean y(buk buk2) {
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"removeInventoryItem() Item is null.");
            return false;
        }
        return this.b(buk2, true);
    }

    public final void a(iup iup2, int n) {
        assert (iup2 != null);
        assert ((float)n > 0.0f);
        assert ((float)iup2.eo() > 0.0f);
        assert (iup2.eo() > n);
        int n2 = n;
        gkw[] gkwArray = iup2.apb();
        int n3 = gkwArray.length;
        for (int i = 0; i < n3; ++i) {
            buk buk2 = this.e(gkwArray[i].GUID);
            assert (buk2.zu());
            if (n2 > gkwArray[i].jW) {
                this.c(buk2, gkwArray[i].jW);
                n2 -= gkwArray[i].jW;
            } else {
                this.c(buk2, n2);
                n2 -= n2;
            }
            if ((float)n2 != 0.0f) continue;
            return;
        }
        assert (n2 == 0);
    }

    public final void c(iup iup2) {
        assert (iup2 != null);
        int n = iup2.eo();
        gkw[] gkwArray = iup2.apb();
        int n2 = gkwArray.length;
        for (int i = 0; i < n2; ++i) {
            buk buk2 = this.e(gkwArray[i].GUID);
            if (buk2.zu()) {
                if (n > gkwArray[i].jW) {
                    this.c(buk2, gkwArray[i].jW);
                    n -= gkwArray[i].jW;
                    continue;
                }
                this.c(buk2, n);
                n -= n;
                continue;
            }
            boolean bl = this.b(buk2, true);
            if (!bl) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("removeQueryContent() Item " + buk2.getGUID() + " could not be removed."));
                assert (false);
            }
            if (n > gkwArray[i].jW) {
                n -= gkwArray[i].jW;
                continue;
            }
            n -= n;
        }
        assert (n == 0);
    }

    protected final boolean a(buk buk2, aji aji2, boolean bl) {
        fln fln2;
        boolean bl2;
        if (!DfPrismaticScarab.fits(buk2, 0)) {
            return false;
        }
        assert (this.Initialized != bl);
        assert (buk2 != null);
        assert (aji2 != null);
        assert (buk2.br() > 0) : buk2.getGUID();
        assert (buk2.zr() != null);
        if (!bl) {
            this.z(buk2);
        }
        if (!(bl2 = this.b((jyq)buk2, aji2))) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addInventoryItem() Item " + buk2.getGUID() + " could not be added to containeritem " + aji2.xA().getGUID()));
            return false;
        }
        if (bl) {
            return true;
        }
        assert (this.Initialized);
        if (gsr.xp(this.rY())) {
            fln2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            fln2.aGI = 1;
            fln2.Mb = buk2.getGUID();
            fln2.ResourceType = buk2.br();
            fln2.ka = buk2.WQ();
            fln2.jW = buk2.eo();
            fln2.oN = buk2.getWeight();
            fln2.Mc = aji2.xA().getGUID();
            this.MessageDelegator.d((SFMessageBase)fln2);
        }
        if ((fln2 = gsr.xr(buk2.br())) != null && fln2.ggT.length > 0) {
            buk2.dL(this.MessageDelegator.DT());
            this.a(buk2.getGUID(), buk2.WT(), fln2.ggT, fln2.fXI, fln2.fXJ);
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).a(buk2.WX());
        }
        return true;
    }

    protected final void z(buk buk2) {
        int n;
        if (this.hMN == 0) {
            this.hMN = this.blv();
        }
        if ((n = buk2.WQ() & Integer.MAX_VALUE) == 0) {
            n = this.hMN++;
        }
        if (this.hMQ.contains(n)) {
            n = this.hMN++;
            while (this.hMQ.contains(n)) {
                ++n;
            }
        }
        buk2.jo(Integer.MIN_VALUE | n);
        this.hMQ.add(n);
        if (n >= this.hMN) {
            this.hMN = n;
        }
    }

    private int blv() {
        int n = 0;
        for (aji aji2 : this.kBf.aoX().values()) {
            buk buk2;
            int n2;
            if (!(aji2.xA() instanceof buk) || (n2 = (buk2 = (buk)aji2.xA()).WQ()) <= n) continue;
            n = n2;
        }
        return n + 1;
    }

    private void a(acy acy2) {
        assert (this.Initialized);
        if (acy2.Mb == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleRemoveItemMessage() ItemGUID is null.");
            return;
        }
        if (acy2.ahZ == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleRemoveItemMessage() ItemLockID is null.");
            return;
        }
        boolean bl = true;
        SFGUID sFGUID = acy2.Mb;
        jyq jyq2 = this.fo(sFGUID);
        if (jyq2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleRemoveItemMessage() Item " + sFGUID + " was not found."));
            bl = false;
        } else if (!(jyq2 instanceof buk)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleRemoveItemMessage() Item " + sFGUID + " is not an inventoryitem but: " + jyq2.getClass().getName()));
            bl = false;
        } else if (!this.kBg.b(sFGUID, acy2.ahZ)) {
            dkh.c((int)5, (String)"SFInventoryVendor", (String)("handleRemoveItemMessage() ItemLock for item " + sFGUID + " is invalid."));
            bl = false;
        }
        if (!bl) {
            this.b(acy2.cC(), 2, false, acy2.ac());
            return;
        }
        boolean bl2 = false;
        if (jyq2 instanceof buk) {
            buk buk2 = (buk)jyq2;
            if (acy2.aib) {
                this.C(buk2);
            }
            this.hMP = acy2.aid && gsr.xn(this.rY());
            bl2 = acy2.aic ? this.a(buk2, acy2.aia, true, acy2.cC(), acy2.ac()) : this.a(buk2, acy2.aia, true);
            if (acy2.aib && !bl2) {
                this.iv(buk2.getGUID());
            }
            this.hMP = false;
        } else {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleRemoveItemMessage() Item has unknown type: " + jyq2.getClass().getName()));
            bl2 = false;
        }
        this.b(acy2.cC(), 2, bl2, acy2.ac());
    }

    private void a(kja kja2) {
        assert (this.Initialized);
        if (kja2.ResourceType <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleResourceRemoveRequestMessage() ResourceType is invalid.");
            return;
        }
        if (kja2.jW <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleResourceRemoveRequestMessage() Quantity is invalid.");
            return;
        }
        boolean bl = true;
        iup iup2 = this.kBh.a(kja2.ResourceType, kja2.jW, SFInventoryConstants.ItemStateTypes.ITEM_DETACHED, false);
        if (iup2 == null) {
            bl = false;
        } else {
            assert (iup2.eo() > 0);
            assert (iup2.apb() != null);
            int n = iup2.eo();
            gkw[] gkwArray = iup2.apb();
            int n2 = gkwArray.length;
            for (int i = 0; i < n2; ++i) {
                buk buk2 = this.e(gkwArray[i].GUID);
                if (n > gkwArray[i].jW) {
                    this.c(buk2, gkwArray[i].jW);
                    n -= gkwArray[i].jW;
                    continue;
                }
                this.c(buk2, n);
                n -= n;
            }
            assert (n == 0);
        }
        dmz dmz2 = (dmz)this.MessageDelegator.a(7982, this.GUID, kja2.cC());
        this.MessageDelegator.a((SFMessageBase)kja2, (SFMessageBase)dmz2);
        dmz2.ewz = bl;
        dmz2.ResourceType = kja2.ResourceType;
        dmz2.jW = kja2.jW;
        this.MessageDelegator.w((SFMessageBase)dmz2);
    }

    protected final boolean b(buk buk2, boolean bl) {
        return this.a(buk2, bl, false, null, -1);
    }

    protected final boolean a(buk buk2, boolean bl, boolean bl2) {
        return this.a(buk2, bl, bl2, null, -1);
    }

    protected final boolean a(buk buk2, boolean bl, boolean bl2, SFGUID sFGUID, int n) {
        aji aji2;
        boolean bl3;
        assert (this.Initialized);
        assert (buk2 != null);
        if (buk2.Xa()) {
            bl3 = this.b(buk2, false, bl2);
            if (!bl3) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("removeInventoryItem() Failed to detach item " + buk2.getGUID() + " before removing it."));
                return false;
            }
        } else if (buk2.Xb() && !(bl3 = this.c(buk2, false, bl2))) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("removeInventoryItem() Failed to withdraw item " + buk2.getGUID() + " before removing it."));
            return false;
        }
        if ((aji2 = this.kBf.fp(buk2.getGUID())) == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("removeInventoryItem() ItemNode for item " + buk2.getGUID() + " was not found."));
            return false;
        }
        ng ng2 = this.d(buk2, bl);
        this.c(buk2, bl);
        if (sFGUID != null) {
            iyi iyi2 = (iyi)this.MessageDelegator.a(7941, this.GUID, sFGUID);
            iyi2.bu = n;
            iyi2.jlX = ng2;
            this.MessageDelegator.w((SFMessageBase)iyi2);
        }
        return true;
    }

    private void c(buk buk2, boolean bl) {
        boolean bl2 = this.kBf.fq(buk2.getGUID());
        if (!bl2) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("performItemRemoval() Item " + buk2.getGUID() + " could not be removed."));
            return;
        }
        buk2.Xf();
        if (gsr.xp(this.rY())) {
            this.iw(buk2.getGUID());
        }
        if (buk2.WT() != null) {
            this.X(buk2.getGUID(), buk2.WT());
            this.MessageDelegator.gA(buk2.WT());
            buk2.dL(null);
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).b(buk2.WX());
        }
        if (this.hMP) {
            ((beo)this.fGQ).Kw().H(buk2);
        } else if (bl) {
            this.dv(buk2.getGUID());
        }
    }

    protected final void b(buk buk2, aji aji2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.bVU() != null);
        assert (buk2.bVU().xy() != null);
        assert (this.lZ(buk2.getGUID()));
        assert (aji2 != null);
        assert (!aji2.equals((Object)buk2.bVU().xy()));
        aji aji3 = buk2.bVU().xy();
        aji3.e(buk2.bVU());
        aji2.b(buk2.bVU());
        if (aji3.xA().aJS()) {
            buk2.ez(aji3.xA().getGUID());
        }
        if (gsr.xp(this.rY())) {
            this.c(buk2.getGUID(), buk2.rL(), buk2.aek());
        }
    }

    protected final void A(buk buk2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (this.lZ(buk2.getGUID()));
        aji aji2 = buk2.bVU().xy();
        aji2.e(buk2.bVU());
        if (buk2.aek() != null) {
            aji aji3 = this.kBf.fp(buk2.aek());
            if (aji3 == null) {
                this.kBf.api().b(buk2.bVU());
            } else {
                assert (aji3.xA().aJS());
                aji3.b(buk2.bVU());
            }
            buk2.ez(null);
        } else {
            this.kBf.api().b(buk2.bVU());
        }
        if (gsr.xp(this.rY())) {
            this.c(buk2.getGUID(), buk2.rL(), aji2.xA().getGUID());
        }
    }

    protected final void B(buk buk2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.bVU() != null);
        assert (buk2.bVU().xy() != null);
        assert (this.lZ(buk2.getGUID()));
        aji aji2 = this.kBf.api();
        if (buk2.bVU().xy().equals((Object)aji2)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"moveItemToRootContainer() Item is already in the root container.");
            dkh.c((int)5, (String)"SFInventoryServer", (String)("moveItemToRootContainer() " + buk2));
            return;
        }
        aji aji3 = buk2.bVU().xy();
        aji3.e(buk2.bVU());
        aji2.b(buk2.bVU());
        buk2.ez(null);
        if (gsr.xp(this.rY())) {
            this.c(buk2.getGUID(), buk2.rL(), aji3.xA().getGUID());
        }
    }

    public final boolean a(ng ng2, SFGUID sFGUID, boolean bl) {
        if (ng2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"addItemTree() ItemWrapper is null.");
            return false;
        }
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"addItemTree() ContainerItemGUID is null.");
            return false;
        }
        aji aji2 = this.kBf.fp(sFGUID);
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addItemTree() ContainerItem " + sFGUID + " was not found."));
            return false;
        }
        return this.a(ng2, aji2, bl);
    }

    public final void b(ng[] ngArray) {
        assert (!this.Initialized);
        if (ngArray == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"addItemTreeForVerification() ItemWrappers array is null.");
            return;
        }
        aji aji2 = this.kBf.api();
        int n = ngArray.length;
        for (int i = 0; i < n; ++i) {
            boolean bl = this.a(ngArray[i], aji2);
            if (bl) continue;
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addItemTreeForVerification() ItemTree for item " + ngArray[i].GT.getGUID() + " could not be added."));
        }
    }

    public final ng[] kU(boolean bl) {
        Object object2;
        assert (this.Initialized);
        aji aji2 = this.kBf.api();
        if (!aji2.xB()) {
            return new ng[0];
        }
        ArrayList arrayList = kvs.cgy();
        for (Object object2 : aji2.xz()) {
            if (object2.xA() instanceof cip) continue;
            if (object2.xA() instanceof buk) {
                buk buk2 = (buk)object2.xA();
                if (this.kBg.q(buk2.getGUID(), false) || DfInventoryRules.keep(buk2.br(), bl)) continue;
                arrayList.add(buk2);
                continue;
            }
            dkh.c((int)5, (String)"SFInventoryServer", (String)("removeAllInventoryItems() Item " + object2.xA().getGUID() + " is not an inventoryitem: " + object2.xA()));
        }
        ng[] ngArray = new ng[arrayList.size()];
        object2 = null;
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            ng ng2;
            buk buk3 = (buk)arrayList.get(i);
            aji aji3 = buk3.bVU();
            if (buk3.zv() && aji3.xB()) {
                ng2 = new fbe();
                ng2.GT = buk3;
                ngArray[i] = ng2;
                if (object2 == null) {
                    object2 = kvs.cgy();
                } else {
                    object2.clear();
                }
                this.a(aji3, (List)object2, false);
                ng2.fUk = new ng[object2.size()];
                object2.toArray(ng2.fUk);
            } else {
                ng2 = new ng();
                ng2.GT = buk3;
                ngArray[i] = ng2;
            }
            this.b(buk3, bl);
        }
        return ngArray;
    }

    public final ng[] blw() {
        return this.kV(false);
    }

    public final ng[] kV(boolean bl) {
        aji aji2;
        int n;
        Object object2;
        assert (this.Initialized);
        aji aji3 = this.kBf.api();
        if (!aji3.xB()) {
            return new ng[0];
        }
        ArrayList arrayList = kvs.cgy();
        List list = aji3.xz();
        for (Object object2 : list) {
            Object object3;
            if (object2.xA() instanceof cip) {
                if (!(object2.xA() instanceof ewq) || !object2.xB()) continue;
                object3 = object2.xz();
                int n2 = object3.size();
                for (n = 0; n < n2; ++n) {
                    aji2 = (buk)((aji)object3.get(n)).xA();
                    if (this.kBg.q(aji2.getGUID(), false) || DfInventoryRules.keep(aji2.br(), bl)) continue;
                    arrayList.add(aji2);
                }
                continue;
            }
            if (object2.xA() instanceof buk) {
                object3 = (buk)object2.xA();
                if (this.kBg.q(object3.getGUID(), false) || DfInventoryRules.keep(object3.br(), bl)) continue;
                arrayList.add(object3);
                continue;
            }
            dkh.c((int)5, (String)"SFInventoryServer", (String)("removeAllInventoryItems() Item " + object2.xA().getGUID() + " is not an inventoryitem: " + object2.xA()));
        }
        ng[] ngArray = new ng[arrayList.size()];
        object2 = null;
        n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            ng ng2;
            buk buk2 = (buk)arrayList.get(i);
            aji2 = buk2.bVU();
            if (buk2.zv() && aji2.xB()) {
                ng2 = new fbe();
                ng2.GT = buk2;
                ngArray[i] = ng2;
                if (object2 == null) {
                    object2 = kvs.cgy();
                } else {
                    object2.clear();
                }
                this.a(aji2, (List)object2, false);
                ng2.fUk = new ng[object2.size()];
                object2.toArray(ng2.fUk);
            } else {
                ng2 = new ng();
                ng2.GT = buk2;
                ngArray[i] = ng2;
            }
            this.b(buk2, bl);
        }
        return ngArray;
    }

    private boolean a(ng ng2, aji aji2, boolean bl) {
        boolean bl2;
        assert (this.Initialized);
        assert (ng2 != null);
        assert (ng2.GT instanceof buk);
        assert (aji2 != null);
        buk buk2 = (buk)ng2.GT;
        if (buk2.zr() == null) {
            cex cex2 = (cex)ResourceTree.pi(buk2.br());
            buk2.a(cex2.zr());
        }
        if (bl) {
            buk2.jo(0);
        }
        if (!(bl2 = this.a(buk2, aji2, false))) {
            return false;
        }
        if (ng2 instanceof fbe) {
            ng[] ngArray = ((fbe)ng2).fUk;
            int n = ngArray.length;
            for (int i = 0; i < n; ++i) {
                boolean bl3 = this.a(ngArray[i], buk2.bVU(), bl);
                if (bl3) continue;
                return false;
            }
        }
        return true;
    }

    private final boolean a(ng ng2, aji aji2) {
        assert (!this.Initialized);
        assert (ng2 != null);
        assert (aji2 != null);
        buk buk2 = (buk)ng2.GT;
        boolean bl = this.a((jyq)buk2, aji2);
        if (!bl) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addItemTreeForVerification() Item " + buk2.getGUID() + " could not be added."));
            return false;
        }
        if (ng2 instanceof fbe) {
            ng[] ngArray = ((fbe)ng2).fUk;
            int n = ngArray.length;
            for (int i = 0; i < n; ++i) {
                boolean bl2 = this.a(ngArray[i], buk2.bVU());
                if (bl2) continue;
                dkh.c((int)5, (String)"SFInventoryServer", (String)("addItemTreeForVerification() ItemTree for childItem " + i + " could not be added."));
                return false;
            }
        }
        return true;
    }

    private final void a(ikh ikh2) {
        int n;
        assert (this.Initialized);
        boolean bl = true;
        ng[] ngArray = ikh2.gZk;
        if (ikh2.Mc == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemTreeTransferMessage() ContainerItemGUID is null.");
            bl = false;
        } else if (ikh2.gZk == null || ikh2.gZk.length == 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemTreeTransferMessage() ItemWrappers array is null or empty.");
            bl = false;
        } else if (!this.lZ(ikh2.Mc)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemTreeTransferMessage() ContainerItem " + ikh2.Mc + " was not found."));
            bl = false;
        } else {
            n = ngArray.length;
            for (int i = 0; i < n; ++i) {
                if (ngArray[i] == null) {
                    dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemTreeTransferMessage() ItemWrappers " + i + " is null."));
                    bl = false;
                    continue;
                }
                if (ngArray[i].validate()) continue;
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemTreeTransferMessage() ItemWrapper " + i + " is invalid."));
                bl = false;
            }
        }
        if (!bl) {
            this.b(ikh2.cC(), 1, false, ikh2.ac());
            return;
        }
        aji aji2 = this.kBf.fp(ikh2.Mc);
        assert (aji2 != null);
        n = aji2.xA() instanceof ewq;
        boolean bl2 = aji2.xA() instanceof lnh;
        int n2 = ngArray.length;
        for (int i = 0; i < n2; ++i) {
            boolean bl3;
            buk buk2 = (buk)ngArray[i].GT;
            boolean bl4 = this.a(ngArray[i], aji2, true);
            if (!bl4) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemTreeTransferMessage() Item " + buk2.getGUID() + " could not be added."));
                this.b(ikh2.cC(), 1, false, ikh2.ac());
                return;
            }
            if (n != 0) {
                bl3 = this.a(buk2, ngArray[i].GU, false, false);
                if (bl3) continue;
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemTreeTransferMessage() Item " + buk2.getGUID() + " could not be attached."));
                this.B(buk2);
                continue;
            }
            if (!bl2 || (bl3 = this.b(buk2, ngArray[i].GU, false, false))) continue;
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemTreeTransferMessage() Item " + buk2.getGUID() + " could not be deposited."));
            this.B(buk2);
        }
        this.b(ikh2.cC(), 1, true, ikh2.ac());
    }

    private final void a(aji aji2, List list, boolean bl) {
        assert (aji2 != null);
        assert (list != null);
        ArrayList arrayList = null;
        while (aji2.xB()) {
            fbe fbe2;
            aji aji3 = (aji)aji2.xz().get(0);
            if (!(aji3.xA() instanceof buk)) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("removeChildItems() Unhandled itembase found: " + aji3.xA()));
                assert (false);
                continue;
            }
            buk buk2 = (buk)aji3.xA();
            if (lft.Km(buk2.br())) {
                this.B(buk2);
                continue;
            }
            if (buk2.zv()) {
                fbe2 = new fbe();
                fbe2.GT = aji3.xA();
                if (arrayList == null) {
                    arrayList = kvs.cgy();
                } else {
                    arrayList.clear();
                }
                this.a(aji3, arrayList, bl);
                fbe2.fUk = new ng[arrayList.size()];
                arrayList.toArray(fbe2.fUk);
                list.add(fbe2);
            } else {
                fbe2 = new ng();
                fbe2.GT = aji3.xA();
                list.add(fbe2);
            }
            assert (!buk2.Xa());
            assert (!buk2.Xb());
            assert (!buk2.Xc());
            this.c(buk2, bl);
        }
    }

    private ng d(buk buk2, boolean bl) {
        assert (this.Initialized);
        assert (buk2 != null);
        if (buk2.zv() && buk2.bVU().xB()) {
            fbe fbe2 = new fbe();
            fbe2.GT = buk2;
            ArrayList arrayList = kvs.cgy();
            this.a(buk2.bVU(), arrayList, bl);
            fbe2.fUk = new ng[arrayList.size()];
            arrayList.toArray(fbe2.fUk);
            return fbe2;
        }
        ng ng2 = new ng();
        ng2.GT = buk2;
        return ng2;
    }

    public final SFGUID iu(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (sFGUID != null);
        return (SFGUID)this.hMO.get(sFGUID);
    }

    public final SFGUID iv(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (sFGUID != null);
        SFGUID sFGUID2 = (SFGUID)this.hMO.remove(sFGUID);
        if (sFGUID2 == null) {
            return null;
        }
        return sFGUID2;
    }

    protected final SFGUID C(buk buk2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.rL() != null);
        if (buk2.aek() != null) {
            return this.a(buk2, buk2.aek());
        }
        return this.a(buk2, buk2.rL());
    }

    protected final SFGUID a(buk buk2, SFGUID sFGUID) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (sFGUID != null);
        jyq jyq2 = this.kBf.fo(sFGUID);
        if (jyq2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addRemovedItemMapping() Could not find containeritem " + sFGUID));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addRemovedItemMapping() Item: " + buk2));
            sFGUID = this.kBf.api().xA().getGUID();
        } else if (!jyq2.aJS()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"addRemovedItemMapping() ContainerItem can't be a previous container.");
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addRemovedItemMapping() ContainerItem: " + jyq2));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addRemovedItemMapping() Item: " + buk2));
            sFGUID = this.kBf.api().xA().getGUID();
        }
        if (this.hMO.containsKey(buk2.getGUID())) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addRemovedItemMapping() Mapping between " + buk2.getGUID() + " and " + sFGUID + "already exists."));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addRemovedItemMapping() Existing ContainerItemGUID=" + this.hMO.get(buk2.getGUID())));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("addRemovedItemMapping() " + buk2));
            return null;
        }
        this.hMO.put(buk2.getGUID(), sFGUID);
        return sFGUID;
    }

    protected boolean a(buk buk2, int n, boolean bl, boolean bl2) {
        dkh.c((int)5, (String)"SFInventoryServer", (String)"attachInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    protected boolean b(buk buk2, boolean bl, boolean bl2) {
        dkh.c((int)5, (String)"SFInventoryServer", (String)"detachInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    protected boolean b(buk buk2, int n, boolean bl, boolean bl2) {
        dkh.c((int)5, (String)"SFInventoryServer", (String)"depositInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    protected boolean c(buk buk2, boolean bl, boolean bl2) {
        dkh.c((int)5, (String)"SFInventoryServer", (String)"withdrawInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    private void a(ers ers2) {
        assert (this.Initialized);
        if (ers2.fzc == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleMergeItemMessage() MergingItemGUID is null.");
            return;
        }
        if (ers2.fzd == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleMergeItemMessage() MergingItemLockID is null.");
            return;
        }
        if (ers2.Mb == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleMergeItemMessage() ItemGUID is null.");
            return;
        }
        if (ers2.ahZ == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleMergeItemMessage() ItemLockID is null.");
            return;
        }
        buk buk2 = this.e(ers2.fzc);
        buk buk3 = this.e(ers2.Mb);
        boolean bl = true;
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() MergingItem " + ers2.fzc + " was not found."));
            bl = false;
        } else if (!buk2.zu()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() MergingItem " + buk3.getGUID() + " is not stackable."));
            bl = false;
        } else if (buk3 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() Item " + ers2.Mb + " was not found."));
            bl = false;
        } else if (!buk3.zu()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() Item " + buk3.getGUID() + " is not stackable."));
            bl = false;
        } else if (buk2.br() != buk3.br()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() MergingItem.ResourceType='" + buk2.getResourceName() + "' InvItem.ResourceType='" + buk3.getResourceName() + "'"));
            bl = false;
        } else if (buk2.eo() <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleMergeItemInternallyMessage() MergingItem has invalid quantity.");
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemInternallyMessage() " + buk2));
            bl = false;
        } else if (!this.kBg.b(ers2.Mb, ers2.ahZ)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() ItemLock " + ers2.ahZ + " is invalid for item " + ers2.Mb));
            bl = false;
        } else if (!this.kBg.b(ers2.fzc, ers2.fzd)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() MergingItemLock " + ers2.fzd + " is invalid for item " + ers2.fzc));
            bl = false;
        }
        if (!bl) {
            this.b(ers2.cC(), 9, false, ers2.ac());
            return;
        }
        boolean bl2 = this.a(buk2, buk3, true);
        this.b(ers2.cC(), 9, bl2, ers2.ac());
    }

    private void a(gnb gnb2) {
        assert (this.Initialized);
        if (gnb2.huo == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleMergeItemMessage() MergingItem is null.");
            return;
        }
        if (gnb2.Mb == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleMergeItemMessage() ItemGUID is null.");
            return;
        }
        if (gnb2.ahZ == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleMergeItemMessage() ItemLockID is null.");
            return;
        }
        buk buk2 = gnb2.huo;
        buk buk3 = this.e(gnb2.Mb);
        boolean bl = true;
        if (buk3 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() Item " + gnb2.Mb + " was not found."));
            bl = false;
        } else if (!buk2.zu()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() MergingItem " + buk3.getGUID() + " is not stackable."));
            bl = false;
        } else if (!buk3.zu()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() Item " + buk3.getGUID() + " is not stackable."));
            bl = false;
        } else if (buk2.br() != buk3.br()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() MergingItem.ResourceType='" + buk2.getResourceName() + "' InvItem.ResourceType='" + buk3.getResourceName() + "'"));
            bl = false;
        } else if (buk2.eo() <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleMergeItemMessage() MergingItem has invalid quantity.");
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() " + buk2));
            bl = false;
        } else if (!this.kBg.b(gnb2.Mb, gnb2.ahZ)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleMergeItemMessage() ItemLock " + gnb2.ahZ + " is invalid for item " + gnb2.Mb));
            bl = false;
        }
        if (!bl) {
            this.b(gnb2.cC(), 9, false, gnb2.ac());
            return;
        }
        boolean bl2 = this.a(buk2, buk3, false);
        this.b(gnb2.cC(), 9, bl2, gnb2.ac());
    }

    private void a(gnn gnn2) {
        assert (this.Initialized);
        if (gnn2.hvf == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitAndMergeItemInternallyMessage() ItemToSplitGUID is null.");
            return;
        }
        if (gnn2.hvg == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitAndMergeItemInternallyMessage() ItemToSplitLockID is null.");
            return;
        }
        if (gnn2.eKO <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitAndMergeItemInternallyMessage() SplitQuantity is invalid.");
            return;
        }
        if (gnn2.Mb == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitAndMergeItemInternallyMessage() ItemGUID is null.");
            return;
        }
        if (gnn2.ahZ == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitAndMergeItemInternallyMessage() ItemLockID is null.");
            return;
        }
        buk buk2 = this.e(gnn2.hvf);
        buk buk3 = this.e(gnn2.Mb);
        boolean bl = true;
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitAndMergeItemInternallyMessage() Item " + gnn2.hvf + " was not found."));
            bl = false;
        } else if (!buk2.zu()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitAndMergeItemInternallyMessage() Item " + buk2.getGUID() + " is not stackable."));
            bl = false;
        } else if (buk3 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitAndMergeItemInternallyMessage() Item " + gnn2.Mb + " was not found."));
            bl = false;
        } else if (!buk3.zu()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitAndMergeItemInternallyMessage() Item " + buk3.getGUID() + " is not stackable."));
            bl = false;
        } else if (buk2.eo() <= gnn2.eKO) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitAndMergeItemInternallyMessage() Item " + buk2.getGUID() + " does not have enough quantity."));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitAndMergeItemInternallyMessage() Item.Quantity=" + buk2.eo() + " SplitQuantity=" + gnn2.eKO));
            bl = false;
        } else if (!this.kBg.b(buk2.getGUID(), gnn2.hvg)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitAndMergeItemInternallyMessage() ItemLock " + gnn2.hvg + " is invalid for item " + buk2.getGUID()));
            bl = false;
        } else if (!this.kBg.b(buk3.getGUID(), gnn2.ahZ)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitAndMergeItemInternallyMessage() ItemLock " + gnn2.ahZ + " is invalid for item " + buk3.getGUID()));
            bl = false;
        }
        if (!bl) {
            this.b(gnn2.cC(), 11, false, gnn2.ac());
            return;
        }
        boolean bl2 = this.a(buk2, buk3, gnn2.eKO);
        this.b(gnn2.cC(), 11, bl2, gnn2.ac());
    }

    private void a(fah fah2) {
        boolean bl;
        if (!DfGridInventory.split(this, fah2)) {
            return;
        }
        assert (this.Initialized);
        if (fah2.Mb == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitItemInternallyMessage() ItemGUID is null.");
            return;
        }
        if (fah2.ahZ == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitItemInternallyMessage() ItemLockID is null.");
            return;
        }
        if (fah2.Mc == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitItemInternallyMessage() ContainerItemGUID is null.");
            return;
        }
        if (fah2.fTy == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitItemInternallyMessage() SplitGUID is null.");
            return;
        }
        if (fah2.eKO <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitItemInternallyMessage() SplitQuantity is invalid.");
            return;
        }
        buk buk2 = this.e(fah2.Mb);
        aji aji2 = this.kBf.fp(fah2.Mc);
        boolean bl2 = true;
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemInternallyMessage() Item " + fah2.Mb + " was not found."));
            bl2 = false;
        } else if (!buk2.zu()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemInternallyMessage() Item " + buk2.getGUID() + " is not stackable."));
            bl2 = false;
        } else if (buk2.eo() <= fah2.eKO) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemInternallyMessage() Item " + buk2.getGUID() + " does not have enough quantity."));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemInternallyMessage() Item.Quantity=" + buk2.eo() + " SplitQuantity=" + fah2.eKO));
            bl2 = false;
        } else if (aji2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemInternallyMessage() Container " + fah2.Mc + " was not found."));
            bl2 = false;
        } else if (!this.kBg.b(buk2.getGUID(), fah2.ahZ)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemInternallyMessage() ItemLock " + fah2.ahZ + " is invalid for item " + fah2.Mb));
            bl2 = false;
        }
        if (!bl2) {
            this.b(fah2.cC(), 10, false, fah2.ac());
            return;
        }
        boolean bl3 = aji2.xA() instanceof ewq;
        boolean bl4 = aji2.xA() instanceof lnh;
        this.a(buk2, aji2, fah2.fTy, fah2.eKO);
        buk buk3 = this.e(fah2.fTy);
        if (bl3) {
            boolean bl5 = this.a(buk3, fah2.fTz, false, false);
            if (!bl5) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemInternallyMessage() Item " + buk3.getGUID() + " could not be attached."));
                this.B(buk3);
            }
        } else if (bl4 && !(bl = this.b(buk3, fah2.fTz, false, false))) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemInternallyMessage() Item " + buk3.getGUID() + " could not be deposited."));
            this.B(buk3);
        }
        this.b(fah2.cC(), 10, true, fah2.ac());
    }

    private void a(ggo ggo2) {
        gkw gkw2;
        assert (this.Initialized);
        if (ggo2.Mb == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitItemMessage() ItemGUID is null.");
            return;
        }
        if (ggo2.ahZ == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitItemMessage() ItemLockID is null.");
            return;
        }
        if (ggo2.eKO <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleSplitItemMessage() SplitQuantity is invalid.");
            return;
        }
        buk buk2 = this.e(ggo2.Mb);
        boolean bl = true;
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemMessage() Item " + ggo2.Mb + " was not found."));
            bl = false;
        } else if (!buk2.zu()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemMessage() Item " + buk2.getGUID() + " is not stackable."));
            bl = false;
        } else if (buk2.eo() <= ggo2.eKO) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemMessage() Item " + buk2.getGUID() + " does not have enough quantity."));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemMessage() Item.Quantity=" + buk2.eo() + " SplitQuantity=" + ggo2.eKO));
            bl = false;
        } else if (!this.kBg.b(buk2.getGUID(), ggo2.ahZ)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleSplitItemMessage() ItemLock " + ggo2.ahZ + " is invalid for item " + ggo2.Mb));
            bl = false;
        }
        if (!bl) {
            this.b(ggo2.cC(), 10, false, ggo2.ac());
            return;
        }
        buk buk3 = this.b(buk2, ggo2.eKO);
        if (ggo2.hkp && gsr.xn(this.rY())) {
            gkw2 = buk3.WX();
            ((beo)this.fGQ).Kw().e(gkw2);
        }
        if (ggo2.hko) {
            gkw2 = (iyd)this.MessageDelegator.a(7968, this.GUID, ggo2.cC());
            this.MessageDelegator.a((SFMessageBase)ggo2, (SFMessageBase)gkw2);
            gkw2.hun = buk3;
            this.MessageDelegator.w((SFMessageBase)gkw2);
        }
        this.b(ggo2.cC(), 10, true, ggo2.ac());
    }

    protected final boolean a(buk buk2, buk buk3, boolean bl) {
        if (!DfPrismaticScarab.fits(buk3, buk2.eo())) {
            return false;
        }
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.zu());
        assert (buk2.eo() > 0);
        assert (buk3 != null);
        assert (buk3.zu());
        assert (buk3.eo() > 0);
        assert (buk2.br() == buk3.br());
        assert (this.lZ(buk3.getGUID()));
        if (bl) assert (this.lZ(buk2.getGUID()));
        int n = buk3.eo() + buk2.eo();
        if (n < 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"mergeItems() Quantity overflow!");
            dkh.c((int)5, (String)"SFInventoryServer", (String)("mergeItems() MergingItem: " + buk2));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("mergeItems() InvItem: " + buk3));
            return false;
        }
        buk3.aa(n);
        float f = this.yb(buk3.br());
        float f2 = f * (float)buk3.eo();
        this.a(buk3.getGUID(), buk3.eo(), f2);
        if (bl) {
            this.a(buk2, true, true);
        }
        if (gsr.xp(this.rY())) {
            this.B(buk3.getGUID(), buk3.eo());
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).b(buk3.WX(), buk2.eo());
        }
        return true;
    }

    private boolean a(buk buk2, buk buk3, int n) {
        if (!DfPrismaticScarab.fits(buk3, n)) {
            return false;
        }
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.eo() > 0);
        assert (buk2.eo() > n);
        assert (buk3 != null);
        assert (buk3.eo() > 0);
        assert (n > 0);
        assert (this.lZ(buk2.getGUID()));
        assert (this.lZ(buk3.getGUID()));
        buk2.aa(buk2.eo() - n);
        float f = this.yb(buk2.br());
        float f2 = f * (float)buk2.eo();
        this.a(buk2.getGUID(), buk2.eo(), f2);
        int n2 = buk3.eo() + n;
        if (n2 < 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"splitAndMergeItemInternally() Quantity overflow!");
            dkh.c((int)5, (String)"SFInventoryServer", (String)("mergeItems() SplitQuantity: " + n));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("mergeItems() InvItem: " + buk3));
            return false;
        }
        buk3.aa(n2);
        f = this.yb(buk3.br());
        f2 = f * (float)buk3.eo();
        this.a(buk3.getGUID(), buk3.eo(), f2);
        if (gsr.xp(this.rY())) {
            this.B(buk2.getGUID(), buk2.eo());
            this.B(buk3.getGUID(), buk3.eo());
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).a(buk2.WX(), n);
            ((gog)this.fGQ).b(buk3.WX(), n);
        }
        return true;
    }

    private buk b(buk buk2, int n) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.eo() > 0);
        assert (n > 0);
        assert (buk2.eo() > n);
        assert (this.lZ(buk2.getGUID()));
        buk2.aa(buk2.eo() - n);
        buk buk3 = (buk)buk2.vz();
        buk3.setGUID(null);
        buk3.Xf();
        buk3.aa(n);
        float f = this.yb(buk2.br());
        float f2 = f * (float)buk2.eo();
        this.a(buk2.getGUID(), buk2.eo(), f2);
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL(f * (float)n);
        buk3.c((dsy)efr2);
        if (gsr.xp(this.rY())) {
            this.B(buk2.getGUID(), buk2.eo());
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).a(buk2.WX(), n);
        }
        return buk3;
    }

    private void a(buk buk2, aji aji2, SFGUID sFGUID, int n) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.eo() > 0);
        assert (aji2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (buk2.eo() > n);
        assert (this.lZ(buk2.getGUID()));
        buk2.aa(buk2.eo() - n);
        float f = this.yb(buk2.br());
        float f2 = f * (float)buk2.eo();
        this.a(buk2.getGUID(), buk2.eo(), f2);
        buk buk3 = (buk)buk2.vz();
        buk3.setGUID(sFGUID);
        buk3.Xf();
        buk3.aa(n);
        buk3.jo(0);
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL(f * (float)n);
        buk3.c((dsy)efr2);
        boolean bl = this.a(buk3, aji2, false);
        assert (bl);
        if (gsr.xp(this.rY())) {
            this.B(buk2.getGUID(), buk2.eo());
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).a(buk2.WX(), n);
        }
    }

    public final void e(SFGUID sFGUID, float f) {
        apf apf2 = (apf)this.MessageDelegator.a(12037, this.GUID, bvd.cVY);
        apf2.aGI = 4;
        apf2.Mb = sFGUID;
        apf2.oN = f;
        this.MessageDelegator.d((SFMessageBase)apf2);
    }

    public final void f(SFGUID sFGUID, float f) {
        czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
        czm2.aGI = 34;
        czm2.Mb = sFGUID;
        czm2.oN = f;
        this.MessageDelegator.d((SFMessageBase)czm2);
    }

    @Override
    protected final void a(SFGUID sFGUID, int n, dsy dsy2) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (dsy2 != null);
        buk buk2 = this.mb(sFGUID);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemAttribute() No item with WiretapGUID=" + sFGUID + " was found."));
            return;
        }
        block0 : switch (n) {
            case 1: 
            case 2: {
                switch (dsy2.getDataType()) {
                    case 1: {
                        this.a(buk2, sFGUID, n, (bee)dsy2);
                        break block0;
                    }
                    case 2: {
                        this.a(buk2, sFGUID, n, (efr)dsy2);
                        break block0;
                    }
                    case 3: {
                        this.a(buk2, sFGUID, n, (biu)dsy2);
                        break block0;
                    }
                    case 6: {
                        this.a(buk2, sFGUID, n, (avv)dsy2);
                        break block0;
                    }
                    case 7: {
                        this.a(buk2, sFGUID, n, (eme)dsy2);
                        break block0;
                    }
                }
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemAttribute() Unhandled datatype provided: '" + dsy2.auq() + "'"));
                return;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemAttribute() Invalid EventType provided: " + n));
                return;
            }
        }
    }

    protected void a(buk buk2, SFGUID sFGUID, int n, bee bee2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (bee2 != null);
        buk2.c((dsy)bee2);
    }

    private void a(buk buk2, SFGUID sFGUID, int n, efr efr2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (efr2 != null);
        efr efr3 = buk2.jt(efr2.getType());
        if (efr3 != null && efr3.OX() == efr2.OX()) {
            return;
        }
        buk2.c((dsy)efr2);
        int n2 = efr2.getType();
        if (n2 == 1104 && !buk2.zv()) {
            this.f(buk2.getGUID(), buk2.getWeight());
        }
        if (nc.bq(n2)) {
            if (buk2.Xa()) {
                this.kBf.apk();
            }
        } else if (nc.bs(n2)) {
            boolean bl = false;
            if (buk2.WU()) {
                bl = false;
            } else if (ResourceTree.isDescendant(buk2.br(), lft.kZw)) {
                bl = true;
            }
            if (bl) {
                drx drx2 = (drx)this.fGQ;
                drx2.l(buk2);
            }
        } else if ((n2 == 1232 || n2 == 1234) && buk2.WV()) {
            ((jua)this).bUG().n(buk2);
        }
    }

    private void a(buk buk2, SFGUID sFGUID, int n, biu biu2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (biu2 != null);
        biu biu3 = buk2.ju(biu2.getType());
        if (biu3 != null && biu3.NS() == biu2.NS()) {
            return;
        }
        buk2.c((dsy)biu2);
    }

    private void a(buk buk2, SFGUID sFGUID, int n, eme eme2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (eme2 != null);
        buk2.c((dsy)eme2);
    }

    private void a(buk buk2, SFGUID sFGUID, int n, avv avv2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (avv2 != null);
        buk2.c((dsy)avv2);
    }

    public final boolean A(SFGUID sFGUID, int n) {
        assert (this.Initialized);
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"decreaseItemQuantity() ItemGUID is null.");
            return false;
        }
        if (n <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"decreaseItemQuantity() QuantityDecrease <= 0.");
            return false;
        }
        boolean bl = true;
        buk buk2 = this.e(sFGUID);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("decreaseItemQuantity() Item " + sFGUID + " was not found."));
            bl = false;
        } else if (!buk2.zu()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("decreaseItemQuantity() Item " + sFGUID + " is not stackable."));
            bl = false;
        } else if (buk2.eo() < n) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("decreaseItemQuantity() Item " + sFGUID + " does not have enough quantity."));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("decreaseItemQuantity() Item.Quantity=" + buk2.eo() + " QuantityDecrease=" + n));
            bl = false;
        } else if (!this.kBg.ix(sFGUID)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("decreaseItemQuantity() Item " + sFGUID + " can't be locked."));
            bl = false;
        }
        if (!bl) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"decreaseItemQuantity() Can't decrease item quantity.");
            return false;
        }
        boolean bl2 = this.c(buk2, n);
        return bl2;
    }

    public final boolean a(SFGUID sFGUID, ajo ajo2, int n) {
        assert (this.Initialized);
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"decreaseLockedItemQuantity() ItemGUID is null.");
            return false;
        }
        if (ajo2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"decreaseLockedItemQuantity() ItemLockID is null.");
            return false;
        }
        if (n <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"decreaseLockedItemQuantity() QuantityDecrease <= 0.");
            return false;
        }
        boolean bl = true;
        buk buk2 = this.e(sFGUID);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("decreaseLockedItemQuantity() Item " + sFGUID + " was not found."));
            bl = false;
        } else if (!buk2.zu()) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("decreaseLockedItemQuantity() Item " + sFGUID + " is not stackable."));
            bl = false;
        } else if (buk2.eo() < n) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("decreaseLockedItemQuantity() Item " + sFGUID + " does not have enough quantity."));
            dkh.c((int)5, (String)"SFInventoryServer", (String)("decreaseLockedItemQuantity() Item.Quantity=" + buk2.eo() + " QuantityDecrease=" + n));
            bl = false;
        } else if (!this.kBg.b(sFGUID, ajo2)) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)("decreaseLockedItemQuantity() ItemLock " + ajo2 + " is invalid for item " + sFGUID));
            bl = false;
        }
        if (!bl) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"decreaseLockedItemQuantity() Can't decrease item quantity.");
            return false;
        }
        boolean bl2 = this.c(buk2, n);
        return bl2;
    }

    private void a(gyo gyo2) {
        assert (this.Initialized);
        boolean bl = true;
        buk buk2 = null;
        if (gyo2.Mb == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemQuantityDecreaseRequest() ItemGUID is null.");
            bl = false;
        } else if (gyo2.ahZ == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemQuantityDecreaseRequest() ItemLockID is null.");
            bl = false;
        } else if (gyo2.hNM <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemQuantityDecreaseRequest() QuantityDecrease is invalid.");
            bl = false;
        } else {
            buk2 = this.e(gyo2.Mb);
            if (buk2 == null) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemQuantityDecreaseRequest() Item " + gyo2.Mb + " was not found."));
                bl = false;
            } else if (!buk2.zu()) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemQuantityDecreaseRequest() Item " + buk2.getGUID() + " is not stackable."));
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemQuantityDecreaseRequest() " + buk2));
                bl = false;
            } else if (!this.kBg.b(buk2.getGUID(), gyo2.ahZ)) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemQuantityDecreaseRequest() ItemLock " + gyo2.ahZ + " is invalid for item " + buk2.getGUID()));
                bl = false;
            }
        }
        if (!bl) {
            this.b(gyo2.cC(), 7, false, gyo2.bu);
            return;
        }
        assert (buk2 != null);
        boolean bl2 = this.a(gyo2.Mb, gyo2.ahZ, gyo2.hNM);
        this.b(gyo2.cC(), 7, bl2, gyo2.bu);
        if (gyo2.hNN) {
            buk buk3 = (buk)buk2.vz();
            buk3.setGUID(null);
            buk3.Xf();
            buk3.aa(gyo2.hNM);
            fad fad2 = (fad)this.MessageDelegator.a(7954, this.GUID, gyo2.cC());
            this.MessageDelegator.a((SFMessageBase)gyo2, (SFMessageBase)fad2);
            fad2.GT = buk3;
            this.MessageDelegator.w((SFMessageBase)fad2);
        }
    }

    private void a(cks cks2) {
        assert (this.Initialized);
        boolean bl = true;
        buk buk2 = null;
        if (cks2.Mb == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemQuantityIncreaseMessage() ItemGUID is null.");
            bl = false;
        } else if (cks2.ahZ == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemQuantityIncreaseMessage() ItemLockID is null.");
            bl = false;
        } else if (cks2.dHQ <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleItemQuantityIncreaseMessage() QuantityIncrease is invalid.");
            bl = false;
        } else {
            buk2 = this.e(cks2.Mb);
            if (buk2 == null) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemQuantityIncreaseMessage() Item " + cks2.Mb + " was not found."));
                bl = false;
            } else if (!buk2.zu()) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemQuantityIncreaseMessage() Item " + buk2.getGUID() + " is not stackable."));
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemQuantityIncreaseMessage() " + buk2));
                bl = false;
            } else if (!this.kBg.b(buk2.getGUID(), cks2.ahZ)) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleItemQuantityIncreaseMessage() ItemLock " + cks2.ahZ + " is invalid for item " + buk2.getGUID()));
                bl = false;
            }
        }
        if (!bl) {
            this.b(cks2.cC(), 8, false, cks2.bu);
            return;
        }
        boolean bl2 = this.dfTryIncreaseScarabStack(buk2, cks2.dHQ);
        this.b(cks2.cC(), 8, bl2, cks2.bu);
    }

    private void a(knv knv2) {
        assert (this.Initialized);
        boolean bl = true;
        buk buk2 = null;
        if (knv2.ResourceType <= 0) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleResourceAddRequest() ResourceType is invalid.");
            bl = false;
        } else if ((float)knv2.jW <= 0.0f) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"handleResourceAddRequest() Quantity is invalid.");
            bl = false;
        } else {
            buk2 = knv2.Mc == null ? this.kBh.sL(knv2.ResourceType) : this.kBh.v(knv2.Mc, knv2.ResourceType);
            if (buk2 == null) {
                bl = false;
            } else if (!buk2.zu()) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleResourceAddRequest() Item " + buk2.getGUID() + " is not stackable."));
                dkh.c((int)5, (String)"SFInventoryServer", (String)("handleResourceAddRequest() " + buk2));
                bl = false;
            }
        }
        if (bl) {
            bl = this.dfTryIncreaseScarabStack(buk2, knv2.jW);
        }
        bpj bpj2 = (bpj)this.MessageDelegator.a(7994, this.GUID, knv2.cC());
        this.MessageDelegator.a((SFMessageBase)knv2, (SFMessageBase)bpj2);
        bpj2.cKw = bl;
        bpj2.ResourceType = knv2.ResourceType;
        bpj2.jW = knv2.jW;
        bpj2.Mc = knv2.Mc;
        if (bl && buk2 != null) {
            bpj2.Mb = buk2.getGUID();
        }
        this.MessageDelegator.w((SFMessageBase)bpj2);
    }

    protected final boolean c(buk buk2, int n) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.eo() > 0);
        assert (buk2.zu());
        assert (n > 0);
        assert (buk2.eo() >= n);
        buk2.aa(buk2.eo() - n);
        assert (buk2.eo() >= 0);
        if (buk2.eo() == 0) {
            boolean bl = this.a(buk2, true, true);
            if (!bl) {
                dkh.c((int)5, (String)"SFInventoryServer", (String)("decreaseItemQuantity() Item " + buk2.getGUID() + " could not be removed."));
                assert (false);
                return false;
            }
        } else {
            float f = this.yb(buk2.br());
            float f2 = f * (float)buk2.eo();
            this.a(buk2.getGUID(), buk2.eo(), f2);
            if (gsr.xp(this.rY())) {
                this.B(buk2.getGUID(), buk2.eo());
            }
            if (gsr.xk(this.rY())) {
                ((gog)this.fGQ).a(buk2.WX(), n);
            }
        }
        return true;
    }

    private void d(buk buk2, int n) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.eo() > 0);
        assert (buk2.zu());
        assert (n > 0);
        buk2.aa(buk2.eo() + n);
        float f = this.yb(buk2.br());
        float f2 = f * (float)buk2.eo();
        this.a(buk2.getGUID(), buk2.eo(), f2);
        if (gsr.xp(this.rY())) {
            this.B(buk2.getGUID(), buk2.eo());
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).b(buk2.WX(), n);
        }
    }

    public final void blx() {
        lnh lnh2 = this.kBf.ape();
        if (lnh2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"clearEnchantmentContainer() EnchantmentContainer is null.");
            return;
        }
        this.a((cip)lnh2, false);
    }

    public final void asV() {
        ewq ewq2 = this.kBf.apg();
        if (ewq2 == null) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"clearPaperdollContainer() PaperdollContainer is null.");
            return;
        }
        this.a((cip)ewq2, false);
    }

    protected final float yb(int n) {
        float f = lft.yb(n);
        if (f < 0.0f) {
            dkh.c((int)5, (String)"SFInventoryServer", (String)"getUnitWeight() Unitweight is invalid so we use the default one.");
            f = 1.0f;
        }
        return f;
    }

    private void a(cip cip2, boolean bl) {
        assert (cip2 != null);
        assert (cip2 instanceof lnh || cip2 instanceof ewq);
        boolean bl2 = cip2 instanceof lnh;
        int n = SFEnchantmentConstants.EnchantmentSlotTypes.ITEM.ordinal();
        if (cip2.jVU.xB()) {
            int n2 = 0;
            List list = cip2.bVU().xz();
            while (n2 != list.size()) {
                boolean bl3;
                buk buk2 = (buk)((aji)list.get(n2)).xA();
                if (this.kBg.iz(buk2.getGUID())) {
                    ++n2;
                    continue;
                }
                if (bl2) {
                    if (bl && buk2.WR() == n) {
                        ++n2;
                        continue;
                    }
                    bl3 = this.c(buk2, true, false);
                    if (bl3) continue;
                    dkh.c((int)5, (String)"SFInventoryServer", (String)("clearContainer() Could not withdraw item when clearing the container in inventory " + this.GUID));
                    dkh.c((int)5, (String)"SFInventoryServer", (String)("clearContainer() ChildNodes.Size=" + list.size() + " LockedItemCounter=" + n2));
                    dkh.c((int)5, (String)"SFInventoryServer", (String)("clearContainer() ContainerItem=" + cip2));
                    dkh.c((int)5, (String)"SFInventoryServer", (String)("clearContainer() ChildItem: " + buk2));
                    ++n2;
                    continue;
                }
                bl3 = this.b(buk2, true, false);
                if (bl3) continue;
                dkh.c((int)5, (String)"SFInventoryServer", (String)("clearContainer() Could not detach item when clearing the container in inventory " + this.GUID));
                dkh.c((int)5, (String)"SFInventoryServer", (String)("clearContainer() ChildNodes.Size=" + list.size() + " LockedItemCounter=" + n2));
                dkh.c((int)5, (String)"SFInventoryServer", (String)("clearContainer() ContainerItem=" + cip2));
                dkh.c((int)5, (String)"SFInventoryServer", (String)("clearContainer() ChildItem: " + buk2));
                ++n2;
            }
        }
    }

    private void D(buk buk2) {
        assert (buk2 != null);
        assert (buk2.zv());
        if (buk2.jVU.xB()) {
            int n = 0;
            List list = buk2.bVU().xz();
            while (n != list.size()) {
                buk buk3 = (buk)((aji)list.get(n)).xA();
                if (this.kBg.iz(buk3.getGUID())) {
                    ++n;
                    continue;
                }
                this.A(buk3);
            }
        }
    }

    protected final void c(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        assert (this.Initialized);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
        czm2.aGI = 10;
        czm2.Mb = sFGUID;
        czm2.Mc = sFGUID2;
        czm2.dFL = sFGUID3;
        this.MessageDelegator.d((SFMessageBase)czm2);
    }

    protected final void B(SFGUID sFGUID, int n) {
        assert (this.Initialized);
        czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
        czm2.aGI = 18;
        czm2.Mb = sFGUID;
        czm2.jW = n;
        this.MessageDelegator.d((SFMessageBase)czm2);
    }

    protected void iw(SFGUID sFGUID) {
        assert (this.Initialized);
        czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
        czm2.aGI = 4;
        czm2.Mb = sFGUID;
        this.MessageDelegator.d((SFMessageBase)czm2);
    }

    protected final void a(SFGUID sFGUID, int n, float f) {
        assert (this.ServerObject);
        assert (sFGUID != null);
        assert (n > 0);
        assert (f >= 0.0f);
        buh buh2 = (buh)this.MessageDelegator.a(6154, this.GUID, sFGUID);
        buh2.jW = n;
        buh2.oN = f;
        this.MessageDelegator.w((SFMessageBase)buh2);
    }

    private boolean dfTryIncreaseScarabStack(buk buk2, int n) {
        if (!DfPrismaticScarab.fits(buk2, n)) {
            return false;
        }
        this.d(buk2, n);
        return true;
    }
}


// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class gxu
extends kna {
    private int hMN = 0;
    private final Map hMO = kvs.cgz();
    private boolean hMP = false;
    private final HashSet hMQ = new HashSet();

    public gxu(int n2) {
        super(n2);
    }

    public final int blu() {
        return this.hMN;
    }

    public final void ya(int n2) {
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
                    dkh.c(5, "SFInventoryServer", "handleClearContainerMessage() EnchantmentContainer is null.");
                    return;
                }
                this.a(lnh2, true);
                break;
            }
            case 3: {
                this.asV();
                break;
            }
            case 4: {
                if (ejt2.Mc == null) {
                    dkh.c(5, "SFInventoryServer", "handleClearContainerMessage() ContainerItemGUID is null.");
                    return;
                }
                buk buk2 = this.e(ejt2.Mc);
                if (buk2 == null) {
                    dkh.c(5, "SFInventoryServer", "handleClearContainerMessage() Could not find item " + ejt2.Mc);
                    return;
                }
                if (!buk2.zv()) {
                    dkh.c(5, "SFInventoryServer", "handleClearContainerMessage() Item " + buk2.getGUID() + " is not a container.");
                    dkh.c(5, "SFInventoryServer", "handleClearContainerMessage() " + buk2);
                    return;
                }
                this.D(buk2);
                break;
            }
            default: {
                dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() Invalid containertype provided: " + ejt2.dzG);
                return;
            }
        }
    }

    private void a(acu acu2) {
        boolean bl2 = true;
        if (acu2.Mc == null) {
            dkh.c(5, "SFInventoryServer", "handleItemTransferCheckRequest() ContainerItemGUID is null.");
            bl2 = false;
        } else if (acu2.ahH <= 0) {
            dkh.c(5, "SFInventoryServer", "handleItemTransferCheckRequest() DepthOfSubTree is invalid.");
            bl2 = false;
        } else if (acu2.ahI <= 0) {
            dkh.c(5, "SFInventoryServer", "handleItemTransferCheckRequest() ItemCountInSubTree is invalid.");
            bl2 = false;
        } else if (acu2.ahJ <= 0) {
            dkh.c(5, "SFInventoryServer", "handleItemTransferCheckRequest() ItemResourceType is invalid.");
            bl2 = false;
        } else {
            bl2 = this.a(acu2.Mc, acu2.ahH, acu2.ahI, acu2.ahJ);
        }
        ktk ktk2 = (ktk)this.MessageDelegator.a(7989, this.GUID, acu2.cC());
        ktk2.kKo = bl2;
        this.MessageDelegator.w(ktk2);
    }

    private void a(dqo dqo2) {
        if (dqo2.cDe == null) {
            dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ResourceQueryInfo is null.");
            return;
        }
        iup iup2 = dqo2.cDe;
        if (iup2.brV() == null) {
            dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() InventoryGUID is null.");
            return;
        }
        if (!iup2.brV().equals(this.GUID)) {
            dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() QueryInfo.InventoryGUID=" + iup2.brV());
            dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() Inventory.GUID=" + this.GUID);
            return;
        }
        if (iup2.br() <= 0) {
            dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ResourceType is invalid.");
            return;
        }
        if (iup2.eo() <= 0) {
            dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() Quantity is invalid.");
            return;
        }
        gkw[] gkwArray = iup2.apb();
        ajo[] ajoArray = iup2.bKv();
        if (gkwArray == null) {
            dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ItemInfos array is null.");
            return;
        }
        if (ajoArray == null) {
            dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ItemLockIDs array is null.");
            return;
        }
        if (gkwArray.length != ajoArray.length) {
            dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ItemInfos.length=" + gkwArray.length);
            dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ItemLockIDs.length=" + ajoArray.length);
            return;
        }
        int n2 = gkwArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (gkwArray[i2].GUID == null) {
                dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() GUID is null for iteminfo " + i2);
                return;
            }
            if (gkwArray[i2].ResourceType <= 0) {
                dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ResourceType is invalid for iteminfo " + i2);
                return;
            }
            if (gkwArray[i2].jW <= 0) {
                dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() Quantity is invalid for iteminfo " + i2);
                return;
            }
            if (!this.kBf.fn(gkwArray[i2].GUID)) {
                dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() Could not find item " + gkwArray[i2]);
                return;
            }
            if (this.kBg.b(gkwArray[i2].GUID, ajoArray[i2])) continue;
            dkh.c(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ItemLock " + i2 + " is not valid for iteminfo " + gkwArray[i2]);
            return;
        }
        this.c(iup2);
    }

    private void a(fuk fuk2) {
        if (fuk2.ResourceTypes == null) {
            dkh.c(5, "SFInventoryServer", "handleQueryInfoRequest() ResourceTypes array is null.");
            return;
        }
        if (fuk2.aMt == null) {
            dkh.c(5, "SFInventoryServer", "handleQueryInfoRequest() Quantities array is null.");
            return;
        }
        if (fuk2.ResourceTypes.length != fuk2.aMt.length) {
            dkh.c(5, "SFInventoryServer", "handleQueryInfoRequest() ResourceTypes array and Quantities array have different length.");
            return;
        }
        SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes = SFInventoryConstants$ItemStateTypes.getItemStateType(fuk2.gUu);
        if (sFInventoryConstants$ItemStateTypes == null) {
            dkh.c(5, "SFInventoryServer", "handleQueryInfoRequest() ItemStateType is invalid.");
            return;
        }
        iup[] iupArray = this.kBh.a(fuk2.ResourceTypes, fuk2.aMt, sFInventoryConstants$ItemStateTypes, fuk2.gUv);
        boolean bl2 = false;
        if (iupArray == null) {
            dkh.c(5, "SFInventoryServer", "handleQueryInfoRequest() Could not perform any query.");
            bl2 = true;
        } else {
            int n2 = iupArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (iupArray[i2] != null) continue;
                bl2 = true;
                break;
            }
        }
        csc csc2 = (csc)this.MessageDelegator.a(7965, this.GUID, fuk2.cC());
        this.MessageDelegator.a(fuk2, csc2);
        csc2.ResourceTypes = fuk2.ResourceTypes;
        csc2.aMt = fuk2.aMt;
        csc2.dYw = bl2;
        if (!bl2) {
            csc2.dYx = iupArray;
        }
        this.MessageDelegator.w(csc2);
    }

    private void a(bvp bvp2) {
        if (bvp2.cy) {
            boolean bl2 = this.kBg.bns();
            if (!bl2) {
                dkh.c(5, "SFInventoryServer", "handleSystemLockRequestMessage() SystemLock could not be set on inventory " + this.GUID);
                return;
            }
        } else {
            boolean bl3 = this.kBg.bnr();
            if (!bl3) {
                dkh.c(5, "SFInventoryServer", "handleSystemLockRequestMessage() SystemLock could not be released from inventory " + this.GUID);
                return;
            }
        }
    }

    private boolean a(SFGUID sFGUID, int n2, int n3, int n4) {
        buk buk2;
        assert (this.Initialized);
        aji aji2 = this.kBf.fp(sFGUID);
        if (aji2 == null) {
            dkh.c(5, "SFInventoryServer", "performTransferCheck() Could not find item " + sFGUID);
            return false;
        }
        if (aji2.xA() instanceof buk && !(buk2 = (buk)aji2.xA()).zv()) {
            dkh.c(5, "SFInventoryServer", "performTransferCheck() Item " + buk2.getGUID() + " is not a container.");
            return false;
        }
        int n5 = aji2.getDepth();
        if (n5 + n2 > 5) {
            dkh.c(5, "SFInventoryServer", "performTransferCheck() Max depth of subtree is exceeded.");
            dkh.c(5, "SFInventoryServer", "performTransferCheck() TargetContainerDepth=" + n5 + " DepthOfSubTree=" + n2);
            return false;
        }
        int n6 = this.kBf.aoX().size();
        if (n6 + n3 > 2000) {
            dkh.c(5, "SFInventoryServer", "performTransferCheck() Max number of items in inventory is reached.");
            return false;
        }
        int n7 = this.kBh.sM(n4);
        if (n7 >= 999) {
            dkh.c(5, "SFInventoryServer", "performTransferCheck() Max number of equal items in inventory is reached.");
            return false;
        }
        return true;
    }

    public final boolean x(buk buk2) {
        assert (this.Initialized);
        if (buk2 == null) {
            dkh.c(5, "SFInventoryServer", "addInventoryItem() Item is null.");
            return false;
        }
        if (this.kBf.fn(buk2.getGUID())) {
            dkh.c(5, "SFInventoryServer", "addInventoryItem() Item " + buk2.getGUID() + " already exists.");
            return false;
        }
        return this.a(buk2, this.kBf.api(), false);
    }

    @Override
    public final boolean a(jyq jyq2, aji aji2) {
        assert (!this.Initialized);
        if (jyq2 == null) {
            dkh.c(5, "SFInventoryServer", "addItemForVerification() ItemBase is null.");
            return false;
        }
        if (aji2 == null) {
            dkh.c(5, "SFInventoryServer", "addItemForVerification() ParentNode is null.");
            return false;
        }
        if (this.kBf.fn(jyq2.getGUID())) {
            dkh.c(5, "SFInventoryServer", "addItemForVerification Item " + jyq2.getGUID() + " already exists.");
            return false;
        }
        if (jyq2 instanceof buk) {
            return this.a((buk)jyq2, aji2, true);
        }
        return super.a(jyq2, aji2);
    }

    public final buk e(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryServer", "getInventoryItem() ItemGUID is null.");
            return null;
        }
        jyq jyq2 = this.kBf.fo(sFGUID);
        if (jyq2 == null) {
            return null;
        }
        if (jyq2 instanceof buk) {
            return (buk)jyq2;
        }
        dkh.c(5, "SFInventoryServer", "getInventoryItem() Item " + sFGUID + " is not an inventoryitem: " + jyq2.getClass().getName());
        return null;
    }

    public final boolean it(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryServer", "removeInventoryItem() ItemGUID is null.");
            return false;
        }
        buk buk2 = this.e(sFGUID);
        if (buk2 == null) {
            dkh.c(5, "SFInventoryServer", "removeInventoryItem() Item is null");
            return false;
        }
        return this.y(buk2);
    }

    public final boolean y(buk buk2) {
        if (buk2 == null) {
            dkh.c(5, "SFInventoryServer", "removeInventoryItem() Item is null.");
            return false;
        }
        return this.b(buk2, true);
    }

    public final void a(iup iup2, int n2) {
        assert (iup2 != null);
        assert ((float)n2 > 0.0f);
        assert ((float)iup2.eo() > 0.0f);
        assert (iup2.eo() > n2);
        int n3 = n2;
        gkw[] gkwArray = iup2.apb();
        int n4 = gkwArray.length;
        for (int i2 = 0; i2 < n4; ++i2) {
            buk buk2 = this.e(gkwArray[i2].GUID);
            assert (buk2.zu());
            if (n3 > gkwArray[i2].jW) {
                this.c(buk2, gkwArray[i2].jW);
                n3 -= gkwArray[i2].jW;
            } else {
                this.c(buk2, n3);
                n3 -= n3;
            }
            if ((float)n3 != 0.0f) continue;
            return;
        }
        assert (n3 == 0);
    }

    public final void c(iup iup2) {
        assert (iup2 != null);
        int n2 = iup2.eo();
        gkw[] gkwArray = iup2.apb();
        int n3 = gkwArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            buk buk2 = this.e(gkwArray[i2].GUID);
            if (buk2.zu()) {
                if (n2 > gkwArray[i2].jW) {
                    this.c(buk2, gkwArray[i2].jW);
                    n2 -= gkwArray[i2].jW;
                    continue;
                }
                this.c(buk2, n2);
                n2 -= n2;
                continue;
            }
            boolean bl2 = this.b(buk2, true);
            if (!bl2) {
                dkh.c(5, "SFInventoryServer", "removeQueryContent() Item " + buk2.getGUID() + " could not be removed.");
                assert (false);
            }
            if (n2 > gkwArray[i2].jW) {
                n2 -= gkwArray[i2].jW;
                continue;
            }
            n2 -= n2;
        }
        assert (n2 == 0);
    }

    protected final boolean a(buk buk2, aji aji2, boolean bl2) {
        Object object;
        boolean bl3;
        assert (this.Initialized != bl2);
        assert (buk2 != null);
        assert (aji2 != null);
        assert (buk2.br() > 0) : buk2.getGUID();
        assert (buk2.zr() != null);
        if (!bl2) {
            this.z(buk2);
        }
        if (!(bl3 = this.b((jyq)buk2, aji2))) {
            dkh.c(5, "SFInventoryServer", "addInventoryItem() Item " + buk2.getGUID() + " could not be added to containeritem " + aji2.xA().getGUID());
            return false;
        }
        if (bl2) {
            return true;
        }
        assert (this.Initialized);
        if (gsr.xp(this.rY())) {
            object = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
            ((czm)object).aGI = 1;
            ((czm)object).Mb = buk2.getGUID();
            ((czm)object).ResourceType = buk2.br();
            ((czm)object).ka = buk2.WQ();
            ((czm)object).jW = buk2.eo();
            ((czm)object).oN = buk2.getWeight();
            ((czm)object).Mc = aji2.xA().getGUID();
            this.MessageDelegator.d((SFMessageBase)object);
        }
        if ((object = gsr.xr(buk2.br())) != null && ((fln)object).ggT.length > 0) {
            buk2.dL(this.MessageDelegator.DT());
            this.a(buk2.getGUID(), buk2.WT(), ((fln)object).ggT, ((fln)object).fXI, ((fln)object).fXJ);
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).a(buk2.WX());
        }
        return true;
    }

    protected final void z(buk buk2) {
        int n2;
        if (this.hMN == 0) {
            this.hMN = this.blv();
        }
        if ((n2 = buk2.WQ() & Integer.MAX_VALUE) == 0) {
            n2 = this.hMN++;
        }
        if (this.hMQ.contains(n2)) {
            n2 = this.hMN++;
            while (this.hMQ.contains(n2)) {
                ++n2;
            }
        }
        buk2.jo(Integer.MIN_VALUE | n2);
        this.hMQ.add(n2);
        if (n2 >= this.hMN) {
            this.hMN = n2;
        }
    }

    private int blv() {
        int n2 = 0;
        for (aji aji2 : this.kBf.aoX().values()) {
            buk buk2;
            int n3;
            if (!(aji2.xA() instanceof buk) || (n3 = (buk2 = (buk)aji2.xA()).WQ()) <= n2) continue;
            n2 = n3;
        }
        return n2 + 1;
    }

    private void a(acy acy2) {
        assert (this.Initialized);
        if (acy2.Mb == null) {
            dkh.c(5, "SFInventoryServer", "handleRemoveItemMessage() ItemGUID is null.");
            return;
        }
        if (acy2.ahZ == null) {
            dkh.c(5, "SFInventoryServer", "handleRemoveItemMessage() ItemLockID is null.");
            return;
        }
        boolean bl2 = true;
        SFGUID sFGUID = acy2.Mb;
        jyq jyq2 = this.fo(sFGUID);
        if (jyq2 == null) {
            dkh.c(5, "SFInventoryServer", "handleRemoveItemMessage() Item " + sFGUID + " was not found.");
            bl2 = false;
        } else if (!(jyq2 instanceof buk)) {
            dkh.c(5, "SFInventoryServer", "handleRemoveItemMessage() Item " + sFGUID + " is not an inventoryitem but: " + jyq2.getClass().getName());
            bl2 = false;
        } else if (!this.kBg.b(sFGUID, acy2.ahZ)) {
            dkh.c(5, "SFInventoryVendor", "handleRemoveItemMessage() ItemLock for item " + sFGUID + " is invalid.");
            bl2 = false;
        }
        if (!bl2) {
            this.b(acy2.cC(), 2, false, acy2.ac());
            return;
        }
        boolean bl3 = false;
        if (jyq2 instanceof buk) {
            buk buk2 = (buk)jyq2;
            if (acy2.aib) {
                this.C(buk2);
            }
            this.hMP = acy2.aid && gsr.xn(this.rY());
            bl3 = acy2.aic ? this.a(buk2, acy2.aia, true, acy2.cC(), acy2.ac()) : this.a(buk2, acy2.aia, true);
            if (acy2.aib && !bl3) {
                this.iv(buk2.getGUID());
            }
            this.hMP = false;
        } else {
            dkh.c(5, "SFInventoryServer", "handleRemoveItemMessage() Item has unknown type: " + jyq2.getClass().getName());
            bl3 = false;
        }
        this.b(acy2.cC(), 2, bl3, acy2.ac());
    }

    private void a(kja kja2) {
        assert (this.Initialized);
        if (kja2.ResourceType <= 0) {
            dkh.c(5, "SFInventoryServer", "handleResourceRemoveRequestMessage() ResourceType is invalid.");
            return;
        }
        if (kja2.jW <= 0) {
            dkh.c(5, "SFInventoryServer", "handleResourceRemoveRequestMessage() Quantity is invalid.");
            return;
        }
        boolean bl2 = true;
        iup iup2 = this.kBh.a(kja2.ResourceType, kja2.jW, SFInventoryConstants$ItemStateTypes.ITEM_DETACHED, false);
        if (iup2 == null) {
            bl2 = false;
        } else {
            assert (iup2.eo() > 0);
            assert (iup2.apb() != null);
            int n2 = iup2.eo();
            gkw[] gkwArray = iup2.apb();
            int n3 = gkwArray.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                buk buk2 = this.e(gkwArray[i2].GUID);
                if (n2 > gkwArray[i2].jW) {
                    this.c(buk2, gkwArray[i2].jW);
                    n2 -= gkwArray[i2].jW;
                    continue;
                }
                this.c(buk2, n2);
                n2 -= n2;
            }
            assert (n2 == 0);
        }
        dmz dmz2 = (dmz)this.MessageDelegator.a(7982, this.GUID, kja2.cC());
        this.MessageDelegator.a(kja2, dmz2);
        dmz2.ewz = bl2;
        dmz2.ResourceType = kja2.ResourceType;
        dmz2.jW = kja2.jW;
        this.MessageDelegator.w(dmz2);
    }

    protected final boolean b(buk buk2, boolean bl2) {
        return this.a(buk2, bl2, false, null, -1);
    }

    protected final boolean a(buk buk2, boolean bl2, boolean bl3) {
        return this.a(buk2, bl2, bl3, null, -1);
    }

    protected final boolean a(buk buk2, boolean bl2, boolean bl3, SFGUID sFGUID, int n2) {
        aji aji2;
        boolean bl4;
        assert (this.Initialized);
        assert (buk2 != null);
        if (buk2.Xa()) {
            bl4 = this.b(buk2, false, bl3);
            if (!bl4) {
                dkh.c(5, "SFInventoryServer", "removeInventoryItem() Failed to detach item " + buk2.getGUID() + " before removing it.");
                return false;
            }
        } else if (buk2.Xb() && !(bl4 = this.c(buk2, false, bl3))) {
            dkh.c(5, "SFInventoryServer", "removeInventoryItem() Failed to withdraw item " + buk2.getGUID() + " before removing it.");
            return false;
        }
        if ((aji2 = this.kBf.fp(buk2.getGUID())) == null) {
            dkh.c(5, "SFInventoryServer", "removeInventoryItem() ItemNode for item " + buk2.getGUID() + " was not found.");
            return false;
        }
        ng ng2 = this.d(buk2, bl2);
        this.c(buk2, bl2);
        if (sFGUID != null) {
            iyi iyi2 = (iyi)this.MessageDelegator.a(7941, this.GUID, sFGUID);
            iyi2.bu = n2;
            iyi2.jlX = ng2;
            this.MessageDelegator.w(iyi2);
        }
        return true;
    }

    private void c(buk buk2, boolean bl2) {
        boolean bl3 = this.kBf.fq(buk2.getGUID());
        if (!bl3) {
            dkh.c(5, "SFInventoryServer", "performItemRemoval() Item " + buk2.getGUID() + " could not be removed.");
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
        } else if (bl2) {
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
        assert (!aji2.equals(buk2.bVU().xy()));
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
        if (buk2.bVU().xy().equals(aji2)) {
            dkh.c(5, "SFInventoryServer", "moveItemToRootContainer() Item is already in the root container.");
            dkh.c(5, "SFInventoryServer", "moveItemToRootContainer() " + buk2);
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

    public final boolean a(ng ng2, SFGUID sFGUID, boolean bl2) {
        if (ng2 == null) {
            dkh.c(5, "SFInventoryServer", "addItemTree() ItemWrapper is null.");
            return false;
        }
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryServer", "addItemTree() ContainerItemGUID is null.");
            return false;
        }
        aji aji2 = this.kBf.fp(sFGUID);
        if (aji2 == null) {
            dkh.c(5, "SFInventoryServer", "addItemTree() ContainerItem " + sFGUID + " was not found.");
            return false;
        }
        return this.a(ng2, aji2, bl2);
    }

    public final void b(ng[] ngArray) {
        assert (!this.Initialized);
        if (ngArray == null) {
            dkh.c(5, "SFInventoryServer", "addItemTreeForVerification() ItemWrappers array is null.");
            return;
        }
        aji aji2 = this.kBf.api();
        int n2 = ngArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            boolean bl2 = this.a(ngArray[i2], aji2);
            if (bl2) continue;
            dkh.c(5, "SFInventoryServer", "addItemTreeForVerification() ItemTree for item " + ngArray[i2].GT.getGUID() + " could not be added.");
        }
    }

    public final ng[] kU(boolean bl2) {
        Object object2;
        assert (this.Initialized);
        aji aji2 = this.kBf.api();
        if (!aji2.xB()) {
            return new ng[0];
        }
        ArrayList arrayList = kvs.cgy();
        for (Object object2 : aji2.xz()) {
            if (((aji)object2).xA() instanceof cip) continue;
            if (((aji)object2).xA() instanceof buk) {
                buk buk2 = (buk)((aji)object2).xA();
                if (this.kBg.q(buk2.getGUID(), false) || lft.Km(buk2.br())) continue;
                arrayList.add(buk2);
                continue;
            }
            dkh.c(5, "SFInventoryServer", "removeAllInventoryItems() Item " + ((aji)object2).xA().getGUID() + " is not an inventoryitem: " + ((aji)object2).xA());
        }
        ng[] ngArray = new ng[arrayList.size()];
        object2 = null;
        int n2 = arrayList.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ng ng2;
            buk buk3 = (buk)arrayList.get(i2);
            aji aji3 = buk3.bVU();
            if (buk3.zv() && aji3.xB()) {
                ng2 = new fbe();
                ((fbe)ng2).GT = buk3;
                ngArray[i2] = ng2;
                if (object2 == null) {
                    object2 = kvs.cgy();
                } else {
                    object2.clear();
                }
                this.a(aji3, (List)object2, false);
                ((fbe)ng2).fUk = new ng[object2.size()];
                object2.toArray(((fbe)ng2).fUk);
            } else {
                ng2 = new ng();
                ng2.GT = buk3;
                ngArray[i2] = ng2;
            }
            this.b(buk3, bl2);
        }
        return ngArray;
    }

    public final ng[] blw() {
        return this.kV(false);
    }

    public final ng[] kV(boolean bl2) {
        Object object;
        int n2;
        Object object22;
        assert (this.Initialized);
        aji aji2 = this.kBf.api();
        if (!aji2.xB()) {
            return new ng[0];
        }
        ArrayList arrayList = kvs.cgy();
        List list = aji2.xz();
        for (Object object22 : list) {
            Object object3;
            if (((aji)object22).xA() instanceof cip) {
                if (!(((aji)object22).xA() instanceof ewq) || !((aji)object22).xB()) continue;
                object3 = ((aji)object22).xz();
                int n3 = object3.size();
                for (n2 = 0; n2 < n3; ++n2) {
                    object = (buk)((aji)object3.get(n2)).xA();
                    if (this.kBg.q(((jyq)object).getGUID(), false) || lft.Km(((buk)object).br())) continue;
                    arrayList.add(object);
                }
                continue;
            }
            if (((aji)object22).xA() instanceof buk) {
                object3 = (buk)((aji)object22).xA();
                if (this.kBg.q(((jyq)object3).getGUID(), false) || lft.Km(((buk)object3).br())) continue;
                arrayList.add(object3);
                continue;
            }
            dkh.c(5, "SFInventoryServer", "removeAllInventoryItems() Item " + ((aji)object22).xA().getGUID() + " is not an inventoryitem: " + ((aji)object22).xA());
        }
        ng[] ngArray = new ng[arrayList.size()];
        object22 = null;
        n2 = arrayList.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ng ng2;
            buk buk2 = (buk)arrayList.get(i2);
            object = buk2.bVU();
            if (buk2.zv() && ((aji)object).xB()) {
                ng2 = new fbe();
                ((fbe)ng2).GT = buk2;
                ngArray[i2] = ng2;
                if (object22 == null) {
                    object22 = kvs.cgy();
                } else {
                    object22.clear();
                }
                this.a((aji)object, (List)object22, false);
                ((fbe)ng2).fUk = new ng[object22.size()];
                object22.toArray(((fbe)ng2).fUk);
            } else {
                ng2 = new ng();
                ng2.GT = buk2;
                ngArray[i2] = ng2;
            }
            this.b(buk2, bl2);
        }
        return ngArray;
    }

    private boolean a(ng ng2, aji aji2, boolean bl2) {
        boolean bl3;
        assert (this.Initialized);
        assert (ng2 != null);
        assert (ng2.GT instanceof buk);
        assert (aji2 != null);
        buk buk2 = (buk)ng2.GT;
        if (buk2.zr() == null) {
            cex cex2 = (cex)ResourceTree.pi(buk2.br());
            buk2.a(cex2.zr());
        }
        if (bl2) {
            buk2.jo(0);
        }
        if (!(bl3 = this.a(buk2, aji2, false))) {
            return false;
        }
        if (ng2 instanceof fbe) {
            ng[] ngArray = ((fbe)ng2).fUk;
            int n2 = ngArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                boolean bl4 = this.a(ngArray[i2], buk2.bVU(), bl2);
                if (bl4) continue;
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
        boolean bl2 = this.a((jyq)buk2, aji2);
        if (!bl2) {
            dkh.c(5, "SFInventoryServer", "addItemTreeForVerification() Item " + buk2.getGUID() + " could not be added.");
            return false;
        }
        if (ng2 instanceof fbe) {
            ng[] ngArray = ((fbe)ng2).fUk;
            int n2 = ngArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                boolean bl3 = this.a(ngArray[i2], buk2.bVU());
                if (bl3) continue;
                dkh.c(5, "SFInventoryServer", "addItemTreeForVerification() ItemTree for childItem " + i2 + " could not be added.");
                return false;
            }
        }
        return true;
    }

    private final void a(ikh ikh2) {
        int n2;
        assert (this.Initialized);
        boolean bl2 = true;
        ng[] ngArray = ikh2.gZk;
        if (ikh2.Mc == null) {
            dkh.c(5, "SFInventoryServer", "handleItemTreeTransferMessage() ContainerItemGUID is null.");
            bl2 = false;
        } else if (ikh2.gZk == null || ikh2.gZk.length == 0) {
            dkh.c(5, "SFInventoryServer", "handleItemTreeTransferMessage() ItemWrappers array is null or empty.");
            bl2 = false;
        } else if (!this.lZ(ikh2.Mc)) {
            dkh.c(5, "SFInventoryServer", "handleItemTreeTransferMessage() ContainerItem " + ikh2.Mc + " was not found.");
            bl2 = false;
        } else {
            n2 = ngArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (ngArray[i2] == null) {
                    dkh.c(5, "SFInventoryServer", "handleItemTreeTransferMessage() ItemWrappers " + i2 + " is null.");
                    bl2 = false;
                    continue;
                }
                if (ngArray[i2].validate()) continue;
                dkh.c(5, "SFInventoryServer", "handleItemTreeTransferMessage() ItemWrapper " + i2 + " is invalid.");
                bl2 = false;
            }
        }
        if (!bl2) {
            this.b(ikh2.cC(), 1, false, ikh2.ac());
            return;
        }
        aji aji2 = this.kBf.fp(ikh2.Mc);
        assert (aji2 != null);
        n2 = aji2.xA() instanceof ewq;
        boolean bl3 = aji2.xA() instanceof lnh;
        int n3 = ngArray.length;
        for (int i3 = 0; i3 < n3; ++i3) {
            boolean bl4;
            buk buk2 = (buk)ngArray[i3].GT;
            boolean bl5 = this.a(ngArray[i3], aji2, true);
            if (!bl5) {
                dkh.c(5, "SFInventoryServer", "handleItemTreeTransferMessage() Item " + buk2.getGUID() + " could not be added.");
                this.b(ikh2.cC(), 1, false, ikh2.ac());
                return;
            }
            if (n2 != 0) {
                bl4 = this.a(buk2, ngArray[i3].GU, false, false);
                if (bl4) continue;
                dkh.c(5, "SFInventoryServer", "handleItemTreeTransferMessage() Item " + buk2.getGUID() + " could not be attached.");
                this.B(buk2);
                continue;
            }
            if (!bl3 || (bl4 = this.b(buk2, ngArray[i3].GU, false, false))) continue;
            dkh.c(5, "SFInventoryServer", "handleItemTreeTransferMessage() Item " + buk2.getGUID() + " could not be deposited.");
            this.B(buk2);
        }
        this.b(ikh2.cC(), 1, true, ikh2.ac());
    }

    private final void a(aji aji2, List list, boolean bl2) {
        assert (aji2 != null);
        assert (list != null);
        ArrayList arrayList = null;
        while (aji2.xB()) {
            ng ng2;
            aji aji3 = (aji)aji2.xz().get(0);
            if (!(aji3.xA() instanceof buk)) {
                dkh.c(5, "SFInventoryServer", "removeChildItems() Unhandled itembase found: " + aji3.xA());
                assert (false);
                continue;
            }
            buk buk2 = (buk)aji3.xA();
            if (lft.Km(buk2.br())) {
                this.B(buk2);
                continue;
            }
            if (buk2.zv()) {
                ng2 = new fbe();
                ng2.GT = aji3.xA();
                if (arrayList == null) {
                    arrayList = kvs.cgy();
                } else {
                    arrayList.clear();
                }
                this.a(aji3, arrayList, bl2);
                ng2.fUk = new ng[arrayList.size()];
                arrayList.toArray(ng2.fUk);
                list.add(ng2);
            } else {
                ng2 = new ng();
                ng2.GT = aji3.xA();
                list.add(ng2);
            }
            assert (!buk2.Xa());
            assert (!buk2.Xb());
            assert (!buk2.Xc());
            this.c(buk2, bl2);
        }
    }

    private ng d(buk buk2, boolean bl2) {
        assert (this.Initialized);
        assert (buk2 != null);
        if (buk2.zv() && buk2.bVU().xB()) {
            fbe fbe2 = new fbe();
            fbe2.GT = buk2;
            ArrayList arrayList = kvs.cgy();
            this.a(buk2.bVU(), arrayList, bl2);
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
            dkh.c(5, "SFInventoryServer", "addRemovedItemMapping() Could not find containeritem " + sFGUID);
            dkh.c(5, "SFInventoryServer", "addRemovedItemMapping() Item: " + buk2);
            sFGUID = this.kBf.api().xA().getGUID();
        } else if (!jyq2.aJS()) {
            dkh.c(5, "SFInventoryServer", "addRemovedItemMapping() ContainerItem can't be a previous container.");
            dkh.c(5, "SFInventoryServer", "addRemovedItemMapping() ContainerItem: " + jyq2);
            dkh.c(5, "SFInventoryServer", "addRemovedItemMapping() Item: " + buk2);
            sFGUID = this.kBf.api().xA().getGUID();
        }
        if (this.hMO.containsKey(buk2.getGUID())) {
            dkh.c(5, "SFInventoryServer", "addRemovedItemMapping() Mapping between " + buk2.getGUID() + " and " + sFGUID + "already exists.");
            dkh.c(5, "SFInventoryServer", "addRemovedItemMapping() Existing ContainerItemGUID=" + this.hMO.get(buk2.getGUID()));
            dkh.c(5, "SFInventoryServer", "addRemovedItemMapping() " + buk2);
            return null;
        }
        this.hMO.put(buk2.getGUID(), sFGUID);
        return sFGUID;
    }

    protected boolean a(buk buk2, int n2, boolean bl2, boolean bl3) {
        dkh.c(5, "SFInventoryServer", "attachInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    protected boolean b(buk buk2, boolean bl2, boolean bl3) {
        dkh.c(5, "SFInventoryServer", "detachInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    protected boolean b(buk buk2, int n2, boolean bl2, boolean bl3) {
        dkh.c(5, "SFInventoryServer", "depositInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    protected boolean c(buk buk2, boolean bl2, boolean bl3) {
        dkh.c(5, "SFInventoryServer", "withdrawInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    private void a(ers ers2) {
        assert (this.Initialized);
        if (ers2.fzc == null) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() MergingItemGUID is null.");
            return;
        }
        if (ers2.fzd == null) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() MergingItemLockID is null.");
            return;
        }
        if (ers2.Mb == null) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() ItemGUID is null.");
            return;
        }
        if (ers2.ahZ == null) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() ItemLockID is null.");
            return;
        }
        buk buk2 = this.e(ers2.fzc);
        buk buk3 = this.e(ers2.Mb);
        boolean bl2 = true;
        if (buk2 == null) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem " + ers2.fzc + " was not found.");
            bl2 = false;
        } else if (!buk2.zu()) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem " + buk3.getGUID() + " is not stackable.");
            bl2 = false;
        } else if (buk3 == null) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() Item " + ers2.Mb + " was not found.");
            bl2 = false;
        } else if (!buk3.zu()) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() Item " + buk3.getGUID() + " is not stackable.");
            bl2 = false;
        } else if (buk2.br() != buk3.br()) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem.ResourceType='" + buk2.getResourceName() + "' InvItem.ResourceType='" + buk3.getResourceName() + "'");
            bl2 = false;
        } else if (buk2.eo() <= 0) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemInternallyMessage() MergingItem has invalid quantity.");
            dkh.c(5, "SFInventoryServer", "handleMergeItemInternallyMessage() " + buk2);
            bl2 = false;
        } else if (!this.kBg.b(ers2.Mb, ers2.ahZ)) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() ItemLock " + ers2.ahZ + " is invalid for item " + ers2.Mb);
            bl2 = false;
        } else if (!this.kBg.b(ers2.fzc, ers2.fzd)) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() MergingItemLock " + ers2.fzd + " is invalid for item " + ers2.fzc);
            bl2 = false;
        }
        if (!bl2) {
            this.b(ers2.cC(), 9, false, ers2.ac());
            return;
        }
        boolean bl3 = this.a(buk2, buk3, true);
        this.b(ers2.cC(), 9, bl3, ers2.ac());
    }

    private void a(gnb gnb2) {
        assert (this.Initialized);
        if (gnb2.huo == null) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem is null.");
            return;
        }
        if (gnb2.Mb == null) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() ItemGUID is null.");
            return;
        }
        if (gnb2.ahZ == null) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() ItemLockID is null.");
            return;
        }
        buk buk2 = gnb2.huo;
        buk buk3 = this.e(gnb2.Mb);
        boolean bl2 = true;
        if (buk3 == null) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() Item " + gnb2.Mb + " was not found.");
            bl2 = false;
        } else if (!buk2.zu()) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem " + buk3.getGUID() + " is not stackable.");
            bl2 = false;
        } else if (!buk3.zu()) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() Item " + buk3.getGUID() + " is not stackable.");
            bl2 = false;
        } else if (buk2.br() != buk3.br()) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem.ResourceType='" + buk2.getResourceName() + "' InvItem.ResourceType='" + buk3.getResourceName() + "'");
            bl2 = false;
        } else if (buk2.eo() <= 0) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem has invalid quantity.");
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() " + buk2);
            bl2 = false;
        } else if (!this.kBg.b(gnb2.Mb, gnb2.ahZ)) {
            dkh.c(5, "SFInventoryServer", "handleMergeItemMessage() ItemLock " + gnb2.ahZ + " is invalid for item " + gnb2.Mb);
            bl2 = false;
        }
        if (!bl2) {
            this.b(gnb2.cC(), 9, false, gnb2.ac());
            return;
        }
        boolean bl3 = this.a(buk2, buk3, false);
        this.b(gnb2.cC(), 9, bl3, gnb2.ac());
    }

    private void a(gnn gnn2) {
        assert (this.Initialized);
        if (gnn2.hvf == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemToSplitGUID is null.");
            return;
        }
        if (gnn2.hvg == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemToSplitLockID is null.");
            return;
        }
        if (gnn2.eKO <= 0) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() SplitQuantity is invalid.");
            return;
        }
        if (gnn2.Mb == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemGUID is null.");
            return;
        }
        if (gnn2.ahZ == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemLockID is null.");
            return;
        }
        buk buk2 = this.e(gnn2.hvf);
        buk buk3 = this.e(gnn2.Mb);
        boolean bl2 = true;
        if (buk2 == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item " + gnn2.hvf + " was not found.");
            bl2 = false;
        } else if (!buk2.zu()) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item " + buk2.getGUID() + " is not stackable.");
            bl2 = false;
        } else if (buk3 == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item " + gnn2.Mb + " was not found.");
            bl2 = false;
        } else if (!buk3.zu()) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item " + buk3.getGUID() + " is not stackable.");
            bl2 = false;
        } else if (buk2.eo() <= gnn2.eKO) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item " + buk2.getGUID() + " does not have enough quantity.");
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item.Quantity=" + buk2.eo() + " SplitQuantity=" + gnn2.eKO);
            bl2 = false;
        } else if (!this.kBg.b(buk2.getGUID(), gnn2.hvg)) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemLock " + gnn2.hvg + " is invalid for item " + buk2.getGUID());
            bl2 = false;
        } else if (!this.kBg.b(buk3.getGUID(), gnn2.ahZ)) {
            dkh.c(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemLock " + gnn2.ahZ + " is invalid for item " + buk3.getGUID());
            bl2 = false;
        }
        if (!bl2) {
            this.b(gnn2.cC(), 11, false, gnn2.ac());
            return;
        }
        boolean bl3 = this.a(buk2, buk3, gnn2.eKO);
        this.b(gnn2.cC(), 11, bl3, gnn2.ac());
    }

    private void a(fah fah2) {
        boolean bl2;
        assert (this.Initialized);
        if (fah2.Mb == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() ItemGUID is null.");
            return;
        }
        if (fah2.ahZ == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() ItemLockID is null.");
            return;
        }
        if (fah2.Mc == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() ContainerItemGUID is null.");
            return;
        }
        if (fah2.fTy == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() SplitGUID is null.");
            return;
        }
        if (fah2.eKO <= 0) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() SplitQuantity is invalid.");
            return;
        }
        buk buk2 = this.e(fah2.Mb);
        aji aji2 = this.kBf.fp(fah2.Mc);
        boolean bl3 = true;
        if (buk2 == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item " + fah2.Mb + " was not found.");
            bl3 = false;
        } else if (!buk2.zu()) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item " + buk2.getGUID() + " is not stackable.");
            bl3 = false;
        } else if (buk2.eo() <= fah2.eKO) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item " + buk2.getGUID() + " does not have enough quantity.");
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item.Quantity=" + buk2.eo() + " SplitQuantity=" + fah2.eKO);
            bl3 = false;
        } else if (aji2 == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Container " + fah2.Mc + " was not found.");
            bl3 = false;
        } else if (!this.kBg.b(buk2.getGUID(), fah2.ahZ)) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() ItemLock " + fah2.ahZ + " is invalid for item " + fah2.Mb);
            bl3 = false;
        }
        if (!bl3) {
            this.b(fah2.cC(), 10, false, fah2.ac());
            return;
        }
        boolean bl4 = aji2.xA() instanceof ewq;
        boolean bl5 = aji2.xA() instanceof lnh;
        this.a(buk2, aji2, fah2.fTy, fah2.eKO);
        buk buk3 = this.e(fah2.fTy);
        if (bl4) {
            boolean bl6 = this.a(buk3, fah2.fTz, false, false);
            if (!bl6) {
                dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item " + buk3.getGUID() + " could not be attached.");
                this.B(buk3);
            }
        } else if (bl5 && !(bl2 = this.b(buk3, fah2.fTz, false, false))) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item " + buk3.getGUID() + " could not be deposited.");
            this.B(buk3);
        }
        this.b(fah2.cC(), 10, true, fah2.ac());
    }

    private void a(ggo ggo2) {
        Object object;
        assert (this.Initialized);
        if (ggo2.Mb == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemMessage() ItemGUID is null.");
            return;
        }
        if (ggo2.ahZ == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemMessage() ItemLockID is null.");
            return;
        }
        if (ggo2.eKO <= 0) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemMessage() SplitQuantity is invalid.");
            return;
        }
        buk buk2 = this.e(ggo2.Mb);
        boolean bl2 = true;
        if (buk2 == null) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemMessage() Item " + ggo2.Mb + " was not found.");
            bl2 = false;
        } else if (!buk2.zu()) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemMessage() Item " + buk2.getGUID() + " is not stackable.");
            bl2 = false;
        } else if (buk2.eo() <= ggo2.eKO) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemMessage() Item " + buk2.getGUID() + " does not have enough quantity.");
            dkh.c(5, "SFInventoryServer", "handleSplitItemMessage() Item.Quantity=" + buk2.eo() + " SplitQuantity=" + ggo2.eKO);
            bl2 = false;
        } else if (!this.kBg.b(buk2.getGUID(), ggo2.ahZ)) {
            dkh.c(5, "SFInventoryServer", "handleSplitItemMessage() ItemLock " + ggo2.ahZ + " is invalid for item " + ggo2.Mb);
            bl2 = false;
        }
        if (!bl2) {
            this.b(ggo2.cC(), 10, false, ggo2.ac());
            return;
        }
        buk buk3 = this.b(buk2, ggo2.eKO);
        if (ggo2.hkp && gsr.xn(this.rY())) {
            object = buk3.WX();
            ((beo)this.fGQ).Kw().e((gkw)object);
        }
        if (ggo2.hko) {
            object = (iyd)this.MessageDelegator.a(7968, this.GUID, ggo2.cC());
            this.MessageDelegator.a(ggo2, (SFMessageBase)object);
            ((iyd)object).hun = buk3;
            this.MessageDelegator.w((SFMessageBase)object);
        }
        this.b(ggo2.cC(), 10, true, ggo2.ac());
    }

    protected final boolean a(buk buk2, buk buk3, boolean bl2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.zu());
        assert (buk2.eo() > 0);
        assert (buk3 != null);
        assert (buk3.zu());
        assert (buk3.eo() > 0);
        assert (buk2.br() == buk3.br());
        assert (this.lZ(buk3.getGUID()));
        if (bl2) assert (this.lZ(buk2.getGUID()));
        int n2 = buk3.eo() + buk2.eo();
        if (n2 < 0) {
            dkh.c(5, "SFInventoryServer", "mergeItems() Quantity overflow!");
            dkh.c(5, "SFInventoryServer", "mergeItems() MergingItem: " + buk2);
            dkh.c(5, "SFInventoryServer", "mergeItems() InvItem: " + buk3);
            return false;
        }
        buk3.aa(n2);
        float f2 = this.yb(buk3.br());
        float f3 = f2 * (float)buk3.eo();
        this.a(buk3.getGUID(), buk3.eo(), f3);
        if (bl2) {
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

    private boolean a(buk buk2, buk buk3, int n2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.eo() > 0);
        assert (buk2.eo() > n2);
        assert (buk3 != null);
        assert (buk3.eo() > 0);
        assert (n2 > 0);
        assert (this.lZ(buk2.getGUID()));
        assert (this.lZ(buk3.getGUID()));
        buk2.aa(buk2.eo() - n2);
        float f2 = this.yb(buk2.br());
        float f3 = f2 * (float)buk2.eo();
        this.a(buk2.getGUID(), buk2.eo(), f3);
        int n3 = buk3.eo() + n2;
        if (n3 < 0) {
            dkh.c(5, "SFInventoryServer", "splitAndMergeItemInternally() Quantity overflow!");
            dkh.c(5, "SFInventoryServer", "mergeItems() SplitQuantity: " + n2);
            dkh.c(5, "SFInventoryServer", "mergeItems() InvItem: " + buk3);
            return false;
        }
        buk3.aa(n3);
        f2 = this.yb(buk3.br());
        f3 = f2 * (float)buk3.eo();
        this.a(buk3.getGUID(), buk3.eo(), f3);
        if (gsr.xp(this.rY())) {
            this.B(buk2.getGUID(), buk2.eo());
            this.B(buk3.getGUID(), buk3.eo());
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).a(buk2.WX(), n2);
            ((gog)this.fGQ).b(buk3.WX(), n2);
        }
        return true;
    }

    private buk b(buk buk2, int n2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.eo() > 0);
        assert (n2 > 0);
        assert (buk2.eo() > n2);
        assert (this.lZ(buk2.getGUID()));
        buk2.aa(buk2.eo() - n2);
        buk buk3 = (buk)buk2.vz();
        buk3.setGUID(null);
        buk3.Xf();
        buk3.aa(n2);
        float f2 = this.yb(buk2.br());
        float f3 = f2 * (float)buk2.eo();
        this.a(buk2.getGUID(), buk2.eo(), f3);
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL(f2 * (float)n2);
        buk3.c((dsy)efr2);
        if (gsr.xp(this.rY())) {
            this.B(buk2.getGUID(), buk2.eo());
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).a(buk2.WX(), n2);
        }
        return buk3;
    }

    private void a(buk buk2, aji aji2, SFGUID sFGUID, int n2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.eo() > 0);
        assert (aji2 != null);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (buk2.eo() > n2);
        assert (this.lZ(buk2.getGUID()));
        buk2.aa(buk2.eo() - n2);
        float f2 = this.yb(buk2.br());
        float f3 = f2 * (float)buk2.eo();
        this.a(buk2.getGUID(), buk2.eo(), f3);
        buk buk3 = (buk)buk2.vz();
        buk3.setGUID(sFGUID);
        buk3.Xf();
        buk3.aa(n2);
        buk3.jo(0);
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL(f2 * (float)n2);
        buk3.c((dsy)efr2);
        boolean bl2 = this.a(buk3, aji2, false);
        assert (bl2);
        if (gsr.xp(this.rY())) {
            this.B(buk2.getGUID(), buk2.eo());
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).a(buk2.WX(), n2);
        }
    }

    public final void e(SFGUID sFGUID, float f2) {
        apf apf2 = (apf)this.MessageDelegator.a(12037, this.GUID, bvd.cVY);
        apf2.aGI = 4;
        apf2.Mb = sFGUID;
        apf2.oN = f2;
        this.MessageDelegator.d(apf2);
    }

    public final void f(SFGUID sFGUID, float f2) {
        czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
        czm2.aGI = 34;
        czm2.Mb = sFGUID;
        czm2.oN = f2;
        this.MessageDelegator.d(czm2);
    }

    @Override
    protected final void a(SFGUID sFGUID, int n2, dsy dsy2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (dsy2 != null);
        buk buk2 = this.mb(sFGUID);
        if (buk2 == null) {
            dkh.c(5, "SFInventoryServer", "handleItemAttribute() No item with WiretapGUID=" + sFGUID + " was found.");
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
                dkh.c(5, "SFInventoryServer", "handleItemAttribute() Unhandled datatype provided: '" + dsy2.auq() + "'");
                return;
            }
            default: {
                dkh.c(5, "SFInventoryServer", "handleItemAttribute() Invalid EventType provided: " + n2);
                return;
            }
        }
    }

    protected void a(buk buk2, SFGUID sFGUID, int n2, bee bee2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (bee2 != null);
        buk2.c(bee2);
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
        if (n3 == 1104 && !buk2.zv()) {
            this.f(buk2.getGUID(), buk2.getWeight());
        }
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
        } else if ((n3 == 1232 || n3 == 1234) && buk2.WV()) {
            ((jua)this).bUG().n(buk2);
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
    }

    private void a(buk buk2, SFGUID sFGUID, int n2, eme eme2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (eme2 != null);
        buk2.c(eme2);
    }

    private void a(buk buk2, SFGUID sFGUID, int n2, avv avv2) {
        assert (buk2 != null);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (avv2 != null);
        buk2.c(avv2);
    }

    public final boolean A(SFGUID sFGUID, int n2) {
        assert (this.Initialized);
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryServer", "decreaseItemQuantity() ItemGUID is null.");
            return false;
        }
        if (n2 <= 0) {
            dkh.c(5, "SFInventoryServer", "decreaseItemQuantity() QuantityDecrease <= 0.");
            return false;
        }
        boolean bl2 = true;
        buk buk2 = this.e(sFGUID);
        if (buk2 == null) {
            dkh.c(5, "SFInventoryServer", "decreaseItemQuantity() Item " + sFGUID + " was not found.");
            bl2 = false;
        } else if (!buk2.zu()) {
            dkh.c(5, "SFInventoryServer", "decreaseItemQuantity() Item " + sFGUID + " is not stackable.");
            bl2 = false;
        } else if (buk2.eo() < n2) {
            dkh.c(5, "SFInventoryServer", "decreaseItemQuantity() Item " + sFGUID + " does not have enough quantity.");
            dkh.c(5, "SFInventoryServer", "decreaseItemQuantity() Item.Quantity=" + buk2.eo() + " QuantityDecrease=" + n2);
            bl2 = false;
        } else if (!this.kBg.ix(sFGUID)) {
            dkh.c(5, "SFInventoryServer", "decreaseItemQuantity() Item " + sFGUID + " can't be locked.");
            bl2 = false;
        }
        if (!bl2) {
            dkh.c(5, "SFInventoryServer", "decreaseItemQuantity() Can't decrease item quantity.");
            return false;
        }
        boolean bl3 = this.c(buk2, n2);
        return bl3;
    }

    public final boolean a(SFGUID sFGUID, ajo ajo2, int n2) {
        assert (this.Initialized);
        if (sFGUID == null) {
            dkh.c(5, "SFInventoryServer", "decreaseLockedItemQuantity() ItemGUID is null.");
            return false;
        }
        if (ajo2 == null) {
            dkh.c(5, "SFInventoryServer", "decreaseLockedItemQuantity() ItemLockID is null.");
            return false;
        }
        if (n2 <= 0) {
            dkh.c(5, "SFInventoryServer", "decreaseLockedItemQuantity() QuantityDecrease <= 0.");
            return false;
        }
        boolean bl2 = true;
        buk buk2 = this.e(sFGUID);
        if (buk2 == null) {
            dkh.c(5, "SFInventoryServer", "decreaseLockedItemQuantity() Item " + sFGUID + " was not found.");
            bl2 = false;
        } else if (!buk2.zu()) {
            dkh.c(5, "SFInventoryServer", "decreaseLockedItemQuantity() Item " + sFGUID + " is not stackable.");
            bl2 = false;
        } else if (buk2.eo() < n2) {
            dkh.c(5, "SFInventoryServer", "decreaseLockedItemQuantity() Item " + sFGUID + " does not have enough quantity.");
            dkh.c(5, "SFInventoryServer", "decreaseLockedItemQuantity() Item.Quantity=" + buk2.eo() + " QuantityDecrease=" + n2);
            bl2 = false;
        } else if (!this.kBg.b(sFGUID, ajo2)) {
            dkh.c(5, "SFInventoryServer", "decreaseLockedItemQuantity() ItemLock " + ajo2 + " is invalid for item " + sFGUID);
            bl2 = false;
        }
        if (!bl2) {
            dkh.c(5, "SFInventoryServer", "decreaseLockedItemQuantity() Can't decrease item quantity.");
            return false;
        }
        boolean bl3 = this.c(buk2, n2);
        return bl3;
    }

    private void a(gyo gyo2) {
        assert (this.Initialized);
        boolean bl2 = true;
        buk buk2 = null;
        if (gyo2.Mb == null) {
            dkh.c(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() ItemGUID is null.");
            bl2 = false;
        } else if (gyo2.ahZ == null) {
            dkh.c(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() ItemLockID is null.");
            bl2 = false;
        } else if (gyo2.hNM <= 0) {
            dkh.c(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() QuantityDecrease is invalid.");
            bl2 = false;
        } else {
            buk2 = this.e(gyo2.Mb);
            if (buk2 == null) {
                dkh.c(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() Item " + gyo2.Mb + " was not found.");
                bl2 = false;
            } else if (!buk2.zu()) {
                dkh.c(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() Item " + buk2.getGUID() + " is not stackable.");
                dkh.c(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() " + buk2);
                bl2 = false;
            } else if (!this.kBg.b(buk2.getGUID(), gyo2.ahZ)) {
                dkh.c(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() ItemLock " + gyo2.ahZ + " is invalid for item " + buk2.getGUID());
                bl2 = false;
            }
        }
        if (!bl2) {
            this.b(gyo2.cC(), 7, false, gyo2.bu);
            return;
        }
        assert (buk2 != null);
        boolean bl3 = this.a(gyo2.Mb, gyo2.ahZ, gyo2.hNM);
        this.b(gyo2.cC(), 7, bl3, gyo2.bu);
        if (gyo2.hNN) {
            buk buk3 = (buk)buk2.vz();
            buk3.setGUID(null);
            buk3.Xf();
            buk3.aa(gyo2.hNM);
            fad fad2 = (fad)this.MessageDelegator.a(7954, this.GUID, gyo2.cC());
            this.MessageDelegator.a(gyo2, fad2);
            fad2.GT = buk3;
            this.MessageDelegator.w(fad2);
        }
    }

    private void a(cks cks2) {
        assert (this.Initialized);
        boolean bl2 = true;
        buk buk2 = null;
        if (cks2.Mb == null) {
            dkh.c(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() ItemGUID is null.");
            bl2 = false;
        } else if (cks2.ahZ == null) {
            dkh.c(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() ItemLockID is null.");
            bl2 = false;
        } else if (cks2.dHQ <= 0) {
            dkh.c(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() QuantityIncrease is invalid.");
            bl2 = false;
        } else {
            buk2 = this.e(cks2.Mb);
            if (buk2 == null) {
                dkh.c(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() Item " + cks2.Mb + " was not found.");
                bl2 = false;
            } else if (!buk2.zu()) {
                dkh.c(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() Item " + buk2.getGUID() + " is not stackable.");
                dkh.c(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() " + buk2);
                bl2 = false;
            } else if (!this.kBg.b(buk2.getGUID(), cks2.ahZ)) {
                dkh.c(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() ItemLock " + cks2.ahZ + " is invalid for item " + buk2.getGUID());
                bl2 = false;
            }
        }
        if (!bl2) {
            this.b(cks2.cC(), 8, false, cks2.bu);
            return;
        }
        this.d(buk2, cks2.dHQ);
        this.b(cks2.cC(), 8, true, cks2.bu);
    }

    private void a(knv knv2) {
        assert (this.Initialized);
        boolean bl2 = true;
        buk buk2 = null;
        if (knv2.ResourceType <= 0) {
            dkh.c(5, "SFInventoryServer", "handleResourceAddRequest() ResourceType is invalid.");
            bl2 = false;
        } else if ((float)knv2.jW <= 0.0f) {
            dkh.c(5, "SFInventoryServer", "handleResourceAddRequest() Quantity is invalid.");
            bl2 = false;
        } else {
            buk2 = knv2.Mc == null ? this.kBh.sL(knv2.ResourceType) : this.kBh.v(knv2.Mc, knv2.ResourceType);
            if (buk2 == null) {
                bl2 = false;
            } else if (!buk2.zu()) {
                dkh.c(5, "SFInventoryServer", "handleResourceAddRequest() Item " + buk2.getGUID() + " is not stackable.");
                dkh.c(5, "SFInventoryServer", "handleResourceAddRequest() " + buk2);
                bl2 = false;
            }
        }
        if (bl2) {
            this.d(buk2, knv2.jW);
        }
        bpj bpj2 = (bpj)this.MessageDelegator.a(7994, this.GUID, knv2.cC());
        this.MessageDelegator.a(knv2, bpj2);
        bpj2.cKw = bl2;
        bpj2.ResourceType = knv2.ResourceType;
        bpj2.jW = knv2.jW;
        bpj2.Mc = knv2.Mc;
        if (bl2 && buk2 != null) {
            bpj2.Mb = buk2.getGUID();
        }
        this.MessageDelegator.w(bpj2);
    }

    protected final boolean c(buk buk2, int n2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.eo() > 0);
        assert (buk2.zu());
        assert (n2 > 0);
        assert (buk2.eo() >= n2);
        buk2.aa(buk2.eo() - n2);
        assert (buk2.eo() >= 0);
        if (buk2.eo() == 0) {
            boolean bl2 = this.a(buk2, true, true);
            if (!bl2) {
                dkh.c(5, "SFInventoryServer", "decreaseItemQuantity() Item " + buk2.getGUID() + " could not be removed.");
                assert (false);
                return false;
            }
        } else {
            float f2 = this.yb(buk2.br());
            float f3 = f2 * (float)buk2.eo();
            this.a(buk2.getGUID(), buk2.eo(), f3);
            if (gsr.xp(this.rY())) {
                this.B(buk2.getGUID(), buk2.eo());
            }
            if (gsr.xk(this.rY())) {
                ((gog)this.fGQ).a(buk2.WX(), n2);
            }
        }
        return true;
    }

    private void d(buk buk2, int n2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.eo() > 0);
        assert (buk2.zu());
        assert (n2 > 0);
        buk2.aa(buk2.eo() + n2);
        float f2 = this.yb(buk2.br());
        float f3 = f2 * (float)buk2.eo();
        this.a(buk2.getGUID(), buk2.eo(), f3);
        if (gsr.xp(this.rY())) {
            this.B(buk2.getGUID(), buk2.eo());
        }
        if (gsr.xk(this.rY())) {
            ((gog)this.fGQ).b(buk2.WX(), n2);
        }
    }

    public final void blx() {
        lnh lnh2 = this.kBf.ape();
        if (lnh2 == null) {
            dkh.c(5, "SFInventoryServer", "clearEnchantmentContainer() EnchantmentContainer is null.");
            return;
        }
        this.a(lnh2, false);
    }

    public final void asV() {
        ewq ewq2 = this.kBf.apg();
        if (ewq2 == null) {
            dkh.c(5, "SFInventoryServer", "clearPaperdollContainer() PaperdollContainer is null.");
            return;
        }
        this.a(ewq2, false);
    }

    protected final float yb(int n2) {
        float f2 = lft.yb(n2);
        if (f2 < 0.0f) {
            dkh.c(5, "SFInventoryServer", "getUnitWeight() Unitweight is invalid so we use the default one.");
            f2 = 1.0f;
        }
        return f2;
    }

    private void a(cip cip2, boolean bl2) {
        assert (cip2 != null);
        assert (cip2 instanceof lnh || cip2 instanceof ewq);
        boolean bl3 = cip2 instanceof lnh;
        int n2 = SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal();
        if (cip2.jVU.xB()) {
            int n3 = 0;
            List list = cip2.bVU().xz();
            while (n3 != list.size()) {
                boolean bl4;
                buk buk2 = (buk)((aji)list.get(n3)).xA();
                if (this.kBg.iz(buk2.getGUID())) {
                    ++n3;
                    continue;
                }
                if (bl3) {
                    if (bl2 && buk2.WR() == n2) {
                        ++n3;
                        continue;
                    }
                    bl4 = this.c(buk2, true, false);
                    if (bl4) continue;
                    dkh.c(5, "SFInventoryServer", "clearContainer() Could not withdraw item when clearing the container in inventory " + this.GUID);
                    dkh.c(5, "SFInventoryServer", "clearContainer() ChildNodes.Size=" + list.size() + " LockedItemCounter=" + n3);
                    dkh.c(5, "SFInventoryServer", "clearContainer() ContainerItem=" + cip2);
                    dkh.c(5, "SFInventoryServer", "clearContainer() ChildItem: " + buk2);
                    ++n3;
                    continue;
                }
                bl4 = this.b(buk2, true, false);
                if (bl4) continue;
                dkh.c(5, "SFInventoryServer", "clearContainer() Could not detach item when clearing the container in inventory " + this.GUID);
                dkh.c(5, "SFInventoryServer", "clearContainer() ChildNodes.Size=" + list.size() + " LockedItemCounter=" + n3);
                dkh.c(5, "SFInventoryServer", "clearContainer() ContainerItem=" + cip2);
                dkh.c(5, "SFInventoryServer", "clearContainer() ChildItem: " + buk2);
                ++n3;
            }
        }
    }

    private void D(buk buk2) {
        assert (buk2 != null);
        assert (buk2.zv());
        if (buk2.jVU.xB()) {
            int n2 = 0;
            List list = buk2.bVU().xz();
            while (n2 != list.size()) {
                buk buk3 = (buk)((aji)list.get(n2)).xA();
                if (this.kBg.iz(buk3.getGUID())) {
                    ++n2;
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
        this.MessageDelegator.d(czm2);
    }

    protected final void B(SFGUID sFGUID, int n2) {
        assert (this.Initialized);
        czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
        czm2.aGI = 18;
        czm2.Mb = sFGUID;
        czm2.jW = n2;
        this.MessageDelegator.d(czm2);
    }

    protected void iw(SFGUID sFGUID) {
        assert (this.Initialized);
        czm czm2 = (czm)this.MessageDelegator.a(12040, this.GUID, bvd.cVY);
        czm2.aGI = 4;
        czm2.Mb = sFGUID;
        this.MessageDelegator.d(czm2);
    }

    protected final void a(SFGUID sFGUID, int n2, float f2) {
        assert (this.ServerObject);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (f2 >= 0.0f);
        buh buh2 = (buh)this.MessageDelegator.a(6154, this.GUID, sFGUID);
        buh2.jW = n2;
        buh2.oN = f2;
        this.MessageDelegator.w(buh2);
    }
}


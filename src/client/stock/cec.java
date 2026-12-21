// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public abstract class cec
extends cdb {
    private int opz = 0;
    private final Map oqa = ner.rzk();
    private boolean oqb = false;
    private boolean cnlg = false;
    private String oqd = null;
    private static final dep oqe = new dep(true);

    public cec(int n) {
        super(n);
    }

    public final int fqc() {
        return this.opz;
    }

    public final void bcl(int n) {
    }

    public String fqd() {
        return this.oqd;
    }

    public void alx(String string) {
        this.oqd = string;
    }

    @Override
    protected void aaa(fwj fwj2) {
        switch (fwj2.kor()) {
            case 7940: {
                this.aaa((fws)fwj2);
                break;
            }
            case 7953: {
                this.aaa((fvy)fwj2);
                break;
            }
            case 7962: {
                this.aaa((fxo)fwj2);
                break;
            }
            case 7966: {
                this.aaa((fwi)fwj2);
                break;
            }
            case 7967: {
                this.aaa((fxj)fwj2);
                break;
            }
            case 7964: {
                this.aaa((fwq)fwj2);
                break;
            }
            case 7981: {
                this.aab((fwz)fwj2);
                break;
            }
            case 7974: {
                this.aaa((fwg)fwj2);
                break;
            }
            case 7983: {
                this.aaa((fwp)fwj2);
                break;
            }
            case 7987: {
                this.aaa((fve)fwj2);
                break;
            }
            case 7988: {
                this.aaa((fwd)fwj2);
                break;
            }
            case 7990: {
                this.aaa((fwh)fwj2);
                break;
            }
            case 7991: {
                this.aaa((fxh)fwj2);
                break;
            }
            case 7992: {
                this.aaa((fxi)fwj2);
                break;
            }
            case 7993: {
                this.aab((fwu)fwj2);
                break;
            }
            default: {
                super.aaa(fwj2);
            }
        }
    }

    private void aaa(fve fve2) {
        switch (fve2.goc) {
            case 1: {
                this.fqk();
                break;
            }
            case 2: {
                ccu ccu2 = this.oie.frc();
                if (ccu2 == null) {
                    nhv.aav(5, "SFInventoryServer", "handleClearContainerMessage() EnchantmentContainer is null.");
                    return;
                }
                this.aaa(ccu2, true);
                break;
            }
            case 3: {
                this.fql();
                break;
            }
            case 4: {
                if (fve2.gpb == null) {
                    nhv.aav(5, "SFInventoryServer", "handleClearContainerMessage() ContainerItemGUID is null.");
                    return;
                }
                cdi cdi2 = this.ase(fve2.gpb);
                if (cdi2 == null) {
                    nhv.aav(5, "SFInventoryServer", "handleClearContainerMessage() Could not find item " + String.valueOf(fve2.gpb));
                    return;
                }
                if (!cdi2.fnx()) {
                    nhv.aav(5, "SFInventoryServer", "handleClearContainerMessage() Item " + String.valueOf(cdi2.getGUID()) + " is not a container.");
                    nhv.aav(5, "SFInventoryServer", "handleClearContainerMessage() " + String.valueOf(cdi2));
                    return;
                }
                this.abp(cdi2);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() Invalid containertype provided: " + fve2.goc);
                return;
            }
        }
    }

    private void aaa(fwd fwd2) {
        boolean bl = true;
        if (fwd2.gpb == null) {
            nhv.aav(5, "SFInventoryServer", "handleItemTransferCheckRequest() ContainerItemGUID is null.");
            bl = false;
        } else if (fwd2.zbj <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleItemTransferCheckRequest() DepthOfSubTree is invalid.");
            bl = false;
        } else if (fwd2.zbk <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleItemTransferCheckRequest() ItemCountInSubTree is invalid.");
            bl = false;
        } else if (fwd2.gdu <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleItemTransferCheckRequest() ItemResourceType is invalid.");
            bl = false;
        } else {
            bl = this.aab(fwd2.gpb, fwd2.zbj, fwd2.zbk, fwd2.gdu);
        }
        fwe fwe2 = (fwe)this.MessageDelegator.aap(7989, this.GUID, fwd2.aej());
        fwe2.aiiy = bl;
        this.MessageDelegator.abd(fwe2);
    }

    private void aaa(fwp fwp2) {
        if (fwp2.hee == null) {
            nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ResourceQueryInfo is null.");
            return;
        }
        cey cey2 = fwp2.hee;
        if (cey2.fqq() == null) {
            nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() InventoryGUID is null.");
            return;
        }
        if (!cey2.fqq().equals(this.GUID)) {
            nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() QueryInfo.InventoryGUID=" + String.valueOf(cey2.fqq()));
            nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() Inventory.GUID=" + String.valueOf(this.GUID));
            return;
        }
        if (cey2.getResourceType() <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ResourceType is invalid.");
            return;
        }
        if (cey2.byd() <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() Quantity is invalid.");
            return;
        }
        cej[] cejArray = cey2.fqw();
        ngg[] nggArray = cey2.ftl();
        if (cejArray == null) {
            nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ItemInfos array is null.");
            return;
        }
        if (nggArray == null) {
            nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ItemLockIDs array is null.");
            return;
        }
        if (cejArray.length != nggArray.length) {
            nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ItemInfos.length=" + cejArray.length);
            nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ItemLockIDs.length=" + nggArray.length);
            return;
        }
        int n = cejArray.length;
        for (int i = 0; i < n; ++i) {
            if (cejArray[i].GUID == null) {
                nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() GUID is null for iteminfo " + i);
                return;
            }
            if (cejArray[i].ResourceType <= 0) {
                nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ResourceType is invalid for iteminfo " + i);
                return;
            }
            if (cejArray[i].gjm <= 0) {
                nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() Quantity is invalid for iteminfo " + i);
                return;
            }
            if (!this.oie.atl(cejArray[i].GUID)) {
                nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() Could not find item " + String.valueOf(cejArray[i]));
                return;
            }
            if (this.oig.aab(cejArray[i].GUID, nggArray[i])) continue;
            nhv.aav(5, "SFInventoryServer", "handleQueryContentRemoveMessage() ItemLock " + i + " is not valid for iteminfo " + String.valueOf(cejArray[i]));
            return;
        }
        this.aac(cey2);
    }

    public void aae(SFGUID sFGUID, SFGUID sFGUID2, String string) {
        SFSessionObjectPlayer sFSessionObjectPlayer = null;
        if (this.oid instanceof cux) {
            sFSessionObjectPlayer = ((cux)this.oid).hgs();
        } else if (this.oid instanceof cxg) {
            sFSessionObjectPlayer = ((cxg)this.oid).bxz();
        }
        if (sFSessionObjectPlayer == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() SessionObjectPlayer is null");
            return;
        }
        aiq aiq2 = sFSessionObjectPlayer.bes();
        if (aiq2 == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() PersistentSessionObject is null");
            return;
        }
        cff cff2 = aiq2.azy();
        if (cff2 == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() GlobalWalletManager is null");
            return;
        }
        if (!cff2.ama(string)) {
            nhv.aav(5, "SFInventoryServer", "moveGlobalCurrency() Global Currency could not be removed");
            return;
        }
        if (string.equals("") || string.equals("0")) {
            return;
        }
        if (new BigDecimal(string).intValue() < 1) {
            return;
        }
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.GUID, aiq2.getGUID());
        fww2.ResourceTypes = new int[]{SFResourceConstants.ukv};
        fww2.ahtg = new int[]{new BigDecimal(string).intValue()};
        fww2.aikp = false;
        fww2.aiko = null;
        this.MessageDelegator.abd(fww2);
    }

    private boolean aac(BigDecimal bigDecimal) {
        SFSessionObjectPlayer sFSessionObjectPlayer = null;
        if (this.oid instanceof cux) {
            sFSessionObjectPlayer = ((cux)this.oid).hgs();
        } else if (this.oid instanceof cxg) {
            sFSessionObjectPlayer = ((cxg)this.oid).bxz();
        }
        if (sFSessionObjectPlayer == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() SessionObjectPlayer is null");
            return false;
        }
        aiq aiq2 = sFSessionObjectPlayer.bes();
        if (aiq2 == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() PersistentSessionObject is null");
            return false;
        }
        cff cff2 = aiq2.azy();
        if (cff2 == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() GlobalWalletManager is null");
            return false;
        }
        cff2.aaj(bigDecimal);
        return true;
    }

    public void abf(cdi cdi2) {
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() source item is null");
            return;
        }
        if (cdi2.getResourceType() != SFResourceConstants.ukv) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() source item is not gold!?!");
            return;
        }
        int n = cdi2.byd();
        SFSessionObjectPlayer sFSessionObjectPlayer = null;
        if (this.oid instanceof cux) {
            sFSessionObjectPlayer = ((cux)this.oid).hgs();
        } else if (this.oid instanceof cxg) {
            sFSessionObjectPlayer = ((cxg)this.oid).bxz();
        }
        if (sFSessionObjectPlayer == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() SessionObjectPlayer is null");
            return;
        }
        aiq aiq2 = sFSessionObjectPlayer.bes();
        if (aiq2 == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() PersistentSessionObject is null");
            return;
        }
        cff cff2 = aiq2.azy();
        if (cff2 == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() GlobalWalletManager is null");
            return;
        }
        if (!this.atc(cdi2.getGUID())) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() sourceItem " + String.valueOf(cdi2.getGUID()) + " could not be removed");
            return;
        }
        cff2.bdc(n);
        if (aiq2 != null) {
            aiq2.aaa(SFSkillConstants.vye, SFResourceConstants.ukv, (SFVector3)null);
        }
    }

    private boolean aad(BigDecimal bigDecimal) {
        SFSessionObjectPlayer sFSessionObjectPlayer = null;
        if (this.oid instanceof cux) {
            sFSessionObjectPlayer = ((cux)this.oid).hgs();
        } else if (this.oid instanceof cxg) {
            sFSessionObjectPlayer = ((cxg)this.oid).bxz();
        }
        if (sFSessionObjectPlayer == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() SessionObjectPlayer is null");
            return false;
        }
        aiq aiq2 = sFSessionObjectPlayer.bes();
        if (aiq2 == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() PersistentSessionObject is null");
            return false;
        }
        cff cff2 = aiq2.azy();
        if (cff2 == null) {
            nhv.aav(5, "SFInventoryServer", "addGoldItemToGlobalCurrency() GlobalWalletManager is null");
            return false;
        }
        return cff2.aah(bigDecimal);
    }

    private void aaa(fwq fwq2) {
        if (fwq2.ResourceTypes == null) {
            nhv.aav(5, "SFInventoryServer", "handleQueryInfoRequest() ResourceTypes array is null.");
            return;
        }
        if (fwq2.ahtg == null) {
            nhv.aav(5, "SFInventoryServer", "handleQueryInfoRequest() Quantities array is null.");
            return;
        }
        if (fwq2.ResourceTypes.length != fwq2.ahtg.length) {
            nhv.aav(5, "SFInventoryServer", "handleQueryInfoRequest() ResourceTypes array and Quantities array have different length.");
            return;
        }
        SFInventoryConstants$ItemStateTypes sFInventoryConstants$ItemStateTypes = SFInventoryConstants$ItemStateTypes.getItemStateType(fwq2.aikc);
        if (sFInventoryConstants$ItemStateTypes == null) {
            nhv.aav(5, "SFInventoryServer", "handleQueryInfoRequest() ItemStateType is invalid.");
            return;
        }
        cey[] ceyArray = this.oih.aaa(fwq2.ResourceTypes, fwq2.ahtg, sFInventoryConstants$ItemStateTypes, fwq2.aikd);
        boolean bl = false;
        if (ceyArray == null) {
            nhv.aav(5, "SFInventoryServer", "handleQueryInfoRequest() Could not perform any query.");
            bl = true;
        } else {
            int n = ceyArray.length;
            for (int i = 0; i < n; ++i) {
                if (ceyArray[i] != null) continue;
                bl = true;
                break;
            }
        }
        fwr fwr2 = (fwr)this.MessageDelegator.aap(7965, this.GUID, fwq2.aej());
        this.MessageDelegator.aab(fwq2, fwr2);
        fwr2.ResourceTypes = fwq2.ResourceTypes;
        fwr2.ahtg = fwq2.ahtg;
        fwr2.aike = bl;
        if (!bl) {
            fwr2.aikf = ceyArray;
        }
        this.MessageDelegator.abd(fwr2);
    }

    private void aaa(fxo fxo2) {
        if (fxo2.aily) {
            boolean bl = this.oig.fon();
            if (!bl) {
                nhv.aav(5, "SFInventoryServer", "handleSystemLockRequestMessage() SystemLock could not be set on inventory " + String.valueOf(this.GUID));
                return;
            }
        } else {
            boolean bl = this.oig.fom();
            if (!bl) {
                nhv.aav(5, "SFInventoryServer", "handleSystemLockRequestMessage() SystemLock could not be released from inventory " + String.valueOf(this.GUID));
                return;
            }
        }
    }

    private boolean aab(SFGUID sFGUID, int n, int n2, int n3) {
        cdi cdi2;
        assert (this.Initialized);
        cem cem2 = this.oie.atn(sFGUID);
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryServer", "performTransferCheck() Could not find item " + String.valueOf(sFGUID));
            return false;
        }
        if (cem2.frw() instanceof cdi && !(cdi2 = (cdi)cem2.frw()).fnx()) {
            nhv.aav(5, "SFInventoryServer", "performTransferCheck() Item " + String.valueOf(cdi2.getGUID()) + " is not a container.");
            return false;
        }
        int n4 = cem2.fsb();
        if (n4 + n > 5) {
            nhv.aav(5, "SFInventoryServer", "performTransferCheck() Max depth of subtree is exceeded.");
            nhv.aav(5, "SFInventoryServer", "performTransferCheck() TargetContainerDepth=" + n4 + " DepthOfSubTree=" + n);
            return false;
        }
        int n5 = this.oie.fqr().size();
        if (this.bcb(n5 + n2)) {
            nhv.aav(5, "SFInventoryServer", "performTransferCheck() Max number of items in inventory is reached.");
            return false;
        }
        int n6 = this.oih.bcj(n3);
        if (n6 >= 999) {
            nhv.aav(5, "SFInventoryServer", "performTransferCheck() Max number of equal items in inventory is reached.");
            return false;
        }
        return true;
    }

    private boolean bcb(int n) {
        cxg cxg2;
        int n2 = SFInventoryConstants.omm;
        if (this.fmg().equals(SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION)) {
            cxg2 = (cxg)this.fmd();
            if (cxg2 == null) {
                nhv.aav(5, "SFInventoryServer", "exceedsQuantity() creatureBankServer is null");
                return true;
            }
            if (cxg2.bxz() == null) {
                nhv.aav(5, "SFInventoryServer", "exceedsQuantity() SessionObjectPlayer is null");
                return true;
            }
            afx afx2 = cxg2.bxz().bes().axp().adi(4099);
            if (afx2 != null) {
                n2 = afx2.aop() * 100;
            }
        }
        if (this.fmg().equals(SFInventoryConstants$InventoryType.INVENTORY_BANK)) {
            cxg2 = (cxg)this.fmd();
            if (cxg2 == null) {
                nhv.aav(5, "SFInventoryServer", "exceedsQuantity() creatureBankServer is null");
                return true;
            }
            if (cxg2.bxz() == null) {
                nhv.aav(5, "SFInventoryServer", "exceedsQuantity() SessionObjectPlayer is null");
                return true;
            }
            if (cxg2.bxz() != null && cxg2.bxz().bes() != null && cxg2.bxz().bes().bas()) {
                n2 = 750;
            }
        }
        return n > n2;
    }

    public final SFGUID fqe() {
        return this.MessageDelegator.kbu();
    }

    public final boolean abg(cdi cdi2) {
        assert (this.Initialized);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "addInventoryItem() Item is null.");
            return false;
        }
        if (this.oie.atl(cdi2.getGUID())) {
            nhv.aav(5, "SFInventoryServer", "addInventoryItem() Item " + String.valueOf(cdi2.getGUID()) + " already exists.");
            return false;
        }
        return this.aaa(cdi2, this.oie.fri(), false);
    }

    @Override
    public final boolean aaa(ceh ceh2, cem cem2) {
        assert (!this.Initialized);
        if (ceh2 == null) {
            nhv.aav(5, "SFInventoryServer", "addItemForVerification() ItemBase is null.");
            return false;
        }
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryServer", "addItemForVerification() ParentNode is null.");
            return false;
        }
        if (this.oie.atl(ceh2.getGUID())) {
            nhv.aav(5, "SFInventoryServer", "addItemForVerification Item " + String.valueOf(ceh2.getGUID()) + " already exists.");
            return false;
        }
        if (ceh2 instanceof cdi) {
            return this.aaa((cdi)ceh2, cem2, true);
        }
        return super.aaa(ceh2, cem2);
    }

    public final cdi ase(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryServer", "getInventoryItem() ItemGUID is null.");
            return null;
        }
        ceh ceh2 = this.oie.atm(sFGUID);
        if (ceh2 == null) {
            return null;
        }
        if (ceh2 instanceof cdi) {
            return (cdi)ceh2;
        }
        nhv.aav(5, "SFInventoryServer", "getInventoryItem() Item " + String.valueOf(sFGUID) + " is not an inventoryitem: " + ceh2.getClass().getName());
        return null;
    }

    public final boolean atc(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryServer", "removeInventoryItem() ItemGUID is null.");
            return false;
        }
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "removeInventoryItem() Item is null");
            return false;
        }
        return this.abh(cdi2);
    }

    public final boolean abh(cdi cdi2) {
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "removeInventoryItem() Item is null.");
            return false;
        }
        return this.aae(cdi2, true);
    }

    public final boolean abi(cdi cdi2) {
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "removeInventoryItemForTransfer() Item is null.");
            return false;
        }
        return this.aae(cdi2, false);
    }

    public final void aaa(cey cey2, int n) {
        assert (cey2 != null);
        assert ((float)n > 0.0f);
        assert ((float)cey2.byd() > 0.0f);
        assert (cey2.byd() > n);
        int n2 = n;
        cej[] cejArray = cey2.fqw();
        int n3 = cejArray.length;
        for (int i = 0; i < n3; ++i) {
            cdi cdi2 = this.ase(cejArray[i].GUID);
            if (cdi2 == null) {
                nhv.aav(5, "SFInventoryServer", "removePartOfQueryContent() InvItem is null for GUID: " + String.valueOf(cejArray[i].GUID));
                return;
            }
            assert (cdi2.fnz());
            if (n2 > cejArray[i].gjm) {
                this.aai(cdi2, cejArray[i].gjm);
                n2 -= cejArray[i].gjm;
            } else {
                this.aai(cdi2, n2);
                n2 -= n2;
            }
            if ((float)n2 != 0.0f) continue;
            return;
        }
        assert (n2 == 0);
    }

    public final void aac(cey cey2) {
        assert (cey2 != null);
        if (cey2.getResourceType() == SFResourceConstants.ukv) {
            if (cey2.ftl() != null) {
                boolean bl = ((cff)this.oif).aac(cey2.ftl()[0]);
                if (!bl) {
                    nhv.aav(5, "SFInventoryServer", "handleResourceRemoveRequest() could not decrease locked wallet gold!");
                }
            } else {
                boolean bl = ((cff)this.oif).bda(cey2.byd());
                if (!bl) {
                    nhv.aav(5, "SFInventoryServer", "handleResourceRemoveRequest() could not decrease wallet gold!");
                }
            }
            return;
        }
        int n = cey2.byd();
        cej[] cejArray = cey2.fqw();
        int n2 = cejArray.length;
        for (int i = 0; i < n2; ++i) {
            cdi cdi2 = this.ase(cejArray[i].GUID);
            if (cdi2 == null) {
                nhv.aav(5, "SFInventoryServer", "removeQueryContent() InvItem is null for GUID: " + String.valueOf(cejArray[i].GUID));
                return;
            }
            if (cdi2.fnz()) {
                if (n > cejArray[i].gjm) {
                    this.aai(cdi2, cejArray[i].gjm);
                    n -= cejArray[i].gjm;
                    continue;
                }
                this.aai(cdi2, n);
                n -= n;
                continue;
            }
            boolean bl = this.aae(cdi2, true);
            if (!bl) {
                nhv.aav(5, "SFInventoryServer", "removeQueryContent() Item " + String.valueOf(cdi2.getGUID()) + " could not be removed.");
                assert (false);
            }
            if (n > cejArray[i].gjm) {
                n -= cejArray[i].gjm;
                continue;
            }
            n -= n;
        }
        assert (n == 0);
    }

    protected final boolean aaa(cdi cdi2, cem cem2, boolean bl) {
        Object object;
        boolean bl2;
        assert (this.Initialized != bl);
        assert (cdi2 != null);
        assert (cem2 != null);
        assert (cdi2.getResourceType() > 0) : cdi2.getGUID();
        assert (cdi2.fnn() != null);
        if (!bl) {
            this.abj(cdi2);
        }
        if (!(bl2 = this.aab((ceh)cdi2, cem2))) {
            nhv.aav(5, "SFInventoryServer", "addInventoryItem() Item " + String.valueOf(cdi2.getGUID()) + " could not be added to containeritem " + String.valueOf(cem2.frw().getGUID()));
            return false;
        }
        if (bl) {
            return true;
        }
        assert (this.Initialized);
        if (SFInventoryConstants.bbw(this.fmf())) {
            object = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
            ((hdz)object).goz = 1;
            ((hdz)object).ili = cdi2.getGUID();
            ((hdz)object).ResourceType = cdi2.getResourceType();
            ((hdz)object).gpd = cdi2.cbi();
            ((hdz)object).gjm = cdi2.byd();
            ((hdz)object).god = cdi2.cat();
            ((hdz)object).gpb = cem2.frw().getGUID();
            this.MessageDelegator.abc((SFMessageBase)object);
        }
        if ((object = SFInventoryConstants.bbz(cdi2.getResourceType())) != null && ((cfg)object).osr.length > 0) {
            cdi2.asn(this.MessageDelegator.kbu());
            this.aaa(cdi2.getGUID(), cdi2.fno(), ((cfg)object).osr, ((cfg)object).oss, ((cfg)object).ost);
        }
        if (SFInventoryConstants.bbr(this.fmf())) {
            ((cdu)this.oid).aaf(cdi2.fnr());
        }
        return true;
    }

    protected final void abj(cdi cdi2) {
        int n;
        HashSet hashSet = this.wwb();
        if (this.opz == 0) {
            n = 0;
            Iterator iterator = hashSet.iterator();
            while (iterator.hasNext()) {
                int n2 = (Integer)iterator.next();
                n = Math.max(n, n2);
            }
            this.opz = n + 1;
        }
        if ((n = cdi2.cbi() & Integer.MAX_VALUE) == 0) {
            n = this.opz++;
        }
        if (hashSet.contains(n)) {
            n = this.opz++;
            while (hashSet.contains(n)) {
                ++n;
            }
        }
        cdi2.ami(Integer.MIN_VALUE | n);
        if (n >= this.opz) {
            this.opz = n + 1;
        }
    }

    private HashSet wwb() {
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (cem cem2 : this.oie.fqr().values()) {
            int n;
            if (!(cem2.frw() instanceof cdi) || (n = ((cdi)cem2.frw()).cbi() & Integer.MAX_VALUE) == 0) continue;
            hashSet.add(n);
        }
        return hashSet;
    }

    private void aaa(fws fws2) {
        assert (this.Initialized);
        if (fws2.ili == null) {
            nhv.aav(5, "SFInventoryServer", "handleRemoveItemMessage() ItemGUID is null.");
            return;
        }
        if (fws2.ord == null) {
            nhv.aav(5, "SFInventoryServer", "handleRemoveItemMessage() ItemLockID is null.");
            return;
        }
        boolean bl = true;
        SFGUID sFGUID = fws2.ili;
        ceh ceh2 = this.ary(sFGUID);
        if (ceh2 == null) {
            nhv.aav(5, "SFInventoryServer", "handleRemoveItemMessage() Item " + String.valueOf(sFGUID) + " was not found.");
            bl = false;
        } else if (!(ceh2 instanceof cdi)) {
            nhv.aav(5, "SFInventoryServer", "handleRemoveItemMessage() Item " + String.valueOf(sFGUID) + " is not an inventoryitem but: " + ceh2.getClass().getName());
            bl = false;
        } else if (!this.oig.aab(sFGUID, fws2.ord)) {
            nhv.aav(5, "SFInventoryServer", "handleRemoveItemMessage() ItemLock for item " + String.valueOf(sFGUID) + " is invalid.");
            bl = false;
        }
        if (!bl) {
            this.aaa(fws2.aej(), 2, false, fws2.hqo());
            return;
        }
        boolean bl2 = false;
        if (ceh2 instanceof cdi) {
            cdi cdi2 = (cdi)ceh2;
            if (fws2.aiki) {
                this.abo(cdi2);
            }
            this.oqb = fws2.yzp && SFInventoryConstants.bbu(this.fmf());
            this.cnlg = fws2.cqut;
            bl2 = fws2.aikj ? this.aaa(cdi2, fws2.aikh, true, fws2.aej(), fws2.hqo()) : this.aad(cdi2, fws2.aikh, true);
            if (fws2.aiki && !bl2) {
                this.ate(cdi2.getGUID());
            }
            this.oqb = false;
            this.cnlg = false;
        } else {
            nhv.aav(5, "SFInventoryServer", "handleRemoveItemMessage() Item has unknown type: " + ceh2.getClass().getName());
            bl2 = false;
        }
        this.aaa(fws2.aej(), 2, bl2, fws2.hqo());
    }

    private void aab(fwz fwz2) {
        assert (this.Initialized);
        if (fwz2.ResourceType <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleResourceRemoveRequestMessage() ResourceType is invalid.");
            return;
        }
        if (fwz2.gjm <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleResourceRemoveRequestMessage() Quantity is invalid.");
            return;
        }
        boolean bl = true;
        cey cey2 = this.oih.aaa(fwz2.ResourceType, fwz2.gjm, SFInventoryConstants$ItemStateTypes.ITEM_DETACHED, false);
        if (cey2 == null) {
            bl = false;
        } else if (fwz2.ResourceType == SFResourceConstants.ukv) {
            var4_4 = ((cff)this.oif).bda(fwz2.gjm);
            if (var4_4 == 0) {
                nhv.aav(5, "SFInventoryServer", "handleResourceRemoveRequest() could not decrease wallet gold!");
                return;
            }
        } else {
            assert (cey2.byd() > 0);
            assert (cey2.fqw() != null);
            var4_4 = cey2.byd();
            cej[] cejArray = cey2.fqw();
            int n = cejArray.length;
            for (int i = 0; i < n; ++i) {
                cdi cdi2 = this.ase(cejArray[i].GUID);
                if (var4_4 > cejArray[i].gjm) {
                    this.aai(cdi2, cejArray[i].gjm);
                    var4_4 -= cejArray[i].gjm;
                    continue;
                }
                this.aai(cdi2, var4_4);
                var4_4 -= var4_4;
            }
            assert (var4_4 == 0);
        }
        fxa fxa2 = (fxa)this.MessageDelegator.aap(7982, this.GUID, fwz2.aej());
        this.MessageDelegator.aab(fwz2, fxa2);
        fxa2.aikt = bl;
        fxa2.ResourceType = fwz2.ResourceType;
        fxa2.gjm = fwz2.gjm;
        this.MessageDelegator.abd(fxa2);
    }

    protected final boolean aae(cdi cdi2, boolean bl) {
        return this.aaa(cdi2, bl, false, null, -1);
    }

    protected final boolean aad(cdi cdi2, boolean bl, boolean bl2) {
        return this.aaa(cdi2, bl, bl2, null, -1);
    }

    protected final boolean aaa(cdi cdi2, boolean bl, boolean bl2, SFGUID sFGUID, int n) {
        cem cem2;
        boolean bl3;
        assert (this.Initialized);
        assert (cdi2 != null);
        if (cdi2.dpb()) {
            bl3 = this.aaa(cdi2, false, bl2);
            if (!bl3) {
                nhv.aav(5, "SFInventoryServer", "removeInventoryItem() Failed to detach item " + String.valueOf(cdi2.getGUID()) + " before removing it.");
                return false;
            }
        } else if (cdi2.fny() && !(bl3 = this.aac(cdi2, false, bl2))) {
            nhv.aav(5, "SFInventoryServer", "removeInventoryItem() Failed to withdraw item " + String.valueOf(cdi2.getGUID()) + " before removing it.");
            return false;
        }
        if ((cem2 = this.oie.atn(cdi2.getGUID())) == null) {
            nhv.aav(5, "SFInventoryServer", "removeInventoryItem() ItemNode for item " + String.valueOf(cdi2.getGUID()) + " was not found.");
            return false;
        }
        ceo ceo2 = this.aag(cdi2, bl);
        this.aaf(cdi2, bl);
        if (sFGUID != null) {
            fwt fwt2 = (fwt)this.MessageDelegator.aap(7941, this.GUID, sFGUID);
            fwt2.nhn = n;
            fwt2.aikk = ceo2;
            this.MessageDelegator.abd(fwt2);
        }
        return true;
    }

    private void aaf(cdi cdi2, boolean bl) {
        boolean bl2 = this.oie.ato(cdi2.getGUID());
        if (!bl2) {
            nhv.aav(5, "SFInventoryServer", "performItemRemoval() Item " + String.valueOf(cdi2.getGUID()) + " could not be removed.");
            return;
        }
        cdi2.fod();
        if (SFInventoryConstants.bbw(this.fmf())) {
            this.asx(cdi2.getGUID());
        }
        if (cdi2.fno() != null) {
            this.abq(cdi2.getGUID(), cdi2.fno());
            this.MessageDelegator.bel(cdi2.fno());
            cdi2.asn(null);
        }
        if (SFInventoryConstants.bbr(this.fmf())) {
            ((cdu)this.oid).aag(cdi2.fnr());
        }
        if (this.oqb) {
            ((cux)this.oid).bes().aab(cdi2);
        } else if (bl) {
            this.asc(cdi2.getGUID());
        }
    }

    public final boolean aac(cdi cdi2, cdi cdi3) {
        if (cdi2 == null || cdi3 == null || cdi2 == cdi3 || !cdi2.fnx() || !cdi3.fnx()) {
            return false;
        }
        if (!this.arx(cdi2.getGUID()) || !this.arx(cdi3.getGUID())) {
            return false;
        }
        cem cem2 = cdi2.fqo();
        cem cem3 = cdi3.fqo();
        if (cem2 == null || cem3 == null || cem2.fru() == null || cem3.equals(cem2.fru())) {
            return false;
        }
        for (cem cem4 = cem3; cem4 != null; cem4 = cem4.fru()) {
            if (!cem4.equals(cem2)) continue;
            return false;
        }
        if (!this.oig.aso(cdi2.getGUID()) || !this.oig.aso(cdi3.getGUID())) {
            return false;
        }
        this.aab(cdi2, cem3);
        return true;
    }

    protected final void aab(cdi cdi2, cem cem2) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.fqo() != null);
        assert (cdi2.fqo().fru() != null);
        assert (this.arx(cdi2.getGUID()));
        assert (cem2 != null);
        assert (!cem2.equals(cdi2.fqo().fru()));
        cem cem3 = cdi2.fqo().fru();
        cem3.aam(cdi2.fqo());
        cem2.aaj(cdi2.fqo());
        if (cem3.frw().fly()) {
            cdi2.ati(cem3.frw().getGUID());
        }
        if (SFInventoryConstants.bbw(this.fmf())) {
            this.aad(cdi2.getGUID(), cdi2.cbp(), cdi2.fqp());
        }
    }

    protected final void abk(cdi cdi2) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (this.arx(cdi2.getGUID()));
        cem cem2 = cdi2.fqo().fru();
        if (cem2 == null) {
            return;
        }
        cem2.aam(cdi2.fqo());
        if (cdi2.fqp() != null) {
            cem cem3 = this.oie.atn(cdi2.fqp());
            if (cem3 == null) {
                this.oie.fri().aaj(cdi2.fqo());
            } else {
                assert (cem3.frw().fly());
                cem3.aaj(cdi2.fqo());
            }
            cdi2.ati(null);
        } else {
            this.oie.fri().aaj(cdi2.fqo());
        }
        if (SFInventoryConstants.bbw(this.fmf())) {
            this.aad(cdi2.getGUID(), cdi2.cbp(), cem2.frw().getGUID());
        }
    }

    public final void abl(cdi cdi2) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.fqo() != null);
        assert (cdi2.fqo().fru() != null);
        assert (this.arx(cdi2.getGUID()));
        cem cem2 = this.oie.fri();
        if (cdi2.fqo().fru().equals(cem2)) {
            nhv.aav(5, "SFInventoryServer", "moveItemToRootContainer() Item is already in the root container.");
            nhv.aav(5, "SFInventoryServer", "moveItemToRootContainer() " + String.valueOf(cdi2));
            return;
        }
        cem cem3 = cdi2.fqo().fru();
        cem3.aam(cdi2.fqo());
        cem2.aaj(cdi2.fqo());
        cdi2.ati(null);
        if (SFInventoryConstants.bbw(this.fmf())) {
            this.aad(cdi2.getGUID(), cdi2.cbp(), cem3.frw().getGUID());
        }
    }

    public final boolean aaa(ceo ceo2, SFGUID sFGUID, boolean bl) {
        if (ceo2 == null) {
            nhv.aav(5, "SFInventoryServer", "addItemTree() ItemWrapper is null.");
            return false;
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryServer", "addItemTree() ContainerItemGUID is null.");
            return false;
        }
        cem cem2 = this.oie.atn(sFGUID);
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryServer", "addItemTree() ContainerItem " + String.valueOf(sFGUID) + " was not found.");
            return false;
        }
        return this.aaa(ceo2, cem2, bl);
    }

    public final void aac(ceo[] ceoArray) {
        assert (!this.Initialized);
        if (ceoArray == null) {
            nhv.aav(5, "SFInventoryServer", "addItemTreeForVerification() ItemWrappers array is null.");
            return;
        }
        cem cem2 = this.oie.fri();
        int n = ceoArray.length;
        for (int i = 0; i < n; ++i) {
            boolean bl = this.aaa(ceoArray[i], cem2);
            if (bl) continue;
            nhv.aav(5, "SFInventoryServer", "addItemTreeForVerification() ItemTree for item " + String.valueOf(ceoArray[i].orf.getGUID()) + " could not be added.");
        }
    }

    public final ceo[] alk(boolean bl) {
        Object object2;
        assert (this.Initialized);
        cem cem2 = this.oie.fri();
        if (!cem2.frx()) {
            return new ceo[0];
        }
        ArrayList arrayList = ner.rzj();
        for (Object object2 : cem2.frv()) {
            if (((cem)object2).frw() instanceof cco) continue;
            if (((cem)object2).frw() instanceof cdi) {
                cdi cdi2 = (cdi)((cem)object2).frw();
                if (this.oig.aaw(cdi2.getGUID(), false) || SFResourceConstants.bup(cdi2.getResourceType())) continue;
                arrayList.add(cdi2);
                continue;
            }
            nhv.aav(5, "SFInventoryServer", "removeAllInventoryItems() Item " + String.valueOf(((cem)object2).frw().getGUID()) + " is not an inventoryitem: " + String.valueOf(((cem)object2).frw()));
        }
        ceo[] ceoArray = new ceo[arrayList.size()];
        object2 = null;
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            cdi cdi3 = (cdi)arrayList.get(i);
            cem cem3 = cdi3.fqo();
            if (cdi3.fnx() && cem3.frx()) {
                var10_11 = new ccp();
                ((ccp)var10_11).orf = cdi3;
                ceoArray[i] = var10_11;
                if (object2 == null) {
                    object2 = ner.rzj();
                } else {
                    object2.clear();
                }
                this.aaa(cem3, (List)object2, false);
                ((ccp)var10_11).ogr = new ceo[object2.size()];
                object2.toArray(((ccp)var10_11).ogr);
            } else {
                var10_11 = new ceo();
                var10_11.orf = cdi3;
                ceoArray[i] = var10_11;
            }
            this.aae(cdi3, bl);
        }
        return ceoArray;
    }

    public final List fqg() {
        assert (this.Initialized);
        cem cem2 = this.oie.fri();
        if (!cem2.frx()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        List list = cem2.frv();
        for (cem cem3 : list) {
            if (cem3.frw() instanceof cdi) {
                cdi cdi2 = (cdi)cem3.frw();
                if (this.oig.aaw(cdi2.getGUID(), false) || SFResourceConstants.bup(cdi2.getResourceType())) continue;
                arrayList.add(cdi2);
                continue;
            }
            nhv.aav(5, "SFInventoryServer", "removeAllInventoryItems() Item " + String.valueOf(cem3.frw().getGUID()) + " is not an inventoryitem: " + String.valueOf(cem3.frw()));
        }
        return arrayList;
    }

    public final ceo[] fqh() {
        return this.aai(false, false);
    }

    public final ceo[] fqi() {
        return this.aai(false, true);
    }

    public final ceo[] abm(cdi cdi2) {
        ArrayList arrayList = ner.rzj();
        if (!this.oig.aaw(cdi2.getGUID(), false) && !SFResourceConstants.bup(cdi2.getResourceType())) {
            arrayList.add(cdi2);
        }
        ceo[] ceoArray = new ceo[arrayList.size()];
        ArrayList arrayList2 = null;
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            cdi cdi3 = (cdi)arrayList.get(i);
            cem cem2 = cdi3.fqo();
            if (cdi3.fnx() && cem2.frx()) {
                var9_9 = new ccp();
                ((ccp)var9_9).orf = cdi3;
                ceoArray[i] = var9_9;
                if (arrayList2 == null) {
                    arrayList2 = ner.rzj();
                } else {
                    arrayList2.clear();
                }
                this.aaa(cem2, arrayList2, false);
                ((ccp)var9_9).ogr = new ceo[arrayList2.size()];
                arrayList2.toArray(((ccp)var9_9).ogr);
            } else {
                var9_9 = new ceo();
                var9_9.orf = cdi2;
                ceoArray[i] = var9_9;
            }
            this.aae(cdi2, false);
        }
        return ceoArray;
    }

    public final ceo[] ahl(float f) {
        Object object;
        int n;
        cem cem2 = this.oie.fri();
        if (!cem2.frx()) {
            return new ceo[0];
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        this.aaa(arrayList, cem2, f);
        int n2 = arrayList.size();
        List<Object> list = new ArrayList();
        int n3 = 0;
        ceo[] ceoArray = arrayList.iterator();
        while (ceoArray.hasNext() && n3 < n2 / 2) {
            cdi cdi2 = (cdi)ceoArray.next();
            if (cdi2.fnz()) {
                n = cdi2.byd();
                if (n > 10) {
                    int n4 = niu.six().ajx(n / 3, n / 2);
                    if (n4 >= 1) {
                        object = this.aah(cdi2, n4);
                        ((ceh)object).ath(this.MessageDelegator.kbu());
                        list.add(object);
                    }
                } else {
                    list.add(cdi2);
                }
                ceoArray.remove();
                continue;
            }
            if (niu.six().agu(0.1f)) {
                ceoArray.remove();
                continue;
            }
            ++n3;
        }
        list = this.acf(list);
        arrayList.addAll(list);
        ceoArray = new ceo[arrayList.size()];
        n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            cdi cdi3 = (cdi)arrayList.get(i);
            object = new ceo();
            ((ceo)object).orf = cdi3;
            ceoArray[i] = object;
            this.aae(cdi3, false);
        }
        return ceoArray;
    }

    private List acf(List list) {
        HashMap<Integer, cdi> hashMap = new HashMap<Integer, cdi>();
        HashMap<Integer, cdi> hashMap2 = new HashMap<Integer, cdi>();
        if (list.isEmpty()) {
            return new ArrayList();
        }
        Object object = list.iterator();
        while (object.hasNext()) {
            cdi cdi2;
            cdi cdi3 = (cdi)object.next();
            boolean bl = cdi3.wvv();
            if (bl) {
                cdi2 = (cdi)hashMap2.get(cdi3.getResourceType());
                if (cdi2 == null) {
                    hashMap2.put(cdi3.getResourceType(), cdi3);
                    object.remove();
                    continue;
                }
                if (!this.aaa(cdi3, cdi2, true)) continue;
                object.remove();
                continue;
            }
            cdi2 = (cdi)hashMap.get(cdi3.getResourceType());
            if (cdi2 == null) {
                hashMap.put(cdi3.getResourceType(), cdi3);
                object.remove();
                continue;
            }
            if (!this.aaa(cdi3, cdi2, true)) continue;
            object.remove();
        }
        object = new ArrayList(hashMap.values());
        object.addAll(hashMap2.values());
        return object;
    }

    private final void aaa(List list, cem cem2, float f) {
        List list2 = cem2.frv();
        for (cem cem3 : list2) {
            if (!(cem3.frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)cem3.frw();
            SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
            String string = cdi2.adm(4100);
            if (string != null) {
                sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(string.toUpperCase());
            }
            if (this.oig.aaw(cdi2.getGUID(), false) || sFAttributeTypes$DropTypes.equals((Object)SFAttributeTypes$DropTypes.NO_DROP_NO_TRADE) || sFAttributeTypes$DropTypes.equals((Object)SFAttributeTypes$DropTypes.NO_DROP_ON_DEATH) || SFResourceConstants.bup(cdi2.getResourceType())) continue;
            if (cdi2.fnx() && cem3.frx()) {
                this.aaa(list, cem3, f);
                continue;
            }
            list.add(cdi2);
        }
    }

    public final ceo[] fqj() {
        List list = this.bwq(false);
        list = this.acf(list);
        ceo[] ceoArray = new ceo[list.size()];
        ArrayList arrayList = null;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            cdi cdi2 = (cdi)list.get(i);
            cem cem2 = cdi2.fqo();
            if (cdi2.fnx() && cem2.frx()) {
                var8_8 = new ccp();
                ((ccp)var8_8).orf = cdi2;
                ceoArray[i] = var8_8;
                if (arrayList == null) {
                    arrayList = ner.rzj();
                } else {
                    arrayList.clear();
                }
                this.aaa(cem2, arrayList, false, false);
                ((ccp)var8_8).ogr = new ceo[arrayList.size()];
                arrayList.toArray(((ccp)var8_8).ogr);
            } else {
                var8_8 = new ceo();
                var8_8.orf = cdi2;
                ceoArray[i] = var8_8;
            }
            this.aae(cdi2, false);
        }
        return ceoArray;
    }

    public final int wwc() {
        return this.ain(this.bwq(true));
    }

    public final int eyp(int n) {
        if (n <= 0) {
            return 0;
        }
        List list = this.bwq(true);
        if (this.ain(list) < n) {
            return 0;
        }
        int n2 = n;
        for (cdi cdi2 : list) {
            if (n2 <= 0) break;
            int n3 = cdi2.byd();
            if (n3 <= n2) {
                if (!this.abh(cdi2)) continue;
                n2 -= n3;
                continue;
            }
            if (!this.abk(cdi2.getGUID(), n2)) continue;
            n2 = 0;
        }
        return n - n2;
    }

    private int ain(List list) {
        long l = 0L;
        for (cdi cdi2 : list) {
            l += (long)cdi2.byd();
        }
        return l > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l;
    }

    private List bwq(boolean bl) {
        ArrayList arrayList = new ArrayList();
        this.aab(this.oie.fri(), arrayList, bl);
        return arrayList;
    }

    private void aab(cem cem2, List list, boolean bl) {
        if (!cem2.frx()) {
            return;
        }
        for (cem cem3 : cem2.frv()) {
            cdi cdi2;
            if (!(cem3.frw() instanceof cdi) || this.oig.aaw((cdi2 = (cdi)cem3.frw()).getGUID(), false)) continue;
            if (cdi2.getResourceType() == SFResourceConstants.ukv) {
                if (bl && !this.oig.aso(cdi2.getGUID())) continue;
                list.add(cdi2);
                continue;
            }
            if (!cdi2.fnx() || !cem3.frx()) continue;
            this.aab(cem3, list, bl);
        }
    }

    public int bcm(int n) {
        return this.bcn(n).size();
    }

    public List bcn(int n) {
        cem cem2 = this.oie.fri();
        if (!cem2.frx()) {
            return Collections.emptyList();
        }
        return this.aaa(cem2, n);
    }

    public final ceo[] bco(int n) {
        cem cem2 = this.oie.fri();
        if (!cem2.frx()) {
            return new ceo[0];
        }
        List list = this.aaa(cem2, n);
        ceo[] ceoArray = new ceo[list.size()];
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            cdi cdi2 = (cdi)list.get(i);
            ceo ceo2 = new ceo();
            ceo2.orf = cdi2;
            ceoArray[i] = ceo2;
            this.aae(cdi2, false);
        }
        return ceoArray;
    }

    private List aaa(cem cem2, int n) {
        ArrayList<cdi> arrayList = new ArrayList<cdi>();
        List list = cem2.frv();
        for (cem cem3 : list) {
            cdi cdi2;
            if (!(cem3.frw() instanceof cdi) || this.oig.aaw((cdi2 = (cdi)cem3.frw()).getGUID(), false)) continue;
            if (ResourceTree.adz(cdi2.getResourceType(), n)) {
                arrayList.add(cdi2);
                continue;
            }
            if (!cdi2.fnx() || !cem3.frx()) continue;
            arrayList.addAll(this.aaa(cem3, n));
        }
        return arrayList;
    }

    public final int eyq(int n) {
        if (n <= 0) {
            return 0;
        }
        int n2 = 0;
        List list = this.aac(this.oie.fri(), n);
        int n3 = list.size();
        for (int i = 0; i < n3; ++i) {
            n2 += ((cdi)list.get(i)).byd();
        }
        return n2;
    }

    public final int eyr(int n) {
        if (n <= 0) {
            return 0;
        }
        int n2 = 0;
        List list = this.aaa(this.oie.fri(), n, false);
        int n3 = list.size();
        for (int i = 0; i < n3; ++i) {
            n2 += ((cdi)list.get(i)).byd();
        }
        return n2;
    }

    public final int eys(int n) {
        if (n <= 0) {
            return 0;
        }
        int n2 = this.aab(this.oie.fri(), n);
        cem cem2 = this.oie.frh();
        if (cem2 != null && cem2 != this.oie.fri()) {
            n2 += this.aab(cem2, n);
        }
        return n2;
    }

    private int aab(cem cem2, int n) {
        int n2 = 0;
        if (cem2 == null || !cem2.frx()) {
            return n2;
        }
        for (cem cem3 : cem2.frv()) {
            if (!(cem3.frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)cem3.frw();
            if (ResourceTree.adz(cdi2.getResourceType(), n)) {
                n2 += cdi2.byd();
                continue;
            }
            if (!cdi2.fnx() || !cem3.frx()) continue;
            n2 += this.aab(cem3, n);
        }
        return n2;
    }

    public final boolean ani(int n, int n2) {
        int n3;
        if (n <= 0 || n2 <= 0) {
            return false;
        }
        List list = this.aac(this.oie.fri(), n);
        int n4 = 0;
        int n5 = list.size();
        for (n3 = 0; n3 < n5; ++n3) {
            n4 += ((cdi)list.get(n3)).byd();
        }
        if (n4 < n2) {
            return false;
        }
        n3 = n2;
        int n6 = list.size();
        for (n5 = 0; n5 < n6 && n3 > 0; ++n5) {
            cdi cdi2 = (cdi)list.get(n5);
            int n7 = Math.min(n3, cdi2.byd());
            if (n7 <= 0) continue;
            if (!this.abk(cdi2.getGUID(), n7)) {
                nhv.aav(5, "SFInventoryServer", "spendItemsOfResourceType() could not decrease item " + String.valueOf(cdi2.getGUID()) + " - " + (n2 - n3) + " of " + n2 + " already taken.");
                return false;
            }
            n3 -= n7;
        }
        return n3 == 0;
    }

    public final boolean aad(int[] nArray, int[] nArray2) {
        int n;
        if (nArray == null || nArray2 == null || nArray.length != nArray2.length) {
            return false;
        }
        for (n = 0; n < nArray.length; ++n) {
            if (nArray[n] <= 0 || nArray2[n] <= 0 || this.eyq(nArray[n]) >= nArray2[n]) continue;
            return false;
        }
        for (n = 0; n < nArray.length; ++n) {
            if (nArray[n] <= 0 || nArray2[n] <= 0 || this.ani(nArray[n], nArray2[n])) continue;
            nhv.aav(5, "SFInventoryServer", "spendItemsOfResourceTypes() resource " + nArray[n] + " could not be spent after passing the count check.");
            return false;
        }
        return true;
    }

    private List aac(cem cem2, int n) {
        return this.aaa(cem2, n, true);
    }

    private List aaa(cem cem2, int n, boolean bl) {
        ArrayList<cdi> arrayList = new ArrayList<cdi>();
        if (cem2 == null || !cem2.frx()) {
            return arrayList;
        }
        for (cem cem3 : cem2.frv()) {
            if (!(cem3.frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)cem3.frw();
            if (bl && this.oig.aaw(cdi2.getGUID(), false)) continue;
            if (cdi2.getResourceType() == n) {
                arrayList.add(cdi2);
                continue;
            }
            if (!cdi2.fnx() || !cem3.frx()) continue;
            arrayList.addAll(this.aaa(cem3, n, bl));
        }
        return arrayList;
    }

    private void aaa(List list, cdi cdi2, cem cem2) {
        if (cdi2.fnx() && cem2.frx()) {
            List list2 = cem2.frv();
            for (cem cem3 : list2) {
                cdi cdi3;
                if (!(cem3.frw() instanceof cdi) || this.oig.aaw((cdi3 = (cdi)cem3.frw()).getGUID(), false)) continue;
                if (cdi3.getResourceType() == SFResourceConstants.ukv) {
                    list.add(cdi3);
                    continue;
                }
                if (!cdi3.fnx() || !cem3.frx()) continue;
                this.aaa(list, cdi3, cem3);
            }
        }
    }

    public final ceo[] aai(boolean bl, boolean bl2) {
        Object object;
        Object object2;
        Object object3;
        int n;
        Object object42;
        cem cem2;
        assert (this.Initialized);
        aiq aiq2 = null;
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = null;
        if (this.oid instanceof cux) {
            aiq2 = ((cux)this.oid).bes();
            sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.valueByOrdinal(aiq2.axp().adj(9843));
        }
        if (!(cem2 = this.oie.fri()).frx()) {
            return new ceo[0];
        }
        ArrayList arrayList = ner.rzj();
        List list = cem2.frv();
        for (Object object42 : list) {
            if (((cem)object42).frw() instanceof cco) {
                if (!(((cem)object42).frw() instanceof cex) && !(((cem)object42).frw() instanceof cew) || !((cem)object42).frx()) continue;
                n = 1;
                if (aiq2 != null) {
                    n = adh.aab(aiq2.ayv(), aiq2.aqf(), SFDarkfallConstants$PvpFlag.getFlag(aiq2.ayu()), sFGamelogicInfo$TileRating) ? 1 : 0;
                }
                if (n == 0) continue;
                List list2 = ((cem)object42).frv();
                object3 = list2.iterator();
                while (object3.hasNext()) {
                    object2 = (cem)object3.next();
                    object = (cdi)((cem)object2).frw();
                    SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
                    String string = ((cdi)object).adm(4100);
                    if (string != null) {
                        sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(string.toUpperCase());
                    }
                    if (this.oig.aaw(((ceh)object).getGUID(), false) || sFAttributeTypes$DropTypes.equals((Object)SFAttributeTypes$DropTypes.NO_DROP_ON_EQUIP) || sFAttributeTypes$DropTypes.equals((Object)SFAttributeTypes$DropTypes.NO_DROP_NO_TRADE) || SFResourceConstants.bup(((cdi)object).getResourceType())) continue;
                    arrayList.add(object);
                }
                continue;
            }
            if (((cem)object42).frw() instanceof cdi) {
                boolean bl3;
                n = 1;
                boolean bl4 = false;
                if (aiq2 != null) {
                    n = adh.aaa(aiq2.ayv(), aiq2.aqf(), SFDarkfallConstants$PvpFlag.getFlag(aiq2.ayu()), sFGamelogicInfo$TileRating) ? 1 : 0;
                }
                Object object5 = object = (object2 = ((cdi)(object3 = (cdi)((cem)object42).frw())).adm(4100)) != null ? SFAttributeTypes$DropTypes.valueOf(((String)object2).toUpperCase()) : SFAttributeTypes$DropTypes.FULL_DROP;
                if (object2 != null && ((Enum)object).equals((Object)SFAttributeTypes$DropTypes.ALWAYS_DROP_IGNORING_RULES)) {
                    arrayList.add(object3);
                    continue;
                }
                if (n == 0) continue;
                boolean bl5 = bl3 = ((cdi)object3).acx(1360) != null;
                if (!bl3) {
                    boolean bl6 = bl3 = ((cdi)object3).acx(12592) != null;
                }
                if (this.oig.aaw(((ceh)object3).getGUID(), false) || bl4 && bl3 || SFResourceConstants.bup(((cdi)object3).getResourceType()) || ((Enum)object).equals((Object)SFAttributeTypes$DropTypes.NO_DROP_NO_TRADE) || !bl2 && !(this.oid instanceof ctn) && ((Enum)object).equals((Object)SFAttributeTypes$DropTypes.NO_DROP_ON_DEATH)) continue;
                arrayList.add(object3);
                continue;
            }
            nhv.aav(5, "SFInventoryServer", "removeAllInventoryItems() Item " + String.valueOf(((cem)object42).frw().getGUID()) + " is not an inventoryitem: " + String.valueOf(((cem)object42).frw()));
        }
        ceo[] ceoArray = new ceo[arrayList.size()];
        object42 = null;
        int n2 = arrayList.size();
        for (n = 0; n < n2; ++n) {
            object3 = (cdi)arrayList.get(n);
            object2 = ((ceh)object3).fqo();
            if (((cdi)object3).fnx() && ((cem)object2).frx()) {
                object = new ccp();
                ((ccp)object).orf = object3;
                ceoArray[n] = object;
                if (object42 == null) {
                    object42 = ner.rzj();
                } else {
                    object42.clear();
                }
                this.aaa((cem)object2, (List)object42, false, bl2);
                ((ccp)object).ogr = new ceo[object42.size()];
                object42.toArray(((ccp)object).ogr);
            } else {
                object = new ceo();
                ((ceo)object).orf = object3;
                ceoArray[n] = object;
            }
            this.aae((cdi)object3, bl);
        }
        return ceoArray;
    }

    private boolean aaa(ceo ceo2, cem cem2, boolean bl) {
        boolean bl2;
        assert (this.Initialized);
        assert (ceo2 != null);
        assert (ceo2.orf instanceof cdi);
        assert (cem2 != null);
        cdi cdi2 = (cdi)ceo2.orf;
        if (cdi2.fnn() == null) {
            njb njb2 = (njb)ResourceTree.dxj(cdi2.getResourceType());
            cdi2.aac(njb2.fnn());
        }
        boolean bl3 = false;
        if (bl) {
            cdi2.ami(0);
            if (cdi2.getGUID() != null && !cdi2.getGUID().equalsObjectSpace(this.GUID) && SFResourceConstants.bri(cdi2.getResourceType())) {
                cdi2.ath(this.MessageDelegator.kbu());
                this.abn(cdi2);
                bl3 = true;
            }
        }
        if (!(bl2 = this.aaa(cdi2, cem2, false))) {
            if (bl3) {
                this.MessageDelegator.aoi(cdi2.getGUID());
            }
            return false;
        }
        if (ceo2 instanceof ccp) {
            ceo[] ceoArray = ((ccp)ceo2).ogr;
            int n = ceoArray.length;
            for (int i = 0; i < n; ++i) {
                boolean bl4 = this.aaa(ceoArray[i], cdi2.fqo(), bl);
                if (bl4) continue;
                return false;
            }
        }
        return true;
    }

    private void abn(cdi cdi2) {
        if (cdi2 == null || cdi2.getGUID() == null) {
            return;
        }
        SFPhysicalObject sFPhysicalObject = oqe.aas(cdi2.getResourceType(), true);
        if (sFPhysicalObject == null) {
            return;
        }
        sFPhysicalObject.setGUID(cdi2.getGUID());
        List list = cdi2.fof();
        if (list != null) {
            Map map2 = sFPhysicalObject.gvx().anq();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                afm afm2 = (afm)list.get(i);
                if (afm2 == null || afm2.getType() == 1104) continue;
                afm afm3 = (afm)map2.get(afm2.getType());
                if (afm3 != null) {
                    afm3.aae(afm2.anl());
                    continue;
                }
                afm afm4 = afm2.anj();
                if (afm4 == null) continue;
                sFPhysicalObject.gvx().aab(afm4);
            }
        }
        if (cdi2.byd() > 1) {
            sFPhysicalObject.bho(cdi2.byd());
            sFPhysicalObject.gwj();
        }
        this.MessageDelegator.aaa(sFPhysicalObject);
    }

    private final boolean aaa(ceo ceo2, cem cem2) {
        assert (!this.Initialized);
        assert (ceo2 != null);
        assert (cem2 != null);
        cdi cdi2 = (cdi)ceo2.orf;
        boolean bl = this.aaa((ceh)cdi2, cem2);
        if (!bl) {
            nhv.aav(5, "SFInventoryServer", "addItemTreeForVerification() Item " + String.valueOf(cdi2.getGUID()) + " could not be added.");
            return false;
        }
        if (ceo2 instanceof ccp) {
            ceo[] ceoArray = ((ccp)ceo2).ogr;
            int n = ceoArray.length;
            for (int i = 0; i < n; ++i) {
                boolean bl2 = this.aaa(ceoArray[i], cdi2.fqo());
                if (bl2) continue;
                nhv.aav(5, "SFInventoryServer", "addItemTreeForVerification() ItemTree for childItem " + i + " could not be added.");
                return false;
            }
        }
        return true;
    }

    private final void aaa(fwg fwg2) {
        int n;
        assert (this.Initialized);
        boolean bl = true;
        ceo[] ceoArray = fwg2.yzv;
        if (fwg2.gpb == null) {
            nhv.aav(5, "SFInventoryServer", "handleItemTreeTransferMessage() ContainerItemGUID is null.");
            bl = false;
        } else if (fwg2.yzv == null || fwg2.yzv.length == 0) {
            nhv.aav(5, "SFInventoryServer", "handleItemTreeTransferMessage() ItemWrappers array is null or empty.");
            bl = false;
        } else if (!this.arx(fwg2.gpb)) {
            if (fwg2.gpb.equals(this.oid.getGUID())) {
                fwg2.gpb = this.oie.fri().frw().getGUID();
                if (!this.arx(fwg2.gpb)) {
                    nhv.aav(5, "SFInventoryServer", "handleItemTreeTransferMessage() ContainerItem " + String.valueOf(fwg2.gpb) + " was not found.");
                    bl = false;
                }
            } else {
                nhv.aav(5, "SFInventoryServer", "handleItemTreeTransferMessage() ContainerItem " + String.valueOf(fwg2.gpb) + " was not found.");
                bl = false;
            }
        } else {
            n = ceoArray.length;
            for (int i = 0; i < n; ++i) {
                if (ceoArray[i] == null) {
                    nhv.aav(5, "SFInventoryServer", "handleItemTreeTransferMessage() ItemWrappers " + i + " is null.");
                    bl = false;
                    continue;
                }
                if (ceoArray[i].dwj()) continue;
                nhv.aav(5, "SFInventoryServer", "handleItemTreeTransferMessage() ItemWrapper " + i + " is invalid.");
                bl = false;
            }
        }
        if (!bl) {
            this.aaa(fwg2.aej(), 1, false, fwg2.hqo());
            return;
        }
        cem cem2 = this.oie.atn(fwg2.gpb);
        assert (cem2 != null);
        n = cem2.frw() instanceof cew;
        boolean bl2 = cem2.frw() instanceof ccu || cem2.frw() instanceof cex;
        int n2 = ceoArray.length;
        for (int i = 0; i < n2; ++i) {
            boolean bl3;
            boolean bl4;
            cdx cdx2;
            cdi cdi2 = (cdi)ceoArray[i].orf;
            boolean bl5 = this.aaa(ceoArray[i], cem2, true);
            if (!bl5) {
                nhv.aav(5, "SFInventoryServer", "handleItemTreeTransferMessage() Item " + String.valueOf(cdi2.getGUID()) + " could not be added.");
                this.aaa(fwg2.aej(), 1, false, fwg2.hqo());
                return;
            }
            if (SFResourceConstants.bqy(cdi2.getResourceType()) && this instanceof cdx && (cdx2 = (cdx)this).fpg() == null && !(bl4 = this.aaa(cdi2, ceoArray[i].ork, true, false))) {
                nhv.aav(5, "SFInventoryServer", "handleItemTreeTransferMessage() Item " + String.valueOf(cdi2.getGUID()) + " could not be attached.");
                this.abl(cdi2);
            }
            if (n != 0) {
                boolean bl6 = this.aaa(cdi2, ceoArray[i].ork, false, false);
                if (bl6) continue;
                nhv.aav(5, "SFInventoryServer", "handleItemTreeTransferMessage() Item " + String.valueOf(cdi2.getGUID()) + " could not be attached.");
                this.abl(cdi2);
                continue;
            }
            if (!bl2 || (bl3 = this.aab(cdi2, ceoArray[i].ork, false, false))) continue;
            nhv.aav(5, "SFInventoryServer", "handleItemTreeTransferMessage() Item " + String.valueOf(cdi2.getGUID()) + " could not be deposited.");
            this.abl(cdi2);
        }
        this.aaa(fwg2.aej(), 1, true, fwg2.hqo());
    }

    private final void aaa(cem cem2, List list, boolean bl) {
        this.aaa(cem2, list, bl, false);
    }

    private final void aaa(cem cem2, List list, boolean bl, boolean bl2) {
        this.aaa(cem2, list, bl, bl2, false);
    }

    private final void aaa(cem cem2, List list, boolean bl, boolean bl2, boolean bl3) {
        assert (cem2 != null);
        assert (list != null);
        ArrayList arrayList = null;
        while (cem2.frx()) {
            cem cem3 = (cem)cem2.frv().get(0);
            if (!(cem3.frw() instanceof cdi)) {
                nhv.aav(5, "SFInventoryServer", "removeChildItems() Unhandled itembase found: " + String.valueOf(cem3.frw()));
                assert (false);
                continue;
            }
            cdi cdi2 = (cdi)cem3.frw();
            if (cdi2.abj(bl2, bl3)) {
                this.abl(cdi2);
                continue;
            }
            if (cdi2.fnx()) {
                var9_9 = new ccp();
                var9_9.orf = cem3.frw();
                if (arrayList == null) {
                    arrayList = ner.rzj();
                } else {
                    arrayList.clear();
                }
                this.aaa(cem3, arrayList, bl, bl2, bl3);
                var9_9.ogr = new ceo[arrayList.size()];
                arrayList.toArray(var9_9.ogr);
                list.add(var9_9);
            } else {
                var9_9 = new ceo();
                var9_9.orf = cem3.frw();
                list.add(var9_9);
            }
            assert (!cdi2.dpb());
            assert (!cdi2.fny());
            assert (!cdi2.foa());
            this.aaf(cdi2, bl);
        }
    }

    private boolean wwd() {
        return this.oid != null && cec.eyt(this.oid.getResourceType());
    }

    public static boolean eyt(int n) {
        return n > 0 && (n == SFResourceConstants.utj || SFGamelogicInfo.sby().adz(n, SFResourceConstants.uxj) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.uzo));
    }

    private ceo aag(cdi cdi2, boolean bl) {
        assert (this.Initialized);
        assert (cdi2 != null);
        if (cdi2.fnx() && cdi2.fqo().frx()) {
            ccp ccp2 = new ccp();
            ccp2.orf = cdi2;
            ArrayList arrayList = ner.rzj();
            this.aaa(cdi2.fqo(), arrayList, bl, this.wwd(), this.cnlg);
            ccp2.ogr = new ceo[arrayList.size()];
            arrayList.toArray(ccp2.ogr);
            return ccp2;
        }
        ceo ceo2 = new ceo();
        ceo2.orf = cdi2;
        return ceo2;
    }

    public final SFGUID atd(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (sFGUID != null);
        return (SFGUID)this.oqa.get(sFGUID);
    }

    public final SFGUID ate(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (sFGUID != null);
        SFGUID sFGUID2 = (SFGUID)this.oqa.remove(sFGUID);
        if (sFGUID2 == null) {
            return null;
        }
        return sFGUID2;
    }

    protected final SFGUID abo(cdi cdi2) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.cbp() != null);
        if (cdi2.fqp() != null) {
            return this.aab(cdi2, cdi2.fqp());
        }
        return this.aab(cdi2, cdi2.cbp());
    }

    protected final SFGUID aab(cdi cdi2, SFGUID sFGUID) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (sFGUID != null);
        ceh ceh2 = this.oie.atm(sFGUID);
        if (ceh2 == null) {
            nhv.aav(5, "SFInventoryServer", "addRemovedItemMapping() Could not find containeritem " + String.valueOf(sFGUID));
            nhv.aav(5, "SFInventoryServer", "addRemovedItemMapping() Item: " + String.valueOf(cdi2));
            sFGUID = this.oie.fri().frw().getGUID();
        } else if (!ceh2.fly()) {
            nhv.aav(5, "SFInventoryServer", "addRemovedItemMapping() ContainerItem can't be a previous container.");
            nhv.aav(5, "SFInventoryServer", "addRemovedItemMapping() ContainerItem: " + String.valueOf(ceh2));
            nhv.aav(5, "SFInventoryServer", "addRemovedItemMapping() Item: " + String.valueOf(cdi2));
            sFGUID = this.oie.fri().frw().getGUID();
        }
        if (this.oqa.containsKey(cdi2.getGUID())) {
            nhv.aav(5, "SFInventoryServer", "addRemovedItemMapping() Mapping between " + String.valueOf(cdi2.getGUID()) + " and " + String.valueOf(sFGUID) + "already exists.");
            nhv.aav(5, "SFInventoryServer", "addRemovedItemMapping() Existing ContainerItemGUID=" + String.valueOf(this.oqa.get(cdi2.getGUID())));
            nhv.aav(5, "SFInventoryServer", "addRemovedItemMapping() " + String.valueOf(cdi2));
            return null;
        }
        this.oqa.put(cdi2.getGUID(), sFGUID);
        return sFGUID;
    }

    protected boolean aaa(cdi cdi2, int n, boolean bl, boolean bl2) {
        nhv.aav(5, "SFInventoryServer", "attachInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    protected boolean aaa(cdi cdi2, boolean bl, boolean bl2) {
        nhv.aav(5, "SFInventoryServer", "detachInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    protected boolean aab(cdi cdi2, int n, boolean bl, boolean bl2) {
        nhv.aav(5, "SFInventoryServer", "depositInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    protected boolean aac(cdi cdi2, boolean bl, boolean bl2) {
        nhv.aav(5, "SFInventoryServer", "withdrawInventoryItem() This method should not be called.");
        assert (false);
        return false;
    }

    private void aaa(fwh fwh2) {
        assert (this.Initialized);
        if (fwh2.aiiz == null) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() MergingItemGUID is null.");
            return;
        }
        if (fwh2.aija == null) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() MergingItemLockID is null.");
            return;
        }
        if (fwh2.ili == null) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() ItemGUID is null.");
            return;
        }
        if (fwh2.ord == null) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() ItemLockID is null.");
            return;
        }
        cdi cdi2 = this.ase(fwh2.aiiz);
        cdi cdi3 = this.ase(fwh2.ili);
        boolean bl = true;
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem " + String.valueOf(fwh2.aiiz) + " was not found.");
            bl = false;
        } else if (!cdi2.fnz()) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem " + String.valueOf(cdi3.getGUID()) + " is not stackable.");
            bl = false;
        } else if (cdi3 == null) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() Item " + String.valueOf(fwh2.ili) + " was not found.");
            bl = false;
        } else if (!cdi3.fnz()) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() Item " + String.valueOf(cdi3.getGUID()) + " is not stackable.");
            bl = false;
        } else if (cdi2.getResourceType() != cdi3.getResourceType()) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem.ResourceType='" + cdi2.getResourceName() + "' InvItem.ResourceType='" + cdi3.getResourceName() + "'");
            bl = false;
        } else if (cdi2.wvv() != cdi3.wvv()) {
            bl = false;
        } else if (cdi2.byd() <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemInternallyMessage() MergingItem has invalid quantity.");
            nhv.aav(5, "SFInventoryServer", "handleMergeItemInternallyMessage() " + String.valueOf(cdi2));
            bl = false;
        } else if (!this.oig.aab(fwh2.ili, fwh2.ord)) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() ItemLock " + String.valueOf(fwh2.ord) + " is invalid for item " + String.valueOf(fwh2.ili));
            bl = false;
        } else if (!this.oig.aab(fwh2.aiiz, fwh2.aija)) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() MergingItemLock " + String.valueOf(fwh2.aija) + " is invalid for item " + String.valueOf(fwh2.aiiz));
            bl = false;
        }
        if (!bl) {
            this.aaa(fwh2.aej(), 9, false, fwh2.hqo());
            return;
        }
        boolean bl2 = this.aaa(cdi2, cdi3, true);
        this.aaa(fwh2.aej(), 9, bl2, fwh2.hqo());
    }

    private void aaa(fwi fwi2) {
        assert (this.Initialized);
        if (fwi2.zdt == null) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem is null.");
            return;
        }
        if (fwi2.ili == null) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() ItemGUID is null.");
            return;
        }
        if (fwi2.ord == null) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() ItemLockID is null.");
            return;
        }
        cdi cdi2 = fwi2.zdt;
        cdi cdi3 = this.ase(fwi2.ili);
        boolean bl = true;
        if (cdi3 == null) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() Item " + String.valueOf(fwi2.ili) + " was not found.");
            bl = false;
        } else if (cdi2.wvv() != cdi3.wvv()) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() crafted and non-crafted stacks do not merge: " + String.valueOf(cdi2.getGUID()) + " onto " + String.valueOf(cdi3.getGUID()));
            bl = false;
        } else if (!cdi2.fnz()) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem " + String.valueOf(cdi3.getGUID()) + " is not stackable.");
            bl = false;
        } else if (!cdi3.fnz()) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() Item " + String.valueOf(cdi3.getGUID()) + " is not stackable.");
            bl = false;
        } else if (cdi2.getResourceType() != cdi3.getResourceType()) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem.ResourceType='" + cdi2.getResourceName() + "' InvItem.ResourceType='" + cdi3.getResourceName() + "'");
            bl = false;
        } else if (cdi2.byd() <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() MergingItem has invalid quantity.");
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() " + String.valueOf(cdi2));
            bl = false;
        } else if (!this.oig.aab(fwi2.ili, fwi2.ord)) {
            nhv.aav(5, "SFInventoryServer", "handleMergeItemMessage() ItemLock " + String.valueOf(fwi2.ord) + " is invalid for item " + String.valueOf(fwi2.ili));
            bl = false;
        }
        if (!bl) {
            this.aaa(fwi2.aej(), 9, false, fwi2.hqo());
            return;
        }
        boolean bl2 = this.aaa(cdi2, cdi3, false);
        this.aaa(fwi2.aej(), 9, bl2, fwi2.hqo());
    }

    private void aaa(fxh fxh2) {
        assert (this.Initialized);
        if (fxh2.ailj == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemToSplitGUID is null.");
            return;
        }
        if (fxh2.ailk == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemToSplitLockID is null.");
            return;
        }
        if (fxh2.zbi <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() SplitQuantity is invalid.");
            return;
        }
        if (fxh2.ili == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemGUID is null.");
            return;
        }
        if (fxh2.ord == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemLockID is null.");
            return;
        }
        cdi cdi2 = this.ase(fxh2.ailj);
        cdi cdi3 = this.ase(fxh2.ili);
        boolean bl = true;
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item " + String.valueOf(fxh2.ailj) + " was not found.");
            bl = false;
        } else if (!cdi2.fnz()) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item " + String.valueOf(cdi2.getGUID()) + " is not stackable.");
            bl = false;
        } else if (cdi3 == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item " + String.valueOf(fxh2.ili) + " was not found.");
            bl = false;
        } else if (!cdi3.fnz()) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item " + String.valueOf(cdi3.getGUID()) + " is not stackable.");
            bl = false;
        } else if (cdi2.wvv() != cdi3.wvv()) {
            bl = false;
        } else if (cdi2.byd() <= fxh2.zbi) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item " + String.valueOf(cdi2.getGUID()) + " does not have enough quantity.");
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() Item.Quantity=" + cdi2.byd() + " SplitQuantity=" + fxh2.zbi);
            bl = false;
        } else if (!this.oig.aab(cdi2.getGUID(), fxh2.ailk)) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemLock " + String.valueOf(fxh2.ailk) + " is invalid for item " + String.valueOf(cdi2.getGUID()));
            bl = false;
        } else if (!this.oig.aab(cdi3.getGUID(), fxh2.ord)) {
            nhv.aav(5, "SFInventoryServer", "handleSplitAndMergeItemInternallyMessage() ItemLock " + String.valueOf(fxh2.ord) + " is invalid for item " + String.valueOf(cdi3.getGUID()));
            bl = false;
        }
        if (!bl) {
            this.aaa(fxh2.aej(), 11, false, fxh2.hqo());
            return;
        }
        boolean bl2 = this.aaa(cdi2, cdi3, fxh2.zbi);
        this.aaa(fxh2.aej(), 11, bl2, fxh2.hqo());
    }

    private void aaa(fxi fxi2) {
        boolean bl;
        assert (this.Initialized);
        if (fxi2.ili == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() ItemGUID is null.");
            return;
        }
        if (fxi2.ord == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() ItemLockID is null.");
            return;
        }
        if (fxi2.gpb == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() ContainerItemGUID is null.");
            return;
        }
        if (fxi2.aill == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() SplitGUID is null.");
            return;
        }
        if (fxi2.zbi <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() SplitQuantity is invalid.");
            return;
        }
        cdi cdi2 = this.ase(fxi2.ili);
        cem cem2 = this.oie.atn(fxi2.gpb);
        boolean bl2 = true;
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item " + String.valueOf(fxi2.ili) + " was not found.");
            bl2 = false;
        } else if (!cdi2.fnz()) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item " + String.valueOf(cdi2.getGUID()) + " is not stackable.");
            bl2 = false;
        } else if (cdi2.byd() <= fxi2.zbi) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item " + String.valueOf(cdi2.getGUID()) + " does not have enough quantity.");
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item.Quantity=" + cdi2.byd() + " SplitQuantity=" + fxi2.zbi);
            bl2 = false;
        } else if (cem2 == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Container " + String.valueOf(fxi2.gpb) + " was not found.");
            bl2 = false;
        } else if (!this.oig.aab(cdi2.getGUID(), fxi2.ord)) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() ItemLock " + String.valueOf(fxi2.ord) + " is invalid for item " + String.valueOf(fxi2.ili));
            bl2 = false;
        }
        if (!bl2) {
            this.aaa(fxi2.aej(), 10, false, fxi2.hqo());
            return;
        }
        boolean bl3 = cem2.frw() instanceof cew;
        boolean bl4 = cem2.frw() instanceof ccu || cem2.frw() instanceof cex;
        this.aaa(cdi2, cem2, fxi2.aill, fxi2.zbi);
        cdi cdi3 = this.ase(fxi2.aill);
        if (bl3) {
            boolean bl5 = this.aaa(cdi3, fxi2.ailm, false, false);
            if (!bl5) {
                nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item " + String.valueOf(cdi3.getGUID()) + " could not be attached.");
                this.abl(cdi3);
            }
        } else if (bl4 && !(bl = this.aab(cdi3, fxi2.ailm, false, false))) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemInternallyMessage() Item " + String.valueOf(cdi3.getGUID()) + " could not be deposited.");
            this.abl(cdi3);
        }
        this.aaa(fxi2.aej(), 10, true, fxi2.hqo());
    }

    private void aaa(fxj fxj2) {
        Object object;
        assert (this.Initialized);
        if (fxj2.ili == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemMessage() ItemGUID is null.");
            return;
        }
        if (fxj2.ord == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemMessage() ItemLockID is null.");
            return;
        }
        if (fxj2.zbi <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemMessage() SplitQuantity is invalid.");
            return;
        }
        cdi cdi2 = this.ase(fxj2.ili);
        boolean bl = true;
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemMessage() Item " + String.valueOf(fxj2.ili) + " was not found.");
            bl = false;
        } else if (!cdi2.fnz()) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemMessage() Item " + String.valueOf(cdi2.getGUID()) + " is not stackable.");
            bl = false;
        } else if (cdi2.byd() <= fxj2.zbi) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemMessage() Item " + String.valueOf(cdi2.getGUID()) + " does not have enough quantity.");
            nhv.aav(5, "SFInventoryServer", "handleSplitItemMessage() Item.Quantity=" + cdi2.byd() + " SplitQuantity=" + fxj2.zbi);
            bl = false;
        } else if (!this.oig.aab(cdi2.getGUID(), fxj2.ord)) {
            nhv.aav(5, "SFInventoryServer", "handleSplitItemMessage() ItemLock " + String.valueOf(fxj2.ord) + " is invalid for item " + String.valueOf(fxj2.ili));
            bl = false;
        }
        if (!bl) {
            this.aaa(fxj2.aej(), 10, false, fxj2.hqo());
            return;
        }
        cdi cdi3 = this.aah(cdi2, fxj2.zbi);
        if (fxj2.ailo && SFInventoryConstants.bbu(this.fmf())) {
            object = cdi3.fnr();
            ((cux)this.oid).bes().aab((cej)object);
        }
        if (fxj2.ailn) {
            object = (fxk)this.MessageDelegator.aap(7968, this.GUID, fxj2.aej());
            this.MessageDelegator.aab(fxj2, (SFMessageBase)object);
            ((fxk)object).zei = cdi3;
            this.MessageDelegator.abd((SFMessageBase)object);
        }
        this.aaa(fxj2.aej(), 10, true, fxj2.hqo());
    }

    protected final boolean aaa(cdi cdi2, cdi cdi3, boolean bl) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.fnz());
        assert (cdi2.byd() > 0);
        assert (cdi3 != null);
        assert (cdi3.fnz());
        assert (cdi3.byd() > 0);
        assert (cdi2.getResourceType() == cdi3.getResourceType());
        assert (this.arx(cdi3.getGUID()));
        assert (!bl || this.arx(cdi2.getGUID()));
        int n = cdi3.byd() + cdi2.byd();
        if (n < 0) {
            nhv.aav(5, "SFInventoryServer", "mergeItems() Quantity overflow!");
            nhv.aav(5, "SFInventoryServer", "mergeItems() MergingItem: " + String.valueOf(cdi2));
            nhv.aav(5, "SFInventoryServer", "mergeItems() InvItem: " + String.valueOf(cdi3));
            return false;
        }
        cdi3.akx(n);
        float f = this.bcp(cdi3.getResourceType());
        float f2 = f * (float)cdi3.byd();
        this.aae(cdi3.getGUID(), cdi3.byd(), f2);
        if (bl) {
            this.aad(cdi2, true, true);
        }
        if (SFInventoryConstants.bbw(this.fmf())) {
            this.abm(cdi3.getGUID(), cdi3.byd());
        }
        if (SFInventoryConstants.bbr(this.fmf())) {
            ((cdu)this.oid).aab(cdi3.fnr(), cdi2.byd());
        }
        return true;
    }

    private boolean aaa(cdi cdi2, cdi cdi3, int n) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.byd() > 0);
        assert (cdi2.byd() > n);
        assert (cdi3 != null);
        assert (cdi3.byd() > 0);
        assert (n > 0);
        assert (this.arx(cdi2.getGUID()));
        assert (this.arx(cdi3.getGUID()));
        cdi2.akx(cdi2.byd() - n);
        float f = this.bcp(cdi2.getResourceType());
        float f2 = f * (float)cdi2.byd();
        this.aae(cdi2.getGUID(), cdi2.byd(), f2);
        int n2 = cdi3.byd() + n;
        if (n2 < 0) {
            nhv.aav(5, "SFInventoryServer", "splitAndMergeItemInternally() Quantity overflow!");
            nhv.aav(5, "SFInventoryServer", "mergeItems() SplitQuantity: " + n);
            nhv.aav(5, "SFInventoryServer", "mergeItems() InvItem: " + String.valueOf(cdi3));
            return false;
        }
        cdi3.akx(n2);
        f = this.bcp(cdi3.getResourceType());
        f2 = f * (float)cdi3.byd();
        this.aae(cdi3.getGUID(), cdi3.byd(), f2);
        if (SFInventoryConstants.bbw(this.fmf())) {
            this.abm(cdi2.getGUID(), cdi2.byd());
            this.abm(cdi3.getGUID(), cdi3.byd());
        }
        if (SFInventoryConstants.bbr(this.fmf())) {
            ((cdu)this.oid).aaa(cdi2.fnr(), n);
            ((cdu)this.oid).aab(cdi3.fnr(), n);
        }
        return true;
    }

    private cdi aah(cdi cdi2, int n) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.byd() > 0);
        assert (n > 0);
        assert (cdi2.byd() > n);
        assert (this.arx(cdi2.getGUID()));
        cdi2.akx(cdi2.byd() - n);
        cdi cdi3 = (cdi)cdi2.flo();
        cdi3.ath(null);
        cdi3.fod();
        cdi3.akx(n);
        float f = this.bcp(cdi2.getResourceType());
        float f2 = f * (float)cdi2.byd();
        this.aae(cdi2.getGUID(), cdi2.byd(), f2);
        afu afu2 = new afu();
        afu2.setType(1104);
        afu2.aak(f * (float)n);
        cdi3.aag(afu2);
        if (cdi2.acx(12592) != null) {
            afs afs2 = new afs();
            afs2.setType(12592);
            afs2.acc(true);
            cdi3.aag(afs2);
        }
        if (SFInventoryConstants.bbw(this.fmf())) {
            this.abm(cdi2.getGUID(), cdi2.byd());
        }
        if (SFInventoryConstants.bbr(this.fmf())) {
            ((cdu)this.oid).aaa(cdi2.fnr(), n);
        }
        return cdi3;
    }

    private void aaa(cdi cdi2, cem cem2, SFGUID sFGUID, int n) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.byd() > 0);
        assert (cem2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (cdi2.byd() > n);
        assert (this.arx(cdi2.getGUID()));
        cdi2.akx(cdi2.byd() - n);
        float f = this.bcp(cdi2.getResourceType());
        float f2 = f * (float)cdi2.byd();
        this.aae(cdi2.getGUID(), cdi2.byd(), f2);
        cdi cdi3 = (cdi)cdi2.flo();
        cdi3.ath(sFGUID);
        cdi3.fod();
        cdi3.akx(n);
        cdi3.ami(0);
        afu afu2 = new afu();
        afu2.setType(1104);
        afu2.aak(f * (float)n);
        cdi3.aag(afu2);
        boolean bl = this.aaa(cdi3, cem2, false);
        assert (bl);
        if (SFInventoryConstants.bbw(this.fmf())) {
            this.abm(cdi2.getGUID(), cdi2.byd());
        }
        if (SFInventoryConstants.bbr(this.fmf())) {
            ((cdu)this.oid).aaa(cdi2.fnr(), n);
        }
    }

    public final void aah(SFGUID sFGUID, float f) {
        hdr hdr2 = (hdr)this.MessageDelegator.aap(12037, this.GUID, net.boyy);
        hdr2.goz = 4;
        hdr2.ili = sFGUID;
        hdr2.god = f;
        this.MessageDelegator.abc(hdr2);
    }

    public final void aai(SFGUID sFGUID, float f) {
        hdz hdz2 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
        hdz2.goz = 34;
        hdz2.ili = sFGUID;
        hdz2.god = f;
        this.MessageDelegator.abc(hdz2);
    }

    @Override
    protected final void aaa(SFGUID sFGUID, int n, afm afm2) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (afm2 != null);
        cdi cdi2 = this.asa(sFGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "handleItemAttribute() No item with WiretapGUID=" + String.valueOf(sFGUID) + " was found.");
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
                    case 8: {
                        this.aab(cdi2, sFGUID, n, (SFRuneBookPositions)afm2);
                        break block0;
                    }
                    case 0: {
                        this.aaa(cdi2, sFGUID, n, (afs)afm2);
                        break block0;
                    }
                }
                nhv.aav(5, "SFInventoryServer", "handleItemAttribute() Unhandled datatype provided: '" + afm2.ani() + "'");
                return;
            }
            default: {
                nhv.aav(5, "SFInventoryServer", "handleItemAttribute() Invalid EventType provided: " + n);
                return;
            }
        }
    }

    private void aaa(cdi cdi2, SFGUID sFGUID, int n, afs afs2) {
        cdi2.aag(afs2);
    }

    protected void aaa(cdi cdi2, SFGUID sFGUID, int n, aft aft2) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (aft2 != null);
        cdi2.aag(aft2);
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
        if (n2 == 1104 && !cdi2.fnx()) {
            this.aai(cdi2.getGUID(), cdi2.cat());
        }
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
            if (cdi2.fnp() && !(this instanceof cef)) {
                ((cdx)this).fpn().abu(cdi2);
            }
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
    }

    private void aaa(cdi cdi2, SFGUID sFGUID, int n, agi agi2) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (agi2 != null);
        cdi2.aag(agi2);
        if (agi2.getType() == 12544 && cdi2.fnp() && !(this instanceof cef)) {
            ((cdx)this).fpn().abu(cdi2);
        }
    }

    private void aab(cdi cdi2, SFGUID sFGUID, int n, SFRuneBookPositions sFRuneBookPositions) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (sFRuneBookPositions != null);
        cdi2.aag(sFRuneBookPositions);
    }

    private void aaa(cdi cdi2, SFGUID sFGUID, int n, agj agj2) {
        assert (cdi2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        assert (agj2 != null);
        cdi2.aag(agj2);
    }

    public final boolean abk(SFGUID sFGUID, int n) {
        assert (this.Initialized);
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryServer", "decreaseItemQuantity() ItemGUID is null.");
            return false;
        }
        if (n <= 0) {
            nhv.aav(5, "SFInventoryServer", "decreaseItemQuantity() QuantityDecrease <= 0.");
            return false;
        }
        boolean bl = true;
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "decreaseItemQuantity() Item " + String.valueOf(sFGUID) + " was not found.");
            bl = false;
        } else if (!cdi2.fnz()) {
            nhv.aav(5, "SFInventoryServer", "decreaseItemQuantity() Item " + String.valueOf(sFGUID) + " is not stackable.");
            bl = false;
        } else if (cdi2.byd() < n) {
            nhv.aav(5, "SFInventoryServer", "decreaseItemQuantity() Item " + String.valueOf(sFGUID) + " does not have enough quantity.");
            nhv.aav(5, "SFInventoryServer", "decreaseItemQuantity() Item.Quantity=" + cdi2.byd() + " QuantityDecrease=" + n);
            bl = false;
        } else if (!this.oig.aso(sFGUID)) {
            nhv.aav(5, "SFInventoryServer", "decreaseItemQuantity() Item " + String.valueOf(sFGUID) + " can't be locked.");
            bl = false;
        }
        if (!bl) {
            nhv.aav(5, "SFInventoryServer", "decreaseItemQuantity() Can't decrease item quantity.");
            return false;
        }
        boolean bl2 = this.aai(cdi2, n);
        return bl2;
    }

    public final boolean aaa(SFGUID sFGUID, ngg ngg2, int n) {
        assert (this.Initialized);
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryServer", "decreaseLockedItemQuantity() ItemGUID is null.");
            return false;
        }
        if (ngg2 == null) {
            nhv.aav(5, "SFInventoryServer", "decreaseLockedItemQuantity() ItemLockID is null.");
            return false;
        }
        if (n <= 0) {
            nhv.aav(5, "SFInventoryServer", "decreaseLockedItemQuantity() QuantityDecrease <= 0.");
            return false;
        }
        boolean bl = true;
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryServer", "decreaseLockedItemQuantity() Item " + String.valueOf(sFGUID) + " was not found.");
            bl = false;
        } else if (!cdi2.fnz()) {
            nhv.aav(5, "SFInventoryServer", "decreaseLockedItemQuantity() Item " + String.valueOf(sFGUID) + " is not stackable.");
            bl = false;
        } else if (cdi2.byd() < n) {
            nhv.aav(5, "SFInventoryServer", "decreaseLockedItemQuantity() Item " + String.valueOf(sFGUID) + " does not have enough quantity.");
            nhv.aav(5, "SFInventoryServer", "decreaseLockedItemQuantity() Item.Quantity=" + cdi2.byd() + " QuantityDecrease=" + n);
            bl = false;
        } else if (!this.oig.aab(sFGUID, ngg2)) {
            nhv.aav(5, "SFInventoryServer", "decreaseLockedItemQuantity() ItemLock " + String.valueOf(ngg2) + " is invalid for item " + String.valueOf(sFGUID));
            bl = false;
        }
        if (!bl) {
            nhv.aav(5, "SFInventoryServer", "decreaseLockedItemQuantity() Can't decrease item quantity.");
            return false;
        }
        boolean bl2 = this.aai(cdi2, n);
        return bl2;
    }

    public final boolean abl(SFGUID sFGUID, int n) {
        boolean bl;
        if (sFGUID == null || n <= 0) {
            return false;
        }
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null || !cdi2.fnz()) {
            return false;
        }
        ngg ngg2 = this.oig.asp(sFGUID);
        boolean bl2 = bl = ngg2 != null ? this.aaa(sFGUID, ngg2, n) : this.abk(sFGUID, n);
        if (ngg2 != null && this.ase(sFGUID) != null) {
            this.oig.aaa(sFGUID, ngg2);
        }
        return bl;
    }

    private void aaa(fvy fvy2) {
        assert (this.Initialized);
        boolean bl = true;
        if (fvy2.ili.equals(this.getGUID())) {
            boolean bl2 = ((cff)this.oif).aac(fvy2.ord);
            this.aaa(fvy2.aej(), 7, bl2, fvy2.nhn);
            return;
        }
        if (fvy2.ord == null) {
            boolean bl3 = this.abl(fvy2.ili, fvy2.aiic);
            this.aaa(fvy2.aej(), 7, bl3, fvy2.nhn);
            return;
        }
        cdi cdi2 = null;
        if (fvy2.ili == null) {
            nhv.aav(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() ItemGUID is null.");
            bl = false;
        } else if (fvy2.ord == null) {
            nhv.aav(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() ItemLockID is null.");
            bl = false;
        } else if (fvy2.aiic <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() QuantityDecrease is invalid.");
            bl = false;
        } else {
            cdi2 = this.ase(fvy2.ili);
            if (cdi2 == null) {
                nhv.aav(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() Item " + String.valueOf(fvy2.ili) + " was not found.");
                bl = false;
            } else if (!cdi2.fnz()) {
                nhv.aav(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() Item " + String.valueOf(cdi2.getGUID()) + " is not stackable.");
                nhv.aav(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() " + String.valueOf(cdi2));
                bl = false;
            } else if (!this.oig.aab(cdi2.getGUID(), fvy2.ord)) {
                nhv.aav(5, "SFInventoryServer", "handleItemQuantityDecreaseRequest() ItemLock " + String.valueOf(fvy2.ord) + " is invalid for item " + String.valueOf(cdi2.getGUID()));
                bl = false;
            }
        }
        if (!bl) {
            this.aaa(fvy2.aej(), 7, false, fvy2.nhn);
            return;
        }
        assert (cdi2 != null);
        boolean bl4 = this.aaa(fvy2.ili, fvy2.ord, fvy2.aiic);
        this.aaa(fvy2.aej(), 7, bl4, fvy2.nhn);
        if (fvy2.aiid) {
            cdi cdi3 = (cdi)cdi2.flo();
            cdi3.ath(null);
            cdi3.fod();
            cdi3.akx(fvy2.aiic);
            fvz fvz2 = (fvz)this.MessageDelegator.aap(7954, this.GUID, fvy2.aej());
            this.MessageDelegator.aab(fvy2, fvz2);
            fvz2.orf = cdi3;
            this.MessageDelegator.abd(fvz2);
        }
    }

    private void aaa(fwa fwa2) {
        assert (this.Initialized);
        boolean bl = true;
        cdi cdi2 = null;
        if (fwa2.ili == null) {
            nhv.aav(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() ItemGUID is null.");
            bl = false;
        } else if (fwa2.ord == null) {
            nhv.aav(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() ItemLockID is null.");
            bl = false;
        } else if (fwa2.aiie <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() QuantityIncrease is invalid.");
            bl = false;
        } else {
            cdi2 = this.ase(fwa2.ili);
            if (cdi2 == null) {
                nhv.aav(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() Item " + String.valueOf(fwa2.ili) + " was not found.");
                bl = false;
            } else if (!cdi2.fnz()) {
                nhv.aav(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() Item " + String.valueOf(cdi2.getGUID()) + " is not stackable.");
                nhv.aav(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() " + String.valueOf(cdi2));
                bl = false;
            } else if (!this.oig.aab(cdi2.getGUID(), fwa2.ord)) {
                nhv.aav(5, "SFInventoryServer", "handleItemQuantityIncreaseMessage() ItemLock " + String.valueOf(fwa2.ord) + " is invalid for item " + String.valueOf(cdi2.getGUID()));
                bl = false;
            }
        }
        if (!bl) {
            this.aaa(fwa2.aej(), 8, false, fwa2.nhn);
            return;
        }
        this.aak(cdi2, fwa2.aiie);
        this.aaa(fwa2.aej(), 8, true, fwa2.nhn);
    }

    private void aab(fwu fwu2) {
        assert (this.Initialized);
        boolean bl = true;
        cdi cdi2 = null;
        if (fwu2.ResourceType <= 0) {
            nhv.aav(5, "SFInventoryServer", "handleResourceAddRequest() ResourceType is invalid.");
            bl = false;
        } else if ((float)fwu2.gjm <= 0.0f) {
            nhv.aav(5, "SFInventoryServer", "handleResourceAddRequest() Quantity is invalid.");
            bl = false;
        }
        if (bl) {
            if (fwu2.aikl) {
                cdi2 = fwu2.gpb == null ? this.oih.bch(fwu2.ResourceType) : this.oih.aaa(fwu2.gpb, fwu2.ResourceType, fwu2.orh, fwu2.aikl);
                if (cdi2 == null) {
                    bl = false;
                } else if (!cdi2.fnz()) {
                    nhv.aav(5, "SFInventoryServer", "handleResourceAddRequest(CRAFTED) Item " + String.valueOf(cdi2.getGUID()) + " is not stackable.");
                    nhv.aav(5, "SFInventoryServer", "handleResourceAddRequest(CRAFTED) " + String.valueOf(cdi2));
                    bl = false;
                }
                if (bl) {
                    this.aak(cdi2, fwu2.gjm);
                }
            } else if (fwu2.ResourceType == SFResourceConstants.ukv && this.fmg().equals(SFInventoryConstants$InventoryType.INVENTORY_BANK)) {
                bl = this.aac(new BigDecimal(fwu2.gjm));
            } else {
                cdi2 = fwu2.gpb == null ? this.oih.bci(fwu2.ResourceType) : this.oih.aaa(fwu2.gpb, fwu2.ResourceType, fwu2.orh, fwu2.aikl);
                if (cdi2 == null) {
                    bl = false;
                } else if (!cdi2.fnz()) {
                    nhv.aav(5, "SFInventoryServer", "handleResourceAddRequest() Item " + String.valueOf(cdi2.getGUID()) + " is not stackable.");
                    nhv.aav(5, "SFInventoryServer", "handleResourceAddRequest() " + String.valueOf(cdi2));
                    bl = false;
                }
                if (bl) {
                    this.aak(cdi2, fwu2.gjm);
                }
            }
        }
        fwv fwv2 = (fwv)this.MessageDelegator.aap(7994, this.GUID, fwu2.aej());
        this.MessageDelegator.aab(fwu2, fwv2);
        fwv2.aikm = bl;
        fwv2.ResourceType = fwu2.ResourceType;
        fwv2.gjm = fwu2.gjm;
        fwv2.gpb = fwu2.gpb;
        if (bl && cdi2 != null) {
            fwv2.ili = cdi2.getGUID();
        }
        this.MessageDelegator.abd(fwv2);
    }

    protected final boolean aai(cdi cdi2, int n) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.byd() > 0);
        assert (cdi2.fnz());
        assert (n > 0);
        assert (cdi2.byd() >= n);
        cdi2.akx(cdi2.byd() - n);
        assert (cdi2.byd() >= 0);
        if (cdi2.byd() == 0) {
            boolean bl = this.aad(cdi2, true, true);
            if (!bl) {
                nhv.aav(5, "SFInventoryServer", "decreaseItemQuantity() Item " + String.valueOf(cdi2.getGUID()) + " could not be removed.");
                assert (false);
                return false;
            }
        } else {
            float f = this.bcp(cdi2.getResourceType());
            float f2 = f * (float)cdi2.byd();
            this.aae(cdi2.getGUID(), cdi2.byd(), f2);
            if (SFInventoryConstants.bbw(this.fmf())) {
                this.abm(cdi2.getGUID(), cdi2.byd());
            }
            if (SFInventoryConstants.bbr(this.fmf())) {
                ((cdu)this.oid).aaa(cdi2.fnr(), n);
            }
        }
        return true;
    }

    public final boolean aaf(int n, int n2, int n3) {
        if (n3 <= 0) {
            return false;
        }
        List list = this.fqg();
        if (list == null) {
            return false;
        }
        for (cdi cdi2 : list) {
            if (cdi2 == null || !cdi2.fnz() || cdi2.getResourceType() != n || n2 != 0 && cdi2.fnm() != n2) continue;
            this.aak(cdi2, n3);
            return true;
        }
        return false;
    }

    public final boolean aaj(cdi cdi2, int n) {
        if (cdi2 == null || n <= 0 || !cdi2.fnz() || cdi2.byd() <= 0) {
            return false;
        }
        this.aak(cdi2, n);
        return true;
    }

    private void aak(cdi cdi2, int n) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.byd() > 0);
        assert (cdi2.fnz());
        assert (n > 0);
        cdi2.akx(cdi2.byd() + n);
        float f = this.bcp(cdi2.getResourceType());
        float f2 = f * (float)cdi2.byd();
        this.aae(cdi2.getGUID(), cdi2.byd(), f2);
        if (SFInventoryConstants.bbw(this.fmf())) {
            this.abm(cdi2.getGUID(), cdi2.byd());
        }
        if (SFInventoryConstants.bbr(this.fmf())) {
            ((cdu)this.oid).aab(cdi2.fnr(), n);
        }
    }

    public final void fqk() {
        ccu ccu2 = this.oie.frc();
        if (ccu2 == null) {
            nhv.aav(5, "SFInventoryServer", "clearEnchantmentContainer() EnchantmentContainer is null.");
            return;
        }
        this.aaa(ccu2, false);
    }

    public final void fql() {
        cew cew2 = this.oie.frg();
        if (cew2 == null) {
            nhv.aav(5, "SFInventoryServer", "clearPaperdollContainer() PaperdollContainer is null.");
            return;
        }
        this.aaa(cew2, false);
    }

    protected final float bcp(int n) {
        float f = SFResourceConstants.bcp(n);
        if (f < 0.0f) {
            nhv.aav(5, "SFInventoryServer", "getUnitWeight() Unitweight is invalid so we use the default one.");
            f = 1.0f;
        }
        return f;
    }

    private void aaa(cco cco2, boolean bl) {
        assert (cco2 != null);
        assert (cco2 instanceof ccu || cco2 instanceof cew);
        boolean bl2 = cco2 instanceof ccu;
        int n = SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal();
        if (cco2.oqo.frx()) {
            int n2 = 0;
            List list = cco2.fqo().frv();
            while (n2 != list.size()) {
                boolean bl3;
                cdi cdi2 = (cdi)((cem)list.get(n2)).frw();
                if (this.oig.asq(cdi2.getGUID())) {
                    ++n2;
                    continue;
                }
                if (bl2) {
                    if (bl && cdi2.cbk() == n) {
                        ++n2;
                        continue;
                    }
                    bl3 = this.aac(cdi2, true, false);
                    if (bl3) continue;
                    nhv.aav(5, "SFInventoryServer", "clearContainer() Could not withdraw item when clearing the container in inventory " + String.valueOf(this.GUID));
                    nhv.aav(5, "SFInventoryServer", "clearContainer() ChildNodes.Size=" + list.size() + " LockedItemCounter=" + n2);
                    nhv.aav(5, "SFInventoryServer", "clearContainer() ContainerItem=" + String.valueOf(cco2));
                    nhv.aav(5, "SFInventoryServer", "clearContainer() ChildItem: " + String.valueOf(cdi2));
                    ++n2;
                    continue;
                }
                bl3 = this.aaa(cdi2, true, false);
                if (bl3) continue;
                nhv.aav(5, "SFInventoryServer", "clearContainer() Could not detach item when clearing the container in inventory " + String.valueOf(this.GUID));
                nhv.aav(5, "SFInventoryServer", "clearContainer() ChildNodes.Size=" + list.size() + " LockedItemCounter=" + n2);
                nhv.aav(5, "SFInventoryServer", "clearContainer() ContainerItem=" + String.valueOf(cco2));
                nhv.aav(5, "SFInventoryServer", "clearContainer() ChildItem: " + String.valueOf(cdi2));
                ++n2;
            }
        }
    }

    private void abp(cdi cdi2) {
        assert (cdi2 != null);
        assert (cdi2.fnx());
        if (cdi2.oqo.frx()) {
            int n = 0;
            List list = cdi2.fqo().frv();
            while (n != list.size()) {
                cdi cdi3 = (cdi)((cem)list.get(n)).frw();
                if (this.oig.asq(cdi3.getGUID())) {
                    ++n;
                    continue;
                }
                this.abk(cdi3);
            }
        }
    }

    protected final void aad(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        assert (this.Initialized);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        hdz hdz2 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
        hdz2.goz = 10;
        hdz2.ili = sFGUID;
        hdz2.gpb = sFGUID2;
        hdz2.gpc = sFGUID3;
        this.MessageDelegator.abc(hdz2);
    }

    protected final void abm(SFGUID sFGUID, int n) {
        assert (this.Initialized);
        hdz hdz2 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
        hdz2.goz = 18;
        hdz2.ili = sFGUID;
        hdz2.gjm = n;
        this.MessageDelegator.abc(hdz2);
    }

    protected void asx(SFGUID sFGUID) {
        assert (this.Initialized);
        hdz hdz2 = (hdz)this.MessageDelegator.aap(12040, this.GUID, net.boyy);
        hdz2.goz = 4;
        hdz2.ili = sFGUID;
        this.MessageDelegator.abc(hdz2);
    }

    protected final void aae(SFGUID sFGUID, int n, float f) {
        assert (this.oii);
        assert (sFGUID != null);
        assert (n > 0);
        assert (f >= 0.0f);
        gos gos2 = (gos)this.MessageDelegator.aap(6154, this.GUID, sFGUID);
        gos2.gjm = n;
        gos2.god = f;
        this.MessageDelegator.abd(gos2);
    }

    public final void aaa(cdi cdi2, String string) {
        if (cdi2 == null || string == null || string.isEmpty()) {
            return;
        }
        agi agi2 = new agi();
        agi2.setType(10368);
        agi2.ach(string);
        eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, cdi2.getGUID());
        eof2.gqd = agi2;
        this.MessageDelegator.abd(eof2);
    }
}


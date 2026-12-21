// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions$RuneBookMessage;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cdp
extends cdl
implements dri {
    private cec oox = null;
    private drk ofh = null;
    private boolean ooy = false;
    private List ooz = null;
    private ngg opa;
    private SFGUID opb;
    public static final int opc = -2;
    private Set cnle = null;

    @Override
    public final cdb fgb() {
        return this.oox;
    }

    public drk fkh() {
        return this.ofh;
    }

    @Override
    public final void aab(cdb cdb2) {
        if (this.oox == null) {
            assert (cdb2 != null);
            assert (cdb2 instanceof cec);
            this.oox = (cec)cdb2;
        } else {
            assert (cdb2 == null);
            this.oox = (cec)cdb2;
        }
    }

    public final void alf(boolean bl) {
        this.ooy = bl;
    }

    @Override
    public final void cleanUp() {
        super.cleanUp();
        if (this.oox != null) {
            this.MessageDelegator.aoi(this.oox.getGUID());
        }
        this.MessageDelegator.aoi(this.ofh.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.ooz == null || this.ooz.isEmpty()) {
            return;
        }
        this.aaf((fvw)this.ooz.remove(0));
    }

    @Override
    public final cdi ase(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this.oox != null);
        return this.oox.ase(sFGUID);
    }

    @Override
    public void initialize() {
        assert (this.oid != null);
        super.initialize();
        this.MessageDelegator.aaa(this.oox);
        gno gno2 = (gno)this.MessageDelegator.aap(776, this.GUID, this.MessageDelegator.getGUID());
        gno2.RelationType = 1031;
        gno2.gym = this.GUID;
        gno2.gyn = this.oox.getGUID();
        this.MessageDelegator.abd(gno2);
        this.ofh = new drk(this);
        this.ofh.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ofh);
        if (this.oid instanceof cux) {
            this.ooz = ner.rzj();
        }
    }

    @Override
    public final boolean ano() {
        return true;
    }

    @Override
    protected void aaa(fwj fwj2) {
        switch (fwj2.kor()) {
            case 7959: {
                this.aaa((fvo)fwj2);
                break;
            }
            case 8007: {
                this.aac((fus)fwj2);
                break;
            }
            case 8012: {
                this.aab((fuv)fwj2);
                break;
            }
            case 7960: {
                if (this.ooz != null) {
                    this.ooz.add((fvw)fwj2);
                    break;
                }
                this.aaf((fvw)fwj2);
                break;
            }
            case 8014: {
                this.aaa((fvl)fwj2);
                break;
            }
            case 7969: {
                this.aaa((fwb)fwj2);
                break;
            }
            case 7985: {
                this.aaa((fvb)fwj2);
                break;
            }
            case 8010: {
                this.aaa((fuz)fwj2);
                break;
            }
            case 8011: {
                this.aae((fxb)fwj2);
                break;
            }
            case 7999: {
                this.aaa((fux)fwj2);
                break;
            }
            case 7968: {
                this.aaa((fxk)fwj2);
                break;
            }
            default: {
                super.aaa(fwj2);
            }
        }
    }

    private void aaa(fvo fvo2) {
        if (fvo2.ili == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleInventoryItemActivateMessage() ItemGUID is null.");
            return;
        }
        ceh ceh2 = this.fgb().ary(fvo2.ili);
        if (ceh2 == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleInventoryItemActivateMessage() Item " + String.valueOf(fvo2.ili) + " was not found.");
            return;
        }
        if (ceh2 instanceof cdi) {
            this.aaa((cdi)ceh2, fvo2.aej());
        }
    }

    public final void aaa(cdi cdi2, SFGUID sFGUID) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(cdi2.getResourceType());
        if (njb2 == null) {
            nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem() ListItem was not found for resource '" + cdi2.getResourceName() + "' with GUID " + String.valueOf(cdi2.getGUID()));
            return;
        }
        switch (njb2.sjd()) {
            case ACTIVATABLE_ACTION_ATTACH: {
                if (cdi2.fny()) {
                    return;
                }
                if (!cdi2.fnn().equals((Object)SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) && !cdi2.dpb() && cdi2.byd() > 1) {
                    cew cew2 = this.oox.fmi().frg();
                    if (cew2 == null) {
                        return;
                    }
                    fwb fwb2 = (fwb)this.MessageDelegator.aap(7969, this.GUID, this.GUID);
                    fwb2.rjq = 64;
                    fwb2.zbe = cdi2.cbp();
                    fwb2.ahxo = cdi2.getGUID();
                    fwb2.aiio = cdi2.byd() - 1;
                    fwb2.zbi = 1;
                    fwb2.ork = -1;
                    fwb2.aigv = cew2.fqq();
                    fwb2.zbf = cew2.getGUID();
                    fwb2.aiip = null;
                    fwb2.aiiq = cew2.cbp();
                    this.aaa(fwb2);
                    return;
                }
                fvw fvw2 = (fvw)this.MessageDelegator.aap(7960, this.GUID, this.GUID);
                fvw2.zbe = cdi2.cbp();
                fvw2.ahxo = cdi2.getGUID();
                fvw2.aigv = this.oox.getGUID();
                cew cew3 = this.oox.fmi().frg();
                if (cew3 == null) {
                    return;
                }
                fvw2.zbf = cew3.getGUID();
                fvw2.ork = -1;
                if (this.aat(cdi2) && !cdi2.foa()) {
                    this.oom = this.MessageDelegator.fcs().TotalTime;
                }
                this.aaf(fvw2);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem() Resource '" + njb2.getName() + "' has invalid ActivatableAction.");
                nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem() " + String.valueOf((Object)njb2.sjd()));
            }
        }
    }

    private void aaa(fxk fxk2) {
        this.oox.oig.aaa(this.opb, this.opa);
        if (fxk2.zei == null) {
            return;
        }
        fxk2.zei.ath(this.MessageDelegator.kbu());
        this.oox.abg(fxk2.zei);
        fvw fvw2 = (fvw)this.MessageDelegator.aap(7960, this.GUID, this.GUID);
        fvw2.zbe = this.oox.getGUID();
        fvw2.ahxo = fxk2.zei.getGUID();
        fvw2.zbf = null;
        fvw2.aigv = null;
        fvw2.ork = -1;
        fvw2.nhn = -1;
        fvw2.aihz = true;
        fvw2.aiia = true;
        this.aaf(fvw2);
    }

    private SFGUID asw(SFGUID sFGUID) {
        assert (sFGUID != null);
        return net.abd(this.GUID.getNodeID(), sFGUID);
    }

    private void aae(fxb fxb2) {
        switch (fxb2.aikx) {
            case 1: {
                this.aad(fxb2);
                break;
            }
            case 2: {
                this.aaf(fxb2);
                break;
            }
            case 4: {
                this.aab(fxb2);
            }
        }
    }

    private void aab(fxb fxb2) {
        if (fxb2.czd == null || fxb2.czd.equals(SFVector3.ZERO)) {
            nhv.aav(5, "SFInventoryManagerServer", "handleEditRuneBookSlotLabel() position is invalid");
            return;
        }
        if (fxb2.ili == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleEditRuneBookSlotLabel() ItemGUID is null.");
            return;
        }
        fxb2.ili = this.asw(fxb2.ili);
        cdi cdi2 = this.oox.ase(fxb2.ili);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleEditRuneBookSlotLabel() runebook cannot be found");
            return;
        }
        SFRuneBookPositions sFRuneBookPositions = (SFRuneBookPositions)cdi2.acx(1472);
        if (sFRuneBookPositions == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleEditRuneBookSlotLabel() runebook does not contain SFRuneBookPositions attribute.");
            return;
        }
        agh[] aghArray = sFRuneBookPositions.aqa();
        for (int i = 0; i < aghArray.length; ++i) {
            if (!fxb2.czd.equals(aghArray[i].czd)) continue;
            aghArray[i].czc = fxb2.czc;
            sFRuneBookPositions.aaa(aghArray);
        }
    }

    private void aaf(fxb fxb2) {
        if (fxb2.czd == null || fxb2.czd.equals(SFVector3.ZERO)) {
            nhv.aav(5, "SFInventoryManagerServer", "handleRemoveEntryToRuneBook() position is invalid");
            return;
        }
        if (fxb2.ili == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleRemoveEntryToRuneBook() ItemGUID is null.");
            return;
        }
        fxb2.ili = this.asw(fxb2.ili);
        cdi cdi2 = this.oox.ase(fxb2.ili);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleRemoveRuneBookEntry() runebook cannot be found");
            return;
        }
        SFRuneBookPositions sFRuneBookPositions = (SFRuneBookPositions)cdi2.acx(1472);
        if (sFRuneBookPositions == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleRemoveRuneBookEntry() runebook does not contain SFRuneBookPositions attribute.");
            return;
        }
        SFRuneBookPositions$RuneBookMessage sFRuneBookPositions$RuneBookMessage = SFRuneBookPositions$RuneBookMessage.fail;
        agh[] aghArray = sFRuneBookPositions.aqa();
        for (int i = 0; i < aghArray.length; ++i) {
            if (!fxb2.czd.equals(aghArray[i].czd)) continue;
            sFRuneBookPositions$RuneBookMessage = sFRuneBookPositions.aez(i);
        }
        if (!sFRuneBookPositions$RuneBookMessage.equals((Object)SFRuneBookPositions$RuneBookMessage.success)) {
            ((cux)this.oid).bes().aaa("Rune location delete failed: " + sFRuneBookPositions$RuneBookMessage.toString(), SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        }
    }

    private void aad(fxb fxb2) {
        Object object;
        if (fxb2.ili == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleAddChargesToRuneBookRequest() ItemGUID is null.");
            return;
        }
        if (fxb2.aiky <= 0) {
            return;
        }
        fxb2.ili = this.asw(fxb2.ili);
        boolean bl = true;
        cdi cdi2 = this.oox.ase(fxb2.ili);
        if (!this.ooh) {
            nhv.aav(5, "SFInventoryManagerServer", "handleAddChargesToRuneBookRequest() CanPerformInventoryOperations is false.");
            bl = false;
        } else if (cdi2 == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleAddChargesToRuneBookRequest() Could not find item " + String.valueOf(fxb2.ili));
            bl = false;
        } else if (this.oid == null || !(this.oid instanceof cux)) {
            bl = false;
        } else {
            object = (cux)this.oid;
            if (!((cux)object).fnf()) {
                String string = "unknown";
                if (((cux)object).bes() != null) {
                    string = ((cux)object).bes().awb();
                }
                nhv.acz("SFInventoryManagerServer", "Someone's trying to add runebook charges while incapacitated! Player name: " + string);
                bl = false;
            }
        }
        if (bl) {
            object = cdi2.adi(1248);
            if (object == null) {
                return;
            }
            int n = ((afx)object).aop();
            int n2 = SFResourceConstants.ubv;
            afx afx2 = cdi2.adi(1266);
            if (afx2 != null) {
                n2 = afx2.aop();
            }
            if (n + fxb2.aiky > n2) {
                nhv.aav(5, "SFInventoryManagerServer", "handleAddChargesToRuneBookRequest() Will exceed max charges for book " + cdi2.getDisplayName());
                return;
            }
            boolean bl2 = this.oox.fmk().acv(SFResourceConstants.uun, fxb2.aiky * 2);
            if (!bl2) {
                return;
            }
            ((afx)object).aet(n + fxb2.aiky);
            eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, fxb2.ili);
            eof2.gqd = object;
            this.MessageDelegator.abd(eof2);
        }
    }

    private void aaa(fuz fuz2) {
        Object object;
        if (fuz2.ili == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleChangeRuneSlotPositionRequest() ItemGUID is null.");
            return;
        }
        if (fuz2.aigx < 0) {
            return;
        }
        fuz2.ili = this.asw(fuz2.ili);
        boolean bl = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.ooh) {
            nhv.aav(5, "SFInventoryManagerServer", "handleChangeRuneSlotPositionRequest() CanPerformInventoryOperations is false.");
            bl = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else {
            object = this.oox.ase(fuz2.ili);
            if (object == null) {
                nhv.aav(5, "SFInventoryManagerServer", "handleChangeRuneSlotPositionRequest() Could not find item " + String.valueOf(fuz2.ili));
                bl = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_CONTAINER_ITEM_NOT_FOUND;
            }
        }
        if (bl) {
            object = new afx();
            ((afm)object).setType(1264);
            ((afx)object).aet(fuz2.aigx);
            eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, fuz2.ili);
            eof2.gqd = object;
            this.MessageDelegator.abd(eof2);
        }
    }

    private void aaa(fux fux2) {
        Object object;
        if (fux2.ili == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleChangeContainerLabelNameRequest() ItemGUID is null.");
            return;
        }
        if (fux2.onu == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleChangeContainerLabelNameRequest() ContainerLabelName is null.");
            return;
        }
        if (fux2.onu.length() > 100) {
            nhv.aav(5, "SFInventoryManagerServer", "handleChangeContainerLabelNameRequest() ContainerLabelName is too long.");
            return;
        }
        fux2.ili = this.asw(fux2.ili);
        boolean bl = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        cdi cdi2 = null;
        if (!this.ooh || !this.ooi) {
            nhv.aav(5, "SFInventoryManagerServer", "handleChangeContainerLabelNameRequest() CanPerformInventoryOperations is false.");
            bl = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else {
            object = this.oox.ase(fux2.ili);
            cdi2 = object;
            if (object == null) {
                nhv.aav(5, "SFInventoryManagerServer", "handleChangeContainerLabelNameRequest() Could not find item " + String.valueOf(fux2.ili));
                bl = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_CONTAINER_ITEM_NOT_FOUND;
            } else if (fux2.onu.trim().length() > 0 && SFGamelogicInfo.sby().adz(((cdi)object).getResourceType(), SFResourceConstants.ule) && SFCharacterCreatorUtility.aaa(fux2.onu, null) != SFCharacterCreatorUtility$SFNameCheckResult.NameOK) {
                nhv.aav(5, "SFInventoryManagerServer", "handleChangeContainerLabelNameRequest() Rejected pet nickname '" + fux2.onu + "': " + String.valueOf((Object)SFCharacterCreatorUtility.aaa(fux2.onu, null)));
                bl = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_PET_NICKNAME_INVALID;
            }
        }
        object = (fuy)this.MessageDelegator.aap(8000, this.GUID, fux2.aej());
        ((fuy)object).aigw = bl;
        ((fuy)object).ili = fux2.ili;
        ((fuy)object).onu = fux2.onu;
        if (bl) {
            agi agi2 = new agi();
            agi2.setType(10368);
            agi2.ach(fux2.onu);
            eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, fux2.ili);
            eof2.gqd = agi2;
            this.MessageDelegator.abd(eof2);
            if (cdi2 != null) {
                agi agi3 = new agi();
                agi3.setType(10368);
                agi3.ach(fux2.onu);
                cdi2.aag(agi3);
            }
        } else {
            ((fuy)object).aak(sFChatConstants$ChatNotificationType);
        }
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aaa(fvb fvb2) {
        Object object;
        if (fvb2.ili == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleChangeSlotRequest() ItemGUID is null.");
            return;
        }
        if (fvb2.ork < 0) {
            nhv.aav(5, "SFInventoryManagerServer", "handleChangeSlotRequest() SlotNumber is invalid.");
            return;
        }
        fvb2.ili = this.asw(fvb2.ili);
        boolean bl = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.ooh) {
            nhv.aav(5, "SFInventoryManagerServer", "handleChangeSlotRequest() CanPerformInventoryOperations is false.");
            bl = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else if (this.fox()) {
            nhv.aav(5, "SFInventoryManagerServer", "handleChangeSlotRequest() General inventory operation is blocked.");
            bl = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
        } else {
            object = this.oox.ase(fvb2.ili);
            if (object == null) {
                nhv.aav(5, "SFInventoryManagerServer", "handleChangeSlotRequest() Could not find item " + String.valueOf(fvb2.ili));
                bl = false;
            } else if (((cdi)object).dpb()) {
                if (((cdi)object).cbj() == fvb2.ork) {
                    nhv.aav(5, "SFInventoryManagerServer", "handleChangeSlotRequest() Item " + String.valueOf(fvb2.ili) + " is already attached to slot " + fvb2.ork);
                    bl = false;
                } else if (this.foy()) {
                    nhv.aav(5, "SFInventoryManagerServer", "handleChangeSlotRequest() Paperdoll inventory operation is blocked.");
                    bl = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_PAPERDOLL_BLOCKED;
                } else {
                    this.ool = this.MessageDelegator.fcs().TotalTime;
                }
            } else if (((cdi)object).fny()) {
                if (((cdi)object).cbk() == fvb2.ork) {
                    nhv.aav(5, "SFInventoryManagerServer", "handleChangeSlotRequest() Item " + String.valueOf(fvb2.ili) + " is already deposited to slot " + fvb2.ork);
                    bl = false;
                } else if (this.fox()) {
                    nhv.aav(5, "SFInventoryManagerServer", "handleChangeSlotRequest() General inventory operation is blocked.");
                    bl = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                } else {
                    this.ook = this.MessageDelegator.fcs().TotalTime;
                }
            }
        }
        if (bl) {
            this.ofh.aaa(fvb2.aej(), fvb2);
        } else {
            object = (fvc)this.MessageDelegator.aap(7986, this.GUID, fvb2.aej());
            ((fvc)object).aigw = false;
            ((fvc)object).ili = fvb2.ili;
            if (sFChatConstants$ChatNotificationType == null) {
                ((fvc)object).aak(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                ((fvc)object).aak(sFChatConstants$ChatNotificationType);
            }
            this.MessageDelegator.abd((SFMessageBase)object);
        }
    }

    private void aac(fus fus2) {
        boolean bl = ((cuu)this.oid).hfl().ijq();
        afs afs2 = ((cuu)this.oid).gvx().acz(4102);
        boolean bl2 = false;
        if (afs2 != null) {
            bl2 = afs2.aoa();
        }
        fut fut2 = (fut)this.MessageDelegator.aap(8008, this.GUID, fus2.aej());
        if (!bl2 && bl && ((cdx)this.oox).fpu()) {
            ((cdx)this.oox).fpi();
            fut2.agf = false;
        } else if (((cdx)this.oox).fpu()) {
            this.oof.aaa(fus2);
            fut2.agf = true;
        } else {
            fut2.agf = false;
        }
        this.MessageDelegator.abd(fut2);
    }

    private void aaa(fvl fvl2) {
        if (fvl2.aigv == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleGlobalCurrencyMoveRequest() target inventory guid is null");
            return;
        }
        if (fvl2.aihk == null || fvl2.aihk.equals("")) {
            nhv.aav(5, "SFInventoryManagerClient", "handleGlobalCurrencyMoveRequest() Invalid amount");
            return;
        }
        cec cec2 = (cec)this.fgb();
        cec2.aae(this.asw(fvl2.aigv), this.asw(fvl2.zbf), fvl2.aihk);
    }

    private boolean aaa(fuv fuv2) {
        if (fuv2.zbe == null) {
            nhv.aav(5, "SFInventoryManagerServer", "failBatchVerification() SourceContainerItemGUID is null.");
            return true;
        }
        if (fuv2.aigu == null) {
            nhv.aav(5, "SFInventoryManagerServer", "failBatchVerification() SourceItemGUID is null.");
            return true;
        }
        if (fuv2.aigu.length == 0) {
            nhv.aav(5, "SFInventoryManagerServer", "failBatchVerification() SourceItemGUID is empty.");
            return true;
        }
        for (int i = 0; i < fuv2.aigu.length; ++i) {
            if (fuv2.aigu[i] != null) continue;
            nhv.aav(5, "SFInventoryManagerServer", "failBatchVerification() SourceItemGUIDs[index: " + i + "] is null.");
            return true;
        }
        if (fuv2.aigv != null && fuv2.zbf == null) {
            nhv.aav(5, "SFInventoryManagerServer", "failBatchVerification() TargetContainerItemGUID is null.");
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private void aab(fuv fuv2) {
        void var4_15;
        cdi cdi2;
        if (this.aaa(fuv2)) {
            return;
        }
        fuv2.zbe = this.asw(fuv2.zbe);
        for (int i = 0; i < fuv2.aigu.length; ++i) {
            fuv2.aigu[i] = this.asw(fuv2.aigu[i]);
        }
        ceh ceh2 = null;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.ooh) {
            nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() CanPerformInventoryOperations is false.");
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
            this.aaa(fuv2, sFChatConstants$ChatNotificationType);
            return;
        }
        if (this.bcd(fuv2.aej().getNodeID())) {
            nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() The client needs a storagesession but doesn't have one.");
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_STORAGE_SESSION_FOUND;
            this.aaa(fuv2, sFChatConstants$ChatNotificationType);
            return;
        }
        if (this.ooy && !((cxd)this.oid).axv(fuv2.aej())) {
            nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() Permission check failed.");
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ACCESS_DENIED;
            this.aaa(fuv2, sFChatConstants$ChatNotificationType);
            return;
        }
        if (fuv2.aigv == null) {
            for (SFGUID sFGUID : fuv2.aigu) {
                if (this.asv(sFGUID)) continue;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
                this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                return;
            }
            this.ooj = this.MessageDelegator.fcs().TotalTime;
            this.ofh.aaa(fuv2.aej(), fuv2, false);
            this.aac(fuv2);
            return;
        }
        fuv2.aigv = this.asw(fuv2.aigv);
        fuv2.zbf = this.asw(fuv2.zbf);
        if (this.oid instanceof cux && !fuv2.aigv.equals(this.oox.getGUID()) && !this.aaa((cux)this.oid, fuv2.aigv)) {
            for (SFGUID sFGUID : fuv2.aigu) {
                if (!this.aac(this.ase(sFGUID))) continue;
                nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() Untradable item may only be moved to the personal bank.");
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
                this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                return;
            }
        }
        if (this.oid instanceof cux && !fuv2.aigv.equals(this.oox.getGUID())) {
            for (SFGUID sFGUID : fuv2.aigu) {
                if (!this.aad(this.ase(sFGUID))) continue;
                nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() Bound item may not leave its owner's inventory.");
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
                this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                return;
            }
        }
        if (fuv2.aigv.equals(this.oox.getGUID())) {
            if (fuv2.zbe.equals(fuv2.zbf)) {
                nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() SourceContainerItemGUID == TargetContainerItemGUID.");
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NEVER_MOVED;
                this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                return;
            }
            for (SFGUID sFGUID : fuv2.aigu) {
                if (!this.oox.abp(fuv2.zbf, sFGUID)) continue;
                nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() SourceItem is child of TargetContainerItem.");
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_CYCLIC_TREE_NOT_ALLOWED;
                this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                return;
            }
            for (SFGUID sFGUID : fuv2.aigu) {
                int n;
                int n2;
                cdi2 = this.oox.ase(sFGUID);
                ceh2 = this.oox.ary(fuv2.zbf);
                if (cdi2 == null) {
                    nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() SourceItem " + String.valueOf(sFGUID) + " was not found.");
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                    this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                    return;
                }
                if (ceh2 == null) {
                    nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() TargetContainerItem " + String.valueOf(fuv2.zbf) + " was not found.");
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                    this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                    return;
                }
                if (!cdi2.fnx() || (n2 = ceh2.fqo().fsb()) + (n = cdi2.fqo().fsc()) <= 5) continue;
                nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() Max depth of subtree is exceeded.");
                nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() TargetContainerDepth=" + n2 + " DepthOfSubTree=" + n);
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_DEPTH_EXCEEDED;
                this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                return;
            }
            boolean bl = this.abr(fuv2.zbe, fuv2.zbf);
            if (bl) {
                nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() Paperdoll inventory operation is blocked.");
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_PAPERDOLL_BLOCKED;
                this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                return;
            }
            if (this.fox()) {
                nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() General inventory operation is blocked.");
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                return;
            }
            this.ook = this.MessageDelegator.fcs().TotalTime;
        } else {
            for (SFGUID sFGUID : fuv2.aigu) {
                if (this.asv(sFGUID) || this.bvg(fuv2.aigv)) continue;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
                this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                return;
            }
            if (this.fox()) {
                nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() General inventory operation is blocked.");
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                this.aaa(fuv2, sFChatConstants$ChatNotificationType);
                return;
            }
            this.ook = this.MessageDelegator.fcs().TotalTime;
        }
        for (SFGUID sFGUID : fuv2.aigu) {
            cdi2 = this.oox.ase(sFGUID);
            if (cdi2 != null) continue;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
            this.aaa(fuv2, sFChatConstants$ChatNotificationType);
            return;
        }
        ceh2 = this.oox.ary(fuv2.zbf);
        if (ceh2 instanceof cdi && SFGamelogicInfo.sby().adz(((cdi)ceh2).getResourceType(), SFResourceConstants.urt)) {
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED;
            this.aaa(fuv2, sFChatConstants$ChatNotificationType);
            return;
        }
        Object var4_14 = null;
        if (this.oid instanceof cux) {
            cux cux2 = (cux)this.foq();
            for (SFGUID sFGUID : fuv2.aigu) {
                cdi cdi3 = this.ase(sFGUID);
                if (cdi3.getResourceType() != SFResourceConstants.ukv) continue;
                if (cux2 == null || cux2.hgs() == null) break;
                SFGUID sFGUID2 = cux2.hgs().bet().hag().fgb().getGUID();
                if (!sFGUID2.equals(fuv2.aigv)) continue;
                cec cec2 = (cec)this.fgb();
                cec2.abf(cdi3);
                if (var4_15 == null) {
                    ArrayList arrayList = ner.rzj();
                }
                var4_15.add(cdi3.getGUID());
            }
        }
        if (this.oid instanceof cxd) {
            cxd cxd2 = (cxd)this.oid;
            SFGUID sFGUID = cxd2.fah(fuv2.aej().getNodeID());
            if (sFGUID == null) {
                nhv.aav(5, "SFInventoryManagerServer", "handleBatchMoveRequestMessage() SessionHandlerGUID is null for nodeID " + fuv2.aej().getNodeID());
                assert (false);
                return;
            }
            fuv2.dgh = net.bmt(sFGUID);
        }
        if (var4_15 != null && !var4_15.isEmpty()) {
            List<SFGUID> list = Arrays.asList(fuv2.aigu);
            list.removeAll((Collection<?>)var4_15);
            fuv2.aigu = list.toArray(new SFGUID[0]);
        }
        this.ofh.aaa(fuv2.aej(), fuv2, false);
    }

    private void aaa(fuv fuv2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        fuw fuw2 = (fuw)this.MessageDelegator.aap(8013, this.GUID, fuv2.aej());
        fuw2.aigw = false;
        fuw2.zbe = fuv2.zbe;
        fuw2.aigu = fuv2.aigu;
        fuw2.zbf = fuv2.zbf;
        fuw2.nhn = fuv2.nhn;
        if (sFChatConstants$ChatNotificationType == null) {
            fuw2.aak(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
        } else {
            fuw2.aak(sFChatConstants$ChatNotificationType);
        }
        this.MessageDelegator.abd(fuw2);
    }

    private boolean aac(ceh ceh2) {
        if (ceh2 == null) {
            return false;
        }
        if (ceh2 instanceof cdi && SFResourceConstants.erl(((cdi)ceh2).getResourceType())) {
            return true;
        }
        if (ceh2.fqo() != null && ceh2.fqo().frx()) {
            for (cem cem2 : ceh2.fqo().frv()) {
                if (!this.aac(cem2.frw())) continue;
                return true;
            }
        }
        return false;
    }

    private boolean aad(ceh ceh2) {
        int n;
        if (ceh2 == null) {
            return false;
        }
        if (ceh2 instanceof cdi && SFResourceConstants.fdk(n = ((cdi)ceh2).getResourceType()) && !SFResourceConstants.erl(n)) {
            return true;
        }
        if (ceh2.fqo() != null && ceh2.fqo().frx()) {
            for (cem cem2 : ceh2.fqo().frv()) {
                if (!this.aad(cem2.frw())) continue;
                return true;
            }
        }
        return false;
    }

    private boolean aaa(cux cux2, SFGUID sFGUID) {
        if (sFGUID == null || cux2.hgs() == null) {
            return false;
        }
        if (cux2.hgs().bet() != null && cux2.hgs().bet().hag() != null && cux2.hgs().bet().hag().fgb() != null && cux2.hgs().bet().hag().fgb().getGUID().equals(sFGUID)) {
            return true;
        }
        return cux2.hgs().beu() != null && cux2.hgs().beu().hag() != null && cux2.hgs().beu().hag().fgb() != null && cux2.hgs().beu().hag().fgb().getGUID().equals(sFGUID);
    }

    private boolean bvg(SFGUID sFGUID) {
        if (sFGUID == null || !(this.oid instanceof cxg)) {
            return false;
        }
        SFSessionObjectPlayer sFSessionObjectPlayer = ((cxg)this.oid).bxz();
        if (sFSessionObjectPlayer == null || sFSessionObjectPlayer.bes() == null) {
            return false;
        }
        cux cux2 = sFSessionObjectPlayer.bes().axi();
        if (cux2 == null || cux2.hag() == null || cux2.hag().fgb() == null) {
            return false;
        }
        return sFGUID.equals(cux2.hag().fgb().getGUID());
    }

    private void aaf(fvw fvw2) {
        cux cux2;
        Object object;
        if (fvw2.zbe == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() SourceContainerItemGUID is null.");
            return;
        }
        if (fvw2.ahxo == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() SourceItemGUID is null.");
            return;
        }
        if (fvw2.aigv != null && fvw2.zbf == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() TargetContainerItemGUID is null.");
            return;
        }
        fvw2.zbe = this.asw(fvw2.zbe);
        fvw2.ahxo = this.asw(fvw2.ahxo);
        boolean bl = false;
        boolean bl2 = false;
        cdi cdi2 = null;
        ceh ceh2 = null;
        boolean bl3 = true;
        boolean bl4 = false;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.ooh) {
            nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() CanPerformInventoryOperations is false.");
            bl3 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else if (this.bcd(fvw2.aej().getNodeID())) {
            nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() The client needs a storagesession but doesn't have one.");
            bl3 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_STORAGE_SESSION_FOUND;
        } else if (this.ooy && !((cxd)this.oid).axv(fvw2.aej())) {
            nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() Permission check failed.");
            bl3 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ACCESS_DENIED;
        } else if (fvw2.aigv == null) {
            var9_9 = this.ase(fvw2.ahxo);
            if (var9_9 != null && SFGamelogicInfo.sby().adz(var9_9.getResourceType(), SFResourceConstants.vaj) && (object = var9_9.adi(1264)) != null && ((afx)object).aop() >= 0) {
                bl4 = true;
            }
            if (!(bl3 = this.asv(fvw2.ahxo))) {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
            } else if (fvw2.aihz && this.fot()) {
                nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() Delete inventory operation is blocked.");
                bl3 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DELETE_BLOCKED;
            } else {
                this.ooj = this.MessageDelegator.fcs().TotalTime;
            }
        } else {
            fvw2.aigv = this.asw(fvw2.aigv);
            fvw2.zbf = this.asw(fvw2.zbf);
            if (fvw2.aihx != null) {
                fvw2.aihx = this.asw(fvw2.aihx);
            }
            if (fvw2.aigv.equals(this.oox.getGUID())) {
                int n;
                if (fvw2.zbe.equals(fvw2.zbf)) {
                    if (this.oox.fmi().abt(fvw2.zbe, fvw2.ahxo)) {
                        fvb fvb2 = (fvb)this.MessageDelegator.aap(7985, this.GUID, this.GUID);
                        fvb2.ili = fvw2.ahxo;
                        fvb2.ork = fvw2.ork;
                        this.aaa(fvb2);
                        return;
                    }
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() SourceContainerItemGUID == TargetContainerItemGUID.");
                    bl3 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NEVER_MOVED;
                } else if (this.oox.abp(fvw2.zbf, fvw2.ahxo)) {
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() SourceItem is child of TargetContainerItem.");
                    bl3 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_CYCLIC_TREE_NOT_ALLOWED;
                } else {
                    int n2;
                    cdi2 = this.oox.ase(fvw2.ahxo);
                    ceh2 = this.oox.ary(fvw2.zbf);
                    if (cdi2 == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() SourceItem " + String.valueOf(fvw2.ahxo) + " was not found.");
                        bl3 = false;
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                    } else if (ceh2 == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() TargetContainerItem " + String.valueOf(fvw2.zbf) + " was not found.");
                        bl3 = false;
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                    } else if (cdi2.fnx() && (n = ceh2.fqo().fsb()) + (n2 = cdi2.fqo().fsc()) > 5) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() Max depth of subtree is exceeded.");
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() TargetContainerDepth=" + n + " DepthOfSubTree=" + n2);
                        bl3 = false;
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_DEPTH_EXCEEDED;
                    }
                }
                if (bl3) {
                    n = this.abr(fvw2.zbe, fvw2.zbf);
                    if (n != 0) {
                        if (this.aas(cdi2)) {
                            nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() Paperdoll inventory operation is blocked.");
                            bl3 = false;
                            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_PAPERDOLL_BLOCKED;
                        } else {
                            this.ool = this.MessageDelegator.fcs().TotalTime;
                            if (this.aaa(cdi2, ceh2)) {
                                this.oom = this.ool;
                            }
                            if (this.oof != null && cdi2 != null && SFResourceConstants.bvd(cdi2.getResourceType())) {
                                if (cdi2.dpb()) {
                                    if (this.oof.aan(cdi2)) {
                                        bl2 = true;
                                    } else {
                                        nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() Item can't be detached.");
                                        bl3 = false;
                                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DETACH_ARMOR_BLOCKED;
                                    }
                                } else if (ceh2 instanceof cew) {
                                    if (this.oof.aam(cdi2)) {
                                        bl = true;
                                    } else {
                                        nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() Item can't be attached.");
                                        bl3 = false;
                                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_ATTACH_ARMOR_BLOCKED;
                                    }
                                }
                            }
                        }
                    } else if (fvw2.aiia) {
                        if (fvw2.aihz && this.fou()) {
                            nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() Item Drop operation is blocked");
                            bl3 = false;
                            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DROP_BLOCKED;
                        } else if (fvw2.aihz && this.fov()) {
                            nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() Item Drop operation is blocked");
                            bl3 = false;
                            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DROP_LIMIT_EXCEDED;
                        }
                    } else if (fvw2.aihz && this.fox()) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() General inventory operation is blocked.");
                        bl3 = false;
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                    } else {
                        this.ook = this.MessageDelegator.fcs().TotalTime;
                    }
                }
            } else {
                cdi2 = this.oox.ase(fvw2.ahxo);
                var9_9 = this.oox.ary(fvw2.zbe);
                if (cdi2 == null) {
                    bl3 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                } else if (var9_9 instanceof cdi || cdi2.fnx()) {
                    if (!this.ooi) {
                        bl3 = false;
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
                    }
                } else {
                    boolean bl5 = bl3 = this.asv(fvw2.ahxo) || this.bvg(fvw2.aigv);
                }
                if (!bl3) {
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
                } else if (fvw2.aihz && this.fox()) {
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() General inventory operation is blocked.");
                    bl3 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                } else {
                    this.ook = this.MessageDelegator.fcs().TotalTime;
                }
            }
        }
        cdi2 = this.oox.ase(fvw2.ahxo);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() SourceItem " + String.valueOf(fvw2.ahxo) + " was not found.");
            bl3 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
        } else {
            ceh2 = this.oox.ary(fvw2.zbf);
            if (ceh2 instanceof cdi) {
                if (SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.vfy)) {
                    bl3 = false;
                } else {
                    int n = ((cdi)ceh2).getResourceType();
                    if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.urt)) {
                        bl3 = SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.vaj);
                    }
                }
            }
        }
        if (bl3 && cdi2 != null && this.oid instanceof cux && this.aac(cdi2)) {
            boolean bl6 = false;
            if (fvw2.aigv == null && !fvw2.aiia) {
                bl6 = true;
            } else if (fvw2.aigv != null && fvw2.aigv.equals(this.oox.getGUID())) {
                bl6 = true;
            } else if (this.aaa((cux)this.oid, fvw2.aigv)) {
                bl6 = true;
            }
            if (!bl6) {
                nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() Untradable item " + String.valueOf(cdi2.getGUID()) + " may only be moved to the personal bank.");
                bl3 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
            }
        }
        if (bl3 && cdi2 != null && this.oid instanceof cux && this.aad(cdi2)) {
            boolean bl7 = false;
            if (fvw2.aigv == null && !fvw2.aiia) {
                bl7 = true;
            } else if (fvw2.aigv != null && fvw2.aigv.equals(this.oox.getGUID())) {
                bl7 = true;
            }
            if (!bl7) {
                nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() Bound item " + String.valueOf(cdi2.getGUID()) + " may not leave its owner's inventory.");
                bl3 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
            }
        }
        if (bl3 && this.oid instanceof cux && cdi2.getResourceType() == SFResourceConstants.ukv && (cux2 = (cux)this.foq()) != null && cux2.hgs() != null && ((SFGUID)(object = cux2.hgs().bet().hag().fgb().getGUID())).equals(fvw2.aigv)) {
            fvw2.aiib = true;
        }
        if ((fvw2.aiia || fvw2.aiib) && (this.oox.fmj().asq(fvw2.ahxo) || this.oox.fmj().asr(fvw2.ahxo))) {
            bl3 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_REMOVE_COULD_NOT_BE_LOCKED;
        }
        if (!bl3) {
            fvx fvx2 = (fvx)this.MessageDelegator.aap(7961, this.GUID, fvw2.aej());
            fvx2.aigw = false;
            fvx2.zbe = fvw2.zbe;
            fvx2.ahxo = fvw2.ahxo;
            fvx2.zbf = fvw2.zbf;
            fvx2.nhn = fvw2.nhn;
            if (sFChatConstants$ChatNotificationType == null) {
                fvx2.aak(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                fvx2.aak(sFChatConstants$ChatNotificationType);
            }
            this.MessageDelegator.abd(fvx2);
            return;
        }
        if (this.oid instanceof cxd) {
            cxd cxd2 = (cxd)this.oid;
            object = cxd2.fah(fvw2.aej().getNodeID());
            if (object == null) {
                nhv.aav(5, "SFInventoryManagerServer", "handleItemMoveRequest() SessionHandlerGUID is null for nodeID " + fvw2.aej().getNodeID());
                assert (false);
                return;
            }
            fvw2.dgh = net.bmt((SFGUID)object);
        }
        if (fvw2.aiib) {
            cec cec2 = (cec)this.fgb();
            cec2.abf(cdi2);
            return;
        }
        if (fvw2.aiia) {
            cux cux3 = null;
            if (this.foq() instanceof cux) {
                cux3 = (cux)this.foq();
            }
            if (cux3 == null) {
                return;
            }
            object = cux3.hgs();
            if (object == null) {
                return;
            }
            this.aag(fvw2);
            ((SFSessionObjectPlayer)object).receiveMessage(fvw2);
            return;
        }
        if (bl || bl2) {
            boolean bl8 = ((cuu)this.oid).hfl().ijq();
            object = ((cuu)this.oid).gvx().acz(4102);
            boolean bl9 = false;
            if (object != null) {
                bl9 = ((afs)object).aoa();
            }
            if (!bl9 && bl8) {
                bl = false;
                bl2 = false;
                this.oof.aac(fvw2);
            }
        }
        if (bl) {
            this.oof.aaa(fvw2, cdi2);
        } else if (bl2) {
            this.oof.aab(fvw2, cdi2);
        } else {
            this.ofh.aaa(fvw2.aej(), fvw2, bl4);
            if (this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_LOOT_DROPPED_ITEM && ceh2 == null) {
                this.aag(fvw2);
            } else if (this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER) {
                this.aaa(fvw2.aej().getNodeID(), fvw2.ahxo, fvw2.zbf, this.oox.fqd(), 0);
                this.aac(fvw2.aej().getNodeID(), fvw2.ahxo, fvw2.zbf, 0);
                this.aad(fvw2.aej().getNodeID(), fvw2.ahxo, fvw2.zbf, 0);
                this.aab(fvw2.aej().getNodeID(), fvw2.ahxo, fvw2.zbf, 0);
            } else if (this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER) {
                this.aab(fvw2.aej().getNodeID(), fvw2.ahxo, fvw2.zbf, this.oox.fqd(), 0);
                this.aac(fvw2.aej().getNodeID(), fvw2.ahxo, fvw2.zbf, 0);
            } else if (this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_FISH_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_SHIP_FLOATING_STRONG_BOX) {
                this.aaa(fvw2.ahxo, fvw2.zbf, this.oox.fmg());
            } else if (fvw2.aigv == null) {
                this.abs(fvw2.ahxo, fvw2.zbe);
            }
        }
    }

    private String aaw(cdi cdi2) {
        return this.aab(cdi2, 0);
    }

    private String aab(cdi cdi2, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = cdi2.byd();
        if (n > 0) {
            n2 = n;
        }
        if (cdi2.fnx()) {
            stringBuilder.append(cdi2.getResourceName()).append(":").append(n2).append("|").append(cdi2.fnv()).append(",");
        } else {
            stringBuilder.append(cdi2.getResourceName()).append(":").append(n2).append(",");
        }
        if (cdi2.fqo().frx() && cdi2.fnx()) {
            HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
            for (cem object : cdi2.fqo().frv()) {
                cdi cdi3 = (cdi)object.frw();
                if (cdi3.fnx()) {
                    stringBuilder.append(this.aaw(cdi3));
                    continue;
                }
                if (hashMap.containsKey(cdi3.getResourceName())) {
                    hashMap.put(cdi3.getResourceName(), (Integer)hashMap.get(cdi3.getResourceName()) + cdi3.byd());
                    continue;
                }
                hashMap.put(cdi3.getResourceName(), cdi3.byd());
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                stringBuilder.append((String)entry.getKey()).append(":").append(entry.getValue()).append(",");
            }
        }
        return stringBuilder.toString();
    }

    private void aag(fvw fvw2) {
        if (fvw2.ahxo == null || fvw2.zbe == null) {
            return;
        }
        cdi cdi2 = this.ase(fvw2.ahxo);
        if (cdi2 == null) {
            return;
        }
        String string = this.aaw(cdi2);
        int n = 0;
        int n2 = 0;
        if (fvw2.aiia) {
            n = fvw2.zbe.getObjectSpaceGUID();
            n2 = 1;
        } else if (fvw2.zbf != null) {
            n = fvw2.zbf.getObjectSpaceGUID();
            n2 = 2;
        }
        String string2 = "INSERT INTO ground_item_log(CharacterID, Type, Items) values(" + n + ", " + n2 + ", " + ebq.aoj(string) + ")";
        this.ale(string2);
    }

    private void aab(int n, SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        if (sFGUID2 == null || !(this.oid instanceof cxf)) {
            return;
        }
        if (this.ase(sFGUID2) != null) {
            return;
        }
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            return;
        }
        int n3 = this.abp(n, sFGUID2);
        if (n3 < 50000 || n3 >= 0x100000) {
            return;
        }
        if (this.cnle == null) {
            this.cnle = new HashSet();
        }
        if (!this.cnle.add(sFGUID)) {
            return;
        }
        int n4 = ((cxf)this.oid).hnk();
        if (!kwv.amo(n4, cdi2.getResourceType())) {
            return;
        }
        SFGUID sFGUID3 = net.dwn(n3);
        if (sFGUID3 == null) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, sFGUID3);
        feg2.rjq = 147;
        feg2.agzz = cdi2.getResourceType();
        feg2.agzy = n4 + ":" + Math.max(1, cdi2.byd());
        this.MessageDelegator.abd(feg2);
    }

    private int abp(int n, SFGUID sFGUID) {
        SFGUID sFGUID2;
        if (this.oid instanceof cxj && (sFGUID2 = ((cxj)this.oid).fah(n)) != null) {
            return sFGUID2.getObjectSpaceGUID();
        }
        return sFGUID != null ? sFGUID.getObjectSpaceGUID() : 0;
    }

    private void aac(int n, SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        int n3;
        SFGUID sFGUID3;
        if (sFGUID2 == null) {
            return;
        }
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            return;
        }
        String string = SFResourceConstants.brt(cdi2.getResourceType());
        if (string == null) {
            string = cdi2.getResourceName();
        }
        if ((sFGUID3 = net.dwn(n3 = this.abp(n, sFGUID2))) == null) {
            return;
        }
        qpg qpg2 = (qpg)this.MessageDelegator.aap(17958, this.GUID, sFGUID3);
        qpg2.cgxl = 0;
        qpg2.axzb = string;
        qpg2.gjm = n2 > 0 ? n2 : Math.max(1, cdi2.byd());
        this.MessageDelegator.abd(qpg2);
    }

    private void aad(int n, SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        if (sFGUID2 == null || !(this.oid instanceof cxf)) {
            return;
        }
        if (this.ase(sFGUID2) != null) {
            return;
        }
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            return;
        }
        int n3 = cdi2.getResourceType();
        if (!pzo.exj(n3)) {
            return;
        }
        int n4 = n2 > 0 ? n2 : Math.max(1, cdi2.byd());
        int n5 = ((cxf)this.oid).ant(n3, n4);
        if (n5 <= 0) {
            return;
        }
        SFGUID sFGUID3 = net.dwn(this.abp(n, sFGUID2));
        if (sFGUID3 == null) {
            return;
        }
        int n6 = Math.min(n5, 100);
        for (int i = 0; i < n6; ++i) {
            qak qak2 = (qak)this.MessageDelegator.aap(34561, this.GUID, sFGUID3);
            qak2.anq = n3;
            this.MessageDelegator.abd(qak2);
        }
    }

    private void aaa(int n, SFGUID sFGUID, SFGUID sFGUID2, String string, int n2) {
        if (sFGUID == null) {
            return;
        }
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            return;
        }
        String string2 = this.aab(cdi2, n2);
        int n3 = this.abp(n, sFGUID2);
        String string3 = "INSERT INTO monster_corpse_log (`CharacterID`,`Monster`,`Items`) Values(" + n3 + "," + SFStatsDatabaseObject.aoj(string) + "," + SFStatsDatabaseObject.aoj(string2) + ")";
        this.ale(string3);
    }

    private void aab(int n, SFGUID sFGUID, SFGUID sFGUID2, String string, int n2) {
        if (sFGUID == null) {
            return;
        }
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            return;
        }
        String string2 = this.aab(cdi2, n2);
        int n3 = this.abp(n, sFGUID2);
        String string3 = "INSERT INTO player_corpse_log(CharacterID, CorpseName, Items) values(" + n3 + ", " + ebq.aoj(string) + ", " + ebq.aoj(string2) + ")";
        this.ale(string3);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        this.aaa(sFGUID, sFGUID2, sFInventoryConstants$InventoryType, 0);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, int n) {
        if (sFGUID == null) {
            return;
        }
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            return;
        }
        String string = this.aab(cdi2, n);
        int n2 = 0;
        if (sFGUID2 != null) {
            n2 = sFGUID2.getObjectSpaceGUID();
        }
        String string2 = "INSERT INTO strongbox_log(CharacterID, Type, Items) values(" + n2 + ", " + ebq.aoj(sFInventoryConstants$InventoryType.toString()) + ", " + ebq.aoj(string) + ")";
        this.ale(string2);
    }

    private void abs(SFGUID sFGUID, SFGUID sFGUID2) {
        this.aaf(sFGUID, sFGUID2, 0);
    }

    private void aaf(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        if (sFGUID == null) {
            return;
        }
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            return;
        }
        String string = this.aab(cdi2, n);
        int n2 = 0;
        if (sFGUID2 != null) {
            n2 = sFGUID2.getObjectSpaceGUID();
        }
        String string2 = "INSERT INTO trash_log(CharacterID, Items) values(" + n2 + ", " + ebq.aoj(string) + ")";
        this.ale(string2);
    }

    private void aac(fuv fuv2) {
        int n;
        if (fuv2.aigu.length <= 0 || fuv2.zbe == null) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (int i = 0; i < fuv2.aigu.length; ++i) {
            cdi object = this.ase(fuv2.aigu[i]);
            if (object == null) continue;
            if (object.fnx()) {
                stringBuilder.append(this.aaw(object));
                continue;
            }
            if (hashMap.containsKey(object.getResourceName())) {
                hashMap.put(object.getResourceName(), (Integer)hashMap.get(object.getResourceName()) + object.byd());
                continue;
            }
            hashMap.put(object.getResourceName(), object.byd());
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            stringBuilder.append((String)entry.getKey() + ":" + String.valueOf(entry.getValue()) + ",");
        }
        String string = stringBuilder.toString();
        boolean bl = false;
        if (fuv2.zbe != null) {
            n = fuv2.zbe.getObjectSpaceGUID();
        }
        String string2 = "INSERT INTO trash_log(CharacterID, Items) values(" + n + ", " + ebq.aoj(string) + ")";
        this.ale(string2);
    }

    private void ale(String string) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(861337);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(fwb fwb2) {
        Object object;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType;
        boolean bl;
        cdi cdi2;
        block105: {
            block103: {
                block108: {
                    block107: {
                        block106: {
                            block104: {
                                if (fwb2.zbe == null) {
                                    nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() SourceContainerItemGUID is null.");
                                    return;
                                }
                                if (fwb2.rjq != 32) {
                                    if (fwb2.ahxo == null) {
                                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() SourceItemGUID is null.");
                                        return;
                                    }
                                } else if (fwb2.aiin == null) {
                                    nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() sourceItemGUIDs[] is null.");
                                    return;
                                }
                                fwb2.zbe = this.asw(fwb2.zbe);
                                if (fwb2.rjq == 32) {
                                    for (int i = 0; i < fwb2.aiin.length; ++i) {
                                        fwb2.aiin[i] = this.asw(fwb2.aiin[i]);
                                    }
                                } else {
                                    fwb2.ahxo = this.asw(fwb2.ahxo);
                                }
                                cdi2 = null;
                                bl = true;
                                sFChatConstants$ChatNotificationType = null;
                                if (fwb2.rjq == 32) break block103;
                                cdi2 = (cdi)this.oox.ary(fwb2.ahxo);
                                if (this.ooh) break block104;
                                nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() CanPerformInventoryOperations is false.");
                                bl = false;
                                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
                                break block105;
                            }
                            if (!this.bcd(fwb2.aej().getNodeID())) break block106;
                            nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() The client needs a storagesession but doesn't have one.");
                            bl = false;
                            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_STORAGE_SESSION_FOUND;
                            break block105;
                        }
                        if (!this.ooy || ((cxd)this.oid).axv(fwb2.aej())) break block107;
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() Permission check failed.");
                        bl = false;
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ACCESS_DENIED;
                        break block105;
                    }
                    if (cdi2 != null) break block108;
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() SourceItem " + String.valueOf(fwb2.ahxo) + " was not found.");
                    bl = false;
                    break block105;
                }
                if (cdi2.fnz()) break block105;
                nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() Item " + String.valueOf(fwb2.ahxo) + " is not stackable.");
                bl = false;
                break block105;
            }
            if (!this.ooh) {
                nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() CanPerformInventoryOperations is false.");
                bl = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
            } else if (this.bcd(fwb2.aej().getNodeID())) {
                nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() The client needs a storagesession but doesn't have one.");
                bl = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_STORAGE_SESSION_FOUND;
            } else if (this.ooy && !((cxd)this.oid).axv(fwb2.aej())) {
                nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() Permission check failed.");
                bl = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ACCESS_DENIED;
            } else {
                for (int i = 0; i < fwb2.aiin.length; ++i) {
                    SFGUID sFGUID = fwb2.aiin[i];
                    cdi2 = (cdi)this.oox.ary(sFGUID);
                    if (cdi2 == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(MERGE_ALL) SourceItem " + String.valueOf(fwb2.ahxo) + " was not found.");
                        bl = false;
                        continue;
                    }
                    if (cdi2.fnz()) continue;
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(MERGE_ALL) Item " + String.valueOf(fwb2.ahxo) + " is not stackable.");
                    bl = false;
                }
            }
        }
        if (bl) {
            switch (fwb2.rjq) {
                case 1: {
                    if (fwb2.aigv == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(MERGE) TargetInventoryGUID is null.");
                        bl = false;
                    } else if (fwb2.zbf == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(MERGE) TargetContainerItemGUID is null.");
                        bl = false;
                    } else if (fwb2.aiip == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(MERGE) TargetItemGUID is null.");
                        bl = false;
                    } else if (fwb2.aiip.equals(fwb2.ahxo)) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(MERGE) SourceItem and TargetItem are the same.");
                        bl = false;
                    }
                    fwb2.aigv = this.asw(fwb2.aigv);
                    fwb2.zbf = this.asw(fwb2.zbf);
                    fwb2.aiip = this.asw(fwb2.aiip);
                    break;
                }
                case 32: {
                    if (fwb2.aigv == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(MERGE_ALL) TargetInventoryGUID is null.");
                        bl = false;
                    } else if (fwb2.zbf == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(MERGE_ALL) TargetContainerItemGUID is null.");
                        bl = false;
                    } else if (fwb2.aiip == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(MERGE_ALL) TargetItemGUID is null.");
                        bl = false;
                    }
                    if (bl) {
                        SFGUID[] sFGUIDArray = fwb2.aiin;
                        int n = sFGUIDArray.length;
                        for (int i = 0; i < n; ++i) {
                            SFGUID sFGUID = sFGUIDArray[i];
                            if (!fwb2.aiip.equals(sFGUID)) continue;
                            nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(MERGE_ALL) sourceItemGUIDs contains TargetItemGUID.");
                            bl = false;
                        }
                    }
                    fwb2.aigv = this.asw(fwb2.aigv);
                    fwb2.zbf = this.asw(fwb2.zbf);
                    fwb2.aiip = this.asw(fwb2.aiip);
                    break;
                }
                case 64: {
                    if (fwb2.aiio <= 0) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT and EQUIP) SourceItemNewQuantity is invalid.");
                        bl = false;
                        break;
                    }
                    if (fwb2.aiio >= cdi2.byd()) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT and EQUIP) SourceItemNewQuantity >= SourceItem.Quantity.");
                        bl = false;
                        break;
                    }
                    if (fwb2.zbi <= 0) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT and EQUIP) SplitQuantity is invalid.");
                        bl = false;
                        break;
                    }
                    if (fwb2.zbi >= cdi2.byd()) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT and EQUIP) SplitQuantity is invalid.");
                        bl = false;
                        break;
                    }
                    if (fwb2.aigv == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT and EQUIP) TargetInventoryGUID is null.");
                        bl = false;
                        break;
                    }
                    if (fwb2.zbf == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT and EQUIP) TargetContainerItemGUID is null.");
                        bl = false;
                        break;
                    }
                    fwb2.aigv = this.asw(fwb2.aigv);
                    fwb2.zbf = this.asw(fwb2.zbf);
                    if (fwb2.aiiq != null) {
                        fwb2.aiiq = this.asw(fwb2.aiiq);
                    }
                    if (!this.oox.getGUID().equals(fwb2.aigv)) break;
                    if (this.oox.fmi().atp(fwb2.zbf) && fwb2.ork < 0) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT and EQUIP) SlotNumber is not specified.");
                        bl = false;
                        break;
                    }
                    if (this.bcb(this.oox.fmi().fqr().size())) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT and EQUIP) Max number of items in inventory is reached.");
                        bl = false;
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_NUMBER_OF_ITEMS_EXCEEDED;
                        break;
                    }
                    if (!this.bcb(this.oox.fmk().atb(fwb2.ahxo))) break;
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT and EQUIP) Max number of equal items in inventory is reached.");
                    bl = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_NUMBER_OF_EQUAL_ITEMS_EXCEEDED;
                    break;
                }
                case 2: 
                case 16: {
                    if (fwb2.aiio <= 0) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT) SourceItemNewQuantity is invalid.");
                        bl = false;
                        break;
                    }
                    if (fwb2.aiio >= cdi2.byd()) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT) SourceItemNewQuantity >= SourceItem.Quantity.");
                        bl = false;
                        break;
                    }
                    if (fwb2.zbi <= 0) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT) SplitQuantity is invalid.");
                        bl = false;
                        break;
                    }
                    if (fwb2.zbi >= cdi2.byd()) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT) SplitQuantity is invalid.");
                        bl = false;
                        break;
                    }
                    if (fwb2.aigv == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT) TargetInventoryGUID is null.");
                        bl = false;
                        break;
                    }
                    if (fwb2.zbf == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT) TargetContainerItemGUID is null.");
                        bl = false;
                        break;
                    }
                    fwb2.aigv = this.asw(fwb2.aigv);
                    fwb2.zbf = this.asw(fwb2.zbf);
                    if (fwb2.aiiq != null) {
                        fwb2.aiiq = this.asw(fwb2.aiiq);
                    }
                    if (!this.oox.getGUID().equals(fwb2.aigv)) break;
                    if (this.oox.fmi().atp(fwb2.zbf) && fwb2.ork < 0) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT) SlotNumber is not specified.");
                        bl = false;
                        break;
                    }
                    if (this.bcb(this.oox.fmi().fqr().size())) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT) Max number of items in inventory is reached.");
                        bl = false;
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_NUMBER_OF_ITEMS_EXCEEDED;
                        break;
                    }
                    if (this.oox.fmk().atb(fwb2.ahxo) < 999) break;
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT) Max number of equal items in inventory is reached.");
                    bl = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_NUMBER_OF_EQUAL_ITEMS_EXCEEDED;
                    break;
                }
                case 4: {
                    if (fwb2.aiio <= 0) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT_AND_DROP) SourceItemNewQuantity is invalid.");
                        bl = false;
                        break;
                    }
                    if (fwb2.aiio < cdi2.byd()) break;
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT_AND_DROP) SourceItemNewQuantity >= SourceItem.Quantity.");
                    bl = false;
                    break;
                }
                case 8: {
                    if (fwb2.aiio <= 0) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItemNewQuantity is invalid.");
                        bl = false;
                    } else if (fwb2.aiio >= cdi2.byd()) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItemNewQuantity >= SourceItem.Quantity.");
                        bl = false;
                    } else if (fwb2.zbi <= 0) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SplitQuantity is invalid.");
                        bl = false;
                    } else if (fwb2.zbi >= cdi2.byd()) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SplitQuantity is invalid.");
                        bl = false;
                    } else if (fwb2.aigv == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetInventoryGUID is null.");
                        bl = false;
                    } else if (fwb2.zbf == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetContainerItemGUID is null.");
                        bl = false;
                    } else if (fwb2.aiip == null) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetItemGUID is null.");
                        bl = false;
                    } else if (fwb2.aiip.equals(fwb2.ahxo)) {
                        nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItem and TargetItem are the same.");
                        bl = false;
                    }
                    fwb2.aigv = this.asw(fwb2.aigv);
                    fwb2.zbf = this.asw(fwb2.zbf);
                    fwb2.aiip = this.asw(fwb2.aiip);
                    break;
                }
                default: {
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() Invalid operationtype provided: " + fwb2.rjq);
                    bl = false;
                }
            }
        }
        switch (fwb2.rjq) {
            case 1: 
            case 2: 
            case 8: 
            case 32: 
            case 64: {
                if (this.fox()) {
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() General inventory operation is blocked.");
                    bl = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                    break;
                }
                this.ook = this.MessageDelegator.fcs().TotalTime;
                break;
            }
            case 4: {
                if (this.fot()) {
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() Delete inventory operation is blocked.");
                    bl = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DELETE_BLOCKED;
                    break;
                }
                this.ooj = this.MessageDelegator.fcs().TotalTime;
                break;
            }
            case 16: {
                this.oon = this.MessageDelegator.fcs().TotalTime;
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() Invalid operationtype provided: " + fwb2.rjq);
                bl = false;
            }
        }
        if (fwb2.rjq == 32) {
            for (SFGUID sFGUID : fwb2.aiin) {
                cdi2 = this.oox.ase(sFGUID);
                ceh ceh2 = this.oox.ary(fwb2.zbe);
                if (cdi2 == null) {
                    bl = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                } else {
                    if (!(ceh2 instanceof cdi) && !cdi2.fnx() || this.ooi) continue;
                    bl = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
                }
                break;
            }
        } else {
            cdi2 = this.oox.ase(fwb2.ahxo);
            object = this.oox.ary(fwb2.zbe);
            if (cdi2 == null) {
                bl = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
            } else if ((object instanceof cdi || cdi2.fnx()) && !this.ooi) {
                bl = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
            }
        }
        if (bl) {
            if (this.oid instanceof cxd) {
                object = (cxd)this.oid;
                SFGUID sFGUID = ((cxj)object).fah(fwb2.aej().getNodeID());
                if (sFGUID == null) {
                    nhv.aav(5, "SFInventoryManagerServer", "handleItemSplitAndMergeRequest() SessionHandlerGUID is null for nodeID " + fwb2.aej().getNodeID());
                    return;
                }
                fwb2.dgh = net.bmt(sFGUID);
            }
            this.ofh.aaa(fwb2.aej(), fwb2);
            if (this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER) {
                this.aaa(fwb2.aej().getNodeID(), fwb2.ahxo, fwb2.zbf, this.oox.fqd(), fwb2.zbi);
                this.aac(fwb2.aej().getNodeID(), fwb2.ahxo, fwb2.zbf, fwb2.zbi);
                this.aad(fwb2.aej().getNodeID(), fwb2.ahxo, fwb2.zbf, fwb2.zbi);
                this.aab(fwb2.aej().getNodeID(), fwb2.ahxo, fwb2.zbf, fwb2.zbi);
            } else if (this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_LOOT_PLAYER) {
                this.aab(fwb2.aej().getNodeID(), fwb2.ahxo, fwb2.zbf, this.oox.fqd(), fwb2.zbi);
                this.aac(fwb2.aej().getNodeID(), fwb2.ahxo, fwb2.zbf, fwb2.zbi);
            } else if (this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_PERSONAL_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_PARTY_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_CLAN_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_SHIP_FISH_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX || this.oox.fmg() == SFInventoryConstants$InventoryType.INVENTORY_SHIP_FLOATING_STRONG_BOX) {
                this.aaa(fwb2.ahxo, fwb2.zbf, this.oox.fmg(), fwb2.zbi);
            } else if (fwb2.aigv == null) {
                this.aaf(fwb2.ahxo, fwb2.zbe, fwb2.zbi);
            }
        } else if (fwb2.rjq != 32) {
            object = (fwc)this.MessageDelegator.aap(7970, this.GUID, fwb2.aej());
            this.MessageDelegator.aab(fwb2, (SFMessageBase)object);
            ((fwc)object).rjq = fwb2.rjq;
            ((fwc)object).aigw = false;
            ((fwc)object).zbe = fwb2.zbe;
            ((fwc)object).ahxo = fwb2.ahxo;
            ((fwc)object).zbf = fwb2.zbf;
            ((fwc)object).aiip = fwb2.aiip;
            if (sFChatConstants$ChatNotificationType == null) {
                ((fwc)object).aak(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                ((fwc)object).aak(sFChatConstants$ChatNotificationType);
            }
            this.MessageDelegator.abd((SFMessageBase)object);
        }
    }

    private boolean bcb(int n) {
        int n2 = SFInventoryConstants.omm;
        if (this.oox.fmg().equals(SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION)) {
            nhv.aav(5, "SFInventoryManagerServer", "exceedsQuantity() Need to identify the InventoryOwner");
            return true;
        }
        if (this.oox.fmg().equals(SFInventoryConstants$InventoryType.INVENTORY_BANK)) {
            cxg cxg2 = (cxg)this.foq();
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

    private boolean bcd(int n) {
        if (this.oid instanceof cxj) {
            return ((cxj)this.oid).blk(n) == null;
        }
        return false;
    }
}


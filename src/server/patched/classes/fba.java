// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class fba
extends exn
implements luj {
    private gxu fUd = null;
    private iop fUe = null;
    private boolean fUf = false;
    private List fUg = null;

    @Override
    public final kna rK() {
        return this.fUd;
    }

    public iop aLP() {
        return this.fUe;
    }

    @Override
    public final void a(kna kna2) {
        if (this.fUd == null) {
            assert (kna2 != null);
            assert (kna2 instanceof gxu);
            this.fUd = (gxu)kna2;
        } else {
            assert (kna2 == null);
            this.fUd = (gxu)kna2;
        }
    }

    public final void ic(boolean bl) {
        this.fUf = bl;
    }

    @Override
    public final void cleanUp() {
        super.cleanUp();
        if (this.fUd != null) {
            this.MessageDelegator.bv(this.fUd.getGUID());
        }
        this.MessageDelegator.bv(this.fUe.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.fUg == null || this.fUg.isEmpty()) {
            return;
        }
        this.a((ctc)this.fUg.remove(0));
    }

    @Override
    public final buk e(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this.fUd != null);
        return this.fUd.e(sFGUID);
    }

    @Override
    public void initialize() {
        assert (this.fGQ != null);
        super.initialize();
        this.MessageDelegator.a((kof)this.fUd);
        mr mr2 = (mr)this.MessageDelegator.a(776, this.GUID, this.MessageDelegator.getGUID());
        mr2.RelationType = 1031;
        mr2.wc = this.GUID;
        mr2.wd = this.fUd.getGUID();
        this.MessageDelegator.w((SFMessageBase)mr2);
        this.fUe = new iop((luj)this);
        this.fUe.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.fUe);
        if (this.fGQ instanceof beo) {
            this.fUg = kvs.cgy();
        }
    }

    @Override
    public final boolean isServerObject() {
        return true;
    }

    @Override
    protected void a(jnu jnu2) {
        switch (jnu2.caC()) {
            case 7960: {
                if (this.fUg != null) {
                    this.fUg.add((ctc)jnu2);
                    break;
                }
                this.a((ctc)jnu2);
                break;
            }
            case 7969: {
                this.a((ivt)jnu2);
                break;
            }
            case 7985: {
                this.a((isl)jnu2);
                break;
            }
            case 7999: {
                this.a((cfg)jnu2);
                break;
            }
            default: {
                super.a(jnu2);
            }
        }
    }

    private SFGUID gE(SFGUID sFGUID) {
        assert (sFGUID != null);
        return bvd.d((int)this.GUID.getNodeID(), (SFGUID)sFGUID);
    }

    private void a(cfg cfg2) {
        buk buk2;
        DfBagNames.prepare(this, cfg2);
        if (cfg2.Mb == null) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleChangeContainerLabelNameRequest() ItemGUID is null.");
            return;
        }
        if (cfg2.dCj == null) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleChangeContainerLabelNameRequest() ContainerLabelName is null.");
            return;
        }
        if (cfg2.dCj.length() > 100) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleChangeContainerLabelNameRequest() ContainerLabelName is too long.");
            return;
        }
        cfg2.Mb = this.gE(cfg2.Mb);
        boolean bl = true;
        SFChatConstants.ChatNotificationType chatNotificationType = null;
        if (!this.bro) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleChangeContainerLabelNameRequest() CanPerformInventoryOperations is false.");
            bl = false;
            chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else {
            buk2 = this.fUd.e(cfg2.Mb);
            if (buk2 == null) {
                dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleChangeContainerLabelNameRequest() Could not find item " + cfg2.Mb));
                bl = false;
                chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_CONTAINER_ITEM_NOT_FOUND;
            }
        }
        buk2 = (jem)this.MessageDelegator.a(8000, this.GUID, cfg2.cC());
        buk2.eAN = bl;
        buk2.Mb = cfg2.Mb;
        buk2.dCj = cfg2.dCj;
        if (bl) {
            eme eme2 = new eme();
            eme2.setType(10368);
            eme2.ib(cfg2.dCj);
            cn cn2 = (cn)this.MessageDelegator.a(10757, this.GUID, cfg2.Mb);
            cn2.dF = eme2;
            DfBagNames.accepted(this, cfg2);
            this.MessageDelegator.w((SFMessageBase)cn2);
        } else {
            buk2.b(chatNotificationType);
        }
        this.MessageDelegator.w((SFMessageBase)buk2);
    }

    private void a(isl isl2) {
        buk buk2;
        if (isl2.Mb == null) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleChangeSlotRequest() ItemGUID is null.");
            return;
        }
        if (isl2.GU < 0) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleChangeSlotRequest() SlotNumber is invalid.");
            return;
        }
        isl2.Mb = this.gE(isl2.Mb);
        boolean bl = true;
        SFChatConstants.ChatNotificationType chatNotificationType = null;
        if (!this.bro) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleChangeSlotRequest() CanPerformInventoryOperations is false.");
            bl = false;
            chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else if (this.aKj()) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleChangeSlotRequest() General inventory operation is blocked.");
            bl = false;
            chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
        } else {
            buk2 = this.fUd.e(isl2.Mb);
            if (buk2 == null) {
                dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleChangeSlotRequest() Could not find item " + isl2.Mb));
                bl = false;
            } else if (buk2.Xa()) {
                if (buk2.WS() == isl2.GU) {
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleChangeSlotRequest() Item " + isl2.Mb + " is already attached to slot " + isl2.GU));
                    bl = false;
                } else if (this.aKk()) {
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleChangeSlotRequest() Paperdoll inventory operation is blocked.");
                    bl = false;
                    chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_PAPERDOLL_BLOCKED;
                } else {
                    this.fGV = this.MessageDelegator.yx().TotalTime;
                }
            } else if (buk2.Xb()) {
                if (buk2.WR() == isl2.GU) {
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleChangeSlotRequest() Item " + isl2.Mb + " is already deposited to slot " + isl2.GU));
                    bl = false;
                } else if (this.aKj()) {
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleChangeSlotRequest() General inventory operation is blocked.");
                    bl = false;
                    chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                } else {
                    this.fGU = this.MessageDelegator.yx().TotalTime;
                }
            }
        }
        if (bl) {
            this.fUe.a(isl2.cC(), isl2);
        } else {
            buk2 = (drc)this.MessageDelegator.a(7986, this.GUID, isl2.cC());
            buk2.eAN = false;
            buk2.Mb = isl2.Mb;
            if (chatNotificationType == null) {
                buk2.b(SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                buk2.b(chatNotificationType);
            }
            this.MessageDelegator.w((SFMessageBase)buk2);
        }
    }

    private void a(ctc ctc2) {
        if (DfRoa64GroundDrops.handle(this, ctc2)) {
            return;
        }
        if (ctc2.dZf == null) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() SourceContainerItemGUID is null.");
            return;
        }
        if (ctc2.dZg == null) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() SourceItemGUID is null.");
            return;
        }
        if (ctc2.dZh != null && ctc2.dZi == null) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() TargetContainerItemGUID is null.");
            return;
        }
        ctc2.dZf = this.gE(ctc2.dZf);
        ctc2.dZg = this.gE(ctc2.dZg);
        boolean bl = false;
        boolean bl2 = false;
        buk buk2 = null;
        jyq jyq2 = null;
        boolean bl3 = true;
        SFChatConstants.ChatNotificationType chatNotificationType = null;
        if (!this.bro) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() CanPerformInventoryOperations is false.");
            bl3 = false;
            chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else if (this.sp(ctc2.cC().getNodeID())) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() The client needs a storagesession but doesn't have one.");
            bl3 = false;
            chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_NO_STORAGE_SESSION_FOUND;
        } else if (this.fUf && !((bfv)this.fGQ).cM(ctc2.cC())) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() Permission check failed.");
            bl3 = false;
            chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_ACCESS_DENIED;
        } else if (ctc2.dZh == null) {
            bl3 = this.gz(ctc2.dZg);
            if (!bl3) {
                chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
            } else if (this.aKi()) {
                dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() Delete inventory operation is blocked.");
                bl3 = false;
                chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DELETE_BLOCKED;
            } else {
                this.fGT = this.MessageDelegator.yx().TotalTime;
            }
        } else {
            ctc2.dZh = this.gE(ctc2.dZh);
            ctc2.dZi = this.gE(ctc2.dZi);
            if (ctc2.dZj != null) {
                ctc2.dZj = this.gE(ctc2.dZj);
            }
            if (ctc2.dZh.equals((Object)this.fUd.getGUID())) {
                int n;
                if (ctc2.dZf.equals((Object)ctc2.dZi)) {
                    if (this.fUd.ccW().w(ctc2.dZf, ctc2.dZg)) {
                        isl isl2 = (isl)this.MessageDelegator.a(7985, this.GUID, this.GUID);
                        isl2.Mb = ctc2.dZg;
                        isl2.GU = ctc2.GU;
                        this.a(isl2);
                        return;
                    }
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() SourceContainerItemGUID == TargetContainerItemGUID.");
                    bl3 = false;
                    chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NEVER_MOVED;
                } else if (this.fUd.W(ctc2.dZi, ctc2.dZg)) {
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() SourceItem is child of TargetContainerItem.");
                    bl3 = false;
                    chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_CYCLIC_TREE_NOT_ALLOWED;
                } else {
                    int n2;
                    buk2 = this.fUd.e(ctc2.dZg);
                    jyq2 = this.fUd.fo(ctc2.dZi);
                    if (buk2 == null) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleItemMoveRequest() SourceItem " + ctc2.dZg + " was not found."));
                        bl3 = false;
                        chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                    } else if (jyq2 == null) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleItemMoveRequest() TargetContainerItem " + ctc2.dZi + " was not found."));
                        bl3 = false;
                        chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                    } else if (buk2.zv() && (n = jyq2.bVU().getDepth()) + (n2 = buk2.bVU().xF()) > 5) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() Max depth of subtree is exceeded.");
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleItemMoveRequest() TargetContainerDepth=" + n + " DepthOfSubTree=" + n2));
                        bl3 = false;
                        chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_MAX_DEPTH_EXCEEDED;
                    }
                }
                if (bl3) {
                    n = this.D(ctc2.dZf, ctc2.dZi);
                    if (n != 0) {
                        if (this.aKk()) {
                            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() Paperdoll inventory operation is blocked.");
                            bl3 = false;
                            chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_PAPERDOLL_BLOCKED;
                        } else {
                            this.fGV = this.MessageDelegator.yx().TotalTime;
                            if (this.fGR != null && buk2 != null && lft.Kw(buk2.br())) {
                                if (buk2.Xa()) {
                                    if (this.fGR.c(buk2)) {
                                        bl2 = true;
                                    } else {
                                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() Item can't be detached.");
                                        bl3 = false;
                                        chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DETACH_ARMOR_BLOCKED;
                                    }
                                } else if (jyq2 instanceof ewq) {
                                    if (this.fGR.b(buk2)) {
                                        bl = true;
                                    } else {
                                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() Item can't be attached.");
                                        bl3 = false;
                                        chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_ATTACH_ARMOR_BLOCKED;
                                    }
                                }
                            }
                        }
                    } else if (this.aKj()) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() General inventory operation is blocked.");
                        bl3 = false;
                        chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                    } else {
                        this.fGU = this.MessageDelegator.yx().TotalTime;
                    }
                }
            } else {
                bl3 = this.gz(ctc2.dZg);
                if (!bl3) {
                    chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
                } else if (this.aKj()) {
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemMoveRequest() General inventory operation is blocked.");
                    bl3 = false;
                    chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                } else {
                    this.fGU = this.MessageDelegator.yx().TotalTime;
                }
            }
        }
        if (!bl3) {
            hqm hqm2 = (hqm)this.MessageDelegator.a(7961, this.GUID, ctc2.cC());
            hqm2.eAN = false;
            hqm2.dZf = ctc2.dZf;
            hqm2.dZg = ctc2.dZg;
            hqm2.dZi = ctc2.dZi;
            hqm2.bu = ctc2.bu;
            if (chatNotificationType == null) {
                hqm2.b(SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                hqm2.b(chatNotificationType);
            }
            this.MessageDelegator.w((SFMessageBase)hqm2);
            return;
        }
        if (this.fGQ instanceof bfv) {
            bfv bfv2 = (bfv)this.fGQ;
            SFGUID sFGUID = bfv2.hv(ctc2.cC().getNodeID());
            if (sFGUID == null) {
                dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleItemMoveRequest() SessionHandlerGUID is null for nodeID " + ctc2.cC().getNodeID()));
                assert (false);
                return;
            }
            ctc2.my = bvd.dO((SFGUID)sFGUID);
        }
        if (bl) {
            this.fGR.a(ctc2, buk2);
        } else if (bl2) {
            this.fGR.b(ctc2, buk2);
        } else {
            this.fUe.a(ctc2.cC(), ctc2);
        }
    }

    private void a(ivt ivt2) {
        if (DfRoa64GroundDrops.handle(this, ivt2)) {
            return;
        }
        if (ivt2.dZf == null) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest() SourceContainerItemGUID is null.");
            return;
        }
        if (ivt2.dZg == null) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest() SourceItemGUID is null.");
            return;
        }
        ivt2.dZf = this.gE(ivt2.dZf);
        ivt2.dZg = this.gE(ivt2.dZg);
        buk buk2 = (buk)this.fUd.fo(ivt2.dZg);
        boolean bl = true;
        SFChatConstants.ChatNotificationType chatNotificationType = null;
        if (!this.bro) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest() CanPerformInventoryOperations is false.");
            bl = false;
            chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else if (this.sp(ivt2.cC().getNodeID())) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest() The client needs a storagesession but doesn't have one.");
            bl = false;
            chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_NO_STORAGE_SESSION_FOUND;
        } else if (this.fUf && !((bfv)this.fGQ).cM(ivt2.cC())) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest() Permission check failed.");
            bl = false;
            chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_ACCESS_DENIED;
        } else if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleItemSplitAndMergeRequest() SourceItem " + ivt2.dZg + " was not found."));
            bl = false;
        } else if (!buk2.zu()) {
            dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleItemSplitAndMergeRequest() Item " + ivt2.dZg + " is not stackable."));
            bl = false;
        } else {
            switch (ivt2.FO) {
                case 1: {
                    if (ivt2.dZh == null) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(MERGE) TargetInventoryGUID is null.");
                        bl = false;
                    } else if (ivt2.dZi == null) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(MERGE) TargetContainerItemGUID is null.");
                        bl = false;
                    } else if (ivt2.jjm == null) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(MERGE) TargetItemGUID is null.");
                        bl = false;
                    } else if (ivt2.jjm.equals((Object)ivt2.dZg)) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(MERGE) SourceItem and TargetItem are the same.");
                        bl = false;
                    }
                    ivt2.dZh = this.gE(ivt2.dZh);
                    ivt2.dZi = this.gE(ivt2.dZi);
                    ivt2.jjm = this.gE(ivt2.jjm);
                    break;
                }
                case 2: {
                    if (ivt2.jjl <= 0) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT) SourceItemNewQuantity is invalid.");
                        bl = false;
                        break;
                    }
                    if (ivt2.jjl >= buk2.eo()) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT) SourceItemNewQuantity >= SourceItem.Quantity.");
                        bl = false;
                        break;
                    }
                    if (ivt2.eKO <= 0) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT) SplitQuantity is invalid.");
                        bl = false;
                        break;
                    }
                    if (ivt2.eKO >= buk2.eo()) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT) SplitQuantity is invalid.");
                        bl = false;
                        break;
                    }
                    if (ivt2.dZh == null) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT) TargetInventoryGUID is null.");
                        bl = false;
                        break;
                    }
                    if (ivt2.dZi == null) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT) TargetContainerItemGUID is null.");
                        bl = false;
                        break;
                    }
                    ivt2.dZh = this.gE(ivt2.dZh);
                    ivt2.dZi = this.gE(ivt2.dZi);
                    if (ivt2.jjn != null) {
                        ivt2.jjn = this.gE(ivt2.jjn);
                    }
                    if (!this.fUd.getGUID().equals((Object)ivt2.dZh)) break;
                    if (this.fUd.ccW().fr(ivt2.dZi) && ivt2.GU < 0) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT) SlotNumber is not specified.");
                        bl = false;
                        break;
                    }
                    if (this.fUd.ccW().aoX().size() >= 2000) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT) Max number of items in inventory is reached.");
                        bl = false;
                        chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_MAX_NUMBER_OF_ITEMS_EXCEEDED;
                        break;
                    }
                    if (this.fUd.ccY().gK(ivt2.dZg) < 999) break;
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT) Max number of equal items in inventory is reached.");
                    bl = false;
                    chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_MAX_NUMBER_OF_EQUAL_ITEMS_EXCEEDED;
                    break;
                }
                case 4: {
                    if (ivt2.jjl <= 0) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT_AND_DROP) SourceItemNewQuantity is invalid.");
                        bl = false;
                        break;
                    }
                    if (ivt2.jjl < buk2.eo()) break;
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT_AND_DROP) SourceItemNewQuantity >= SourceItem.Quantity.");
                    bl = false;
                    break;
                }
                case 8: {
                    if (ivt2.jjl <= 0) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItemNewQuantity is invalid.");
                        bl = false;
                    } else if (ivt2.jjl >= buk2.eo()) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItemNewQuantity >= SourceItem.Quantity.");
                        bl = false;
                    } else if (ivt2.eKO <= 0) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SplitQuantity is invalid.");
                        bl = false;
                    } else if (ivt2.eKO >= buk2.eo()) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SplitQuantity is invalid.");
                        bl = false;
                    } else if (ivt2.dZh == null) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetInventoryGUID is null.");
                        bl = false;
                    } else if (ivt2.dZi == null) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetContainerItemGUID is null.");
                        bl = false;
                    } else if (ivt2.jjm == null) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetItemGUID is null.");
                        bl = false;
                    } else if (ivt2.jjm.equals((Object)ivt2.dZg)) {
                        dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItem and TargetItem are the same.");
                        bl = false;
                    }
                    ivt2.dZh = this.gE(ivt2.dZh);
                    ivt2.dZi = this.gE(ivt2.dZi);
                    ivt2.jjm = this.gE(ivt2.jjm);
                    break;
                }
                default: {
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleItemSplitAndMergeRequest() Invalid operationtype provided: " + ivt2.FO));
                    bl = false;
                }
            }
        }
        switch (ivt2.FO) {
            case 1: 
            case 2: 
            case 8: {
                if (this.aKj()) {
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest() General inventory operation is blocked.");
                    bl = false;
                    chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                    break;
                }
                this.fGU = this.MessageDelegator.yx().TotalTime;
                break;
            }
            case 4: {
                if (this.aKi()) {
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)"handleItemSplitAndMergeRequest() Delete inventory operation is blocked.");
                    bl = false;
                    chatNotificationType = SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DELETE_BLOCKED;
                    break;
                }
                this.fGT = this.MessageDelegator.yx().TotalTime;
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleItemSplitAndMergeRequest() Invalid operationtype provided: " + ivt2.FO));
                bl = false;
            }
        }
        if (bl) {
            if (this.fGQ instanceof bfv) {
                bfv bfv2 = (bfv)this.fGQ;
                SFGUID sFGUID = bfv2.hv(ivt2.cC().getNodeID());
                if (sFGUID == null) {
                    dkh.c((int)5, (String)"SFInventoryManagerServer", (String)("handleItemSplitAndMergeRequest() SessionHandlerGUID is null for nodeID " + ivt2.cC().getNodeID()));
                    return;
                }
                ivt2.my = bvd.dO((SFGUID)sFGUID);
            }
            this.fUe.a(ivt2.cC(), ivt2);
        } else {
            jvs jvs2 = (jvs)this.MessageDelegator.a(7970, this.GUID, ivt2.cC());
            this.MessageDelegator.a((SFMessageBase)ivt2, (SFMessageBase)jvs2);
            jvs2.FO = ivt2.FO;
            jvs2.eAN = false;
            jvs2.dZf = ivt2.dZf;
            jvs2.dZg = ivt2.dZg;
            jvs2.dZi = ivt2.dZi;
            jvs2.jjm = ivt2.jjm;
            if (chatNotificationType == null) {
                jvs2.b(SFChatConstants.ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                jvs2.b(chatNotificationType);
            }
            this.MessageDelegator.w((SFMessageBase)jvs2);
        }
    }

    private boolean sp(int n) {
        if (this.fGQ instanceof hty) {
            return ((hty)this.fGQ).AS(n) == null;
        }
        return false;
    }
}


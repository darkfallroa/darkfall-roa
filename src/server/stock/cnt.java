// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cnt
extends exn {
    private fxn ade = null;
    private boolean dQd = false;
    private Map dQe = kvs.cgz();
    private int dyK = 1;

    @Override
    public final kna rK() {
        return this.ade;
    }

    @Override
    public final void a(kna kna2) {
        if (this.ade == null) {
            assert (kna2 != null);
            assert (kna2 instanceof fxn);
            this.ade = (fxn)kna2;
        } else {
            assert (kna2 == null);
            this.ade = (fxn)kna2;
        }
    }

    public final void eF(boolean bl2) {
        this.dQd = bl2;
    }

    public final void a(buk buk2) {
        cex cex2 = (cex)hsj.bvJ().pi(buk2.br());
        if (cex2 == null) {
            dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem() ListItem was not found for resource '" + buk2.getResourceName() + "' with GUID " + buk2.getGUID());
            return;
        }
        if (this.c(cex2)) {
            if (this.dQd) {
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_ACTIVATION_NOT_ALLOWED, new hbe[0]);
            }
            return;
        }
        switch (cex2.acX()) {
            case ACTIVATABLE_ACTION_NONE: {
                break;
            }
            case ACTIVATABLE_ACTION_ATTACH: {
                if (buk2.Xb()) {
                    return;
                }
                ctc ctc2 = (ctc)this.MessageDelegator.a(7960, this.GUID, this.GUID);
                ctc2.dZf = buk2.rL();
                ctc2.dZg = buk2.getGUID();
                ctc2.dZh = this.ade.getGUID();
                if (buk2.Xa()) {
                    if (buk2.Xc()) {
                        return;
                    }
                    SFGUID sFGUID = buk2.aek();
                    ctc2.dZi = sFGUID != null && this.ade.lZ(sFGUID) ? sFGUID : this.ade.getGUID();
                } else {
                    ewq ewq2 = this.ade.ccW().apg();
                    if (ewq2 == null) {
                        return;
                    }
                    ctc2.dZi = ewq2.getGUID();
                    ctc2.GU = -1;
                }
                this.a(ctc2);
                break;
            }
            case ACTIVATABLE_ACTION_BIND: {
                if (buk2.br() != lft.leU) {
                    dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(BIND) Invalid resource having '" + (Object)((Object)cex2.acX()) + "': '" + buk2.getResourceName() + "'");
                    return;
                }
                int n2 = arc.aSZ;
                drx drx2 = (drx)this.fGQ;
                if (!drx2.aty().oG(n2)) {
                    if (this.dQd) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        hbe hbe2 = arc.eZ(n2);
                        this.d(sFChatConstants$ChatNotificationType, hbe2, buk2.WY());
                    }
                    return;
                }
                cgs cgs2 = (cgs)this.MessageDelegator.a(4617, this.GUID, this.GUID);
                cgs2.SkillType = arc.aSZ;
                cgs2.ConfigType = 4;
                cgs2.TargetObjectGUID = buk2.getGUID();
                drx2.aty().d(cgs2);
                break;
            }
            case ACTIVATABLE_ACTION_CONSUME: {
                int n3 = 0;
                if (hsj.bvJ().isDescendant(buk2.br(), lft.lak)) {
                    n3 = arc.aQC;
                } else if (hsj.bvJ().isDescendant(buk2.br(), lft.lar)) {
                    n3 = arc.aQD;
                } else {
                    dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(CONSUME) Invalid consumable resource provided: '" + buk2.getResourceName() + "'");
                    return;
                }
                drx drx3 = (drx)this.fGQ;
                if (!drx3.aty().oG(n3)) {
                    if (this.dQd) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        hbe hbe3 = arc.eZ(n3);
                        this.d(sFChatConstants$ChatNotificationType, hbe3, buk2.WY());
                    }
                    return;
                }
                cgs cgs3 = (cgs)this.MessageDelegator.a(4617, this.GUID, this.GUID);
                cgs3.SkillType = n3;
                cgs3.ConfigType = 4;
                cgs3.TargetObjectGUID = buk2.getGUID();
                drx3.aty().d(cgs3);
                break;
            }
            case ACTIVATABLE_ACTION_OPEN: {
                if (!buk2.zv()) {
                    dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(OPEN) Resource '" + buk2.getResourceName() + "' with GUID " + buk2.getGUID() + " is not a container.");
                    dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(OPEN) It should not have '" + cex2.acX().name() + "'");
                    return;
                }
                this.ade.hy(buk2.getGUID());
                break;
            }
            case ACTIVATABLE_ACTION_VIEW: {
                if (lft.Ko(buk2.br())) {
                    dsy dsy2 = buk2.js(10976);
                    if (dsy2 == null) {
                        dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(): Map doesn't have a position attribute");
                        break;
                    }
                    if (!(dsy2 instanceof avv)) {
                        dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(): Map position isn't a vector3");
                        assert (false);
                        break;
                    }
                    rm rm2 = (rm)this.MessageDelegator.a(2580, this.getGUID(), bvd.cXH);
                    rm2.Mc = buk2.rL();
                    rm2.Mb = buk2.getGUID();
                    rm2.Position = ((avv)dsy2).FD();
                    this.MessageDelegator.d(rm2);
                    break;
                }
                dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(): Don't know how to view a " + buk2.getResourceName());
                assert (false);
                break;
            }
            case ACTIVATABLE_ACTION_READ: {
                int n4 = arc.aQF;
                drx drx4 = (drx)this.fGQ;
                if (!drx4.aty().oG(n4)) {
                    if (this.dQd) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        hbe hbe4 = arc.eZ(n4);
                        this.d(sFChatConstants$ChatNotificationType, hbe4, buk2.WY());
                    }
                    return;
                }
                cgs cgs4 = (cgs)this.MessageDelegator.a(4617, this.GUID, this.GUID);
                cgs4.SkillType = n4;
                cgs4.ConfigType = 4;
                cgs4.TargetObjectGUID = buk2.getGUID();
                drx4.aty().d(cgs4);
                break;
            }
            case ACTIVATABLE_ACTION_START_CONQUEST: {
                if (buk2.br() != lft.leX) {
                    dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(START_CONQUEST) Invalid resourcetype of item: '" + buk2.getResourceName() + "'");
                    return;
                }
                gay gay2 = (gay)this.MessageDelegator.aKm().bkz().br(bvd.cXl);
                if (gay2 == null) {
                    dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(START_CONQUEST) Could not find ClanStoneManagement.");
                    return;
                }
                gay2.t(buk2);
                break;
            }
            case ACTIVATABLE_ACTION_START_CRAFTING: {
                if (buk2.br() != lft.lcl && buk2.br() != lft.lcq) {
                    dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(START_CRAFTING) Invalid resource having '" + (Object)((Object)cex2.acX()) + "': '" + buk2.getResourceName() + "'");
                    return;
                }
                int n5 = lji.Ln(buk2.br());
                if (n5 <= 0) {
                    dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(START_CRAFTING) CraftingSkillType is invalid for resource '" + buk2.getResourceName() + "'");
                    return;
                }
                dll dll2 = (dll)this.fGQ;
                if (!dll2.aty().oG(n5)) {
                    if (this.dQd) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        hbe hbe5 = arc.eZ(n5);
                        this.d(sFChatConstants$ChatNotificationType, hbe5, buk2.WY());
                    }
                    return;
                }
                if (!dll2.aqI().b(SFSessionConstants$SessionTypes.SESSION_CRAFTING)) {
                    dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(START_CRAFTING) A crafting session can not be started.");
                    return;
                }
                SFGUID sFGUID = ((dll)this.fGQ).atT().cjD();
                if (sFGUID == null) {
                    dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(START_CRAFTING) ServerSkillOwnerGUID is null.");
                    return;
                }
                adp adp2 = (adp)this.MessageDelegator.a(4867, this.GUID, sFGUID);
                adp2.akj = false;
                adp2.akk = new int[]{n5};
                adp2.akl = buk2.br();
                this.MessageDelegator.w(adp2);
                break;
            }
            case ACTIVATABLE_ACTION_TELEPORT: {
                if (buk2.br() != lft.leV) {
                    dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem(TELEPORT) Invalid resource having '" + (Object)((Object)cex2.acX()) + "': '" + buk2.getResourceName() + "'");
                    return;
                }
                int n6 = arc.aSY;
                drx drx5 = (drx)this.fGQ;
                if (!drx5.aty().oG(n6)) {
                    if (this.dQd) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        hbe hbe6 = arc.eZ(n6);
                        this.d(sFChatConstants$ChatNotificationType, hbe6, buk2.WY());
                    }
                    return;
                }
                cgs cgs5 = (cgs)this.MessageDelegator.a(4617, this.GUID, this.GUID);
                cgs5.SkillType = n6;
                cgs5.ConfigType = 4;
                cgs5.TargetObjectGUID = buk2.getGUID();
                drx5.aty().d(cgs5);
                break;
            }
            case ACTIVATABLE_ACTION_USE: {
                int n7 = arc.aQK;
                drx drx6 = (drx)this.fGQ;
                if (!drx6.aty().oG(n7)) {
                    if (this.dQd) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        hbe hbe7 = arc.eZ(n7);
                        this.d(sFChatConstants$ChatNotificationType, hbe7, buk2.WY());
                    }
                    return;
                }
                cgs cgs6 = (cgs)this.MessageDelegator.a(4617, this.GUID, this.GUID);
                cgs6.SkillType = n7;
                cgs6.ConfigType = 4;
                cgs6.TargetObjectGUID = buk2.getGUID();
                cgs6.TargetResourceType = buk2.br();
                drx6.aty().d(cgs6);
                break;
            }
            default: {
                dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem() Resource '" + cex2.getName() + "' has invalid ActivatableAction.");
                dkh.c(5, "SFInventoryManagerClient", "activateInventoryItem() " + (Object)((Object)cex2.acX()));
                return;
            }
        }
    }

    @Override
    public final void cleanUp() {
        super.cleanUp();
    }

    public final SFGUID eG(boolean bl2) {
        assert (this.Initialized);
        assert (this.ade != null);
        return this.ade.n(this.ade.getGUID(), bl2);
    }

    @Override
    public final buk e(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this.ade != null);
        return this.ade.e(sFGUID);
    }

    @Override
    public final boolean isServerObject() {
        return false;
    }

    public final void aic() {
        if (this.ade != null) {
            this.ade.aic();
        }
    }

    @Override
    protected void a(jnu jnu2) {
        switch (jnu2.caC()) {
            case 7959: {
                this.a((fdz)jnu2);
                break;
            }
            case 7960: {
                this.a((ctc)jnu2);
                break;
            }
            case 7961: {
                this.a((hqm)jnu2);
                break;
            }
            case 7969: {
                this.a((ivt)jnu2);
                break;
            }
            case 7970: {
                this.a((jvs)jnu2);
                break;
            }
            case 7985: {
                this.a((isl)jnu2);
                break;
            }
            case 7986: {
                this.a((drc)jnu2);
                break;
            }
            case 7999: {
                this.a((cfg)jnu2);
                break;
            }
            case 8000: {
                this.a((jem)jnu2);
                break;
            }
            default: {
                super.a(jnu2);
            }
        }
    }

    private SFGUID eI(SFGUID sFGUID) {
        return bvd.i(sFGUID, this.GUID.getNodeID());
    }

    private void a(cfg cfg2) {
        Object object;
        if (cfg2.Mb == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameRequest() ItemGUID is null.");
            return;
        }
        if (cfg2.dCj == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameRequest() ContainerLabelName is null.");
            return;
        }
        if (cfg2.dCj.length() > 100) {
            dkh.c(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameRequest() ContainerLabelName is too long.");
            return;
        }
        boolean bl2 = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.bro) {
            dkh.c(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameRequest() CanPerformInventoryOperations is false.");
            bl2 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else {
            object = this.ade.e(cfg2.Mb);
            if (object == null) {
                dkh.c(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameRequest() Could not find item " + cfg2.Mb);
                bl2 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_CONTAINER_ITEM_NOT_FOUND;
            }
        }
        if (bl2) {
            cfg2.l(this.GUID);
            cfg2.hD(((jdv)this.fGQ).atH());
            this.MessageDelegator.w(cfg2);
        } else {
            object = (jem)this.MessageDelegator.a(8000, this.GUID, cfg2.cC());
            ((jem)object).eAN = false;
            ((jem)object).Mb = cfg2.Mb;
            ((jem)object).dCj = cfg2.dCj;
            this.MessageDelegator.w((SFMessageBase)object);
            if (this.dQd && sFChatConstants$ChatNotificationType != null) {
                this.d(sFChatConstants$ChatNotificationType, new hbe[0]);
            }
        }
    }

    private void a(jem jem2) {
        if (jem2.Mb == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameResponse() ItemGUID is null.");
            return;
        }
        if (jem2.dCj == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameResponse() ContainerLabelName is null.");
            return;
        }
        jem2.Mb = this.eI(jem2.Mb);
        if (this.dQd) {
            jem2.l(this.GUID);
            jem2.hD(bvd.cXH);
            this.MessageDelegator.w(jem2);
            if (!jem2.eAN && jem2.Ch() != null) {
                this.d(jem2.Ch(), new hbe[0]);
            }
        }
    }

    private void a(isl isl2) {
        Object object;
        if (isl2.Mb == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleChangeSlotRequest() ItemGUID is null.");
            return;
        }
        if (isl2.GU < 0) {
            dkh.c(5, "SFInventoryManagerClient", "handleChangeSlotRequest() SlotNumber is invalid.");
            return;
        }
        boolean bl2 = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.bro) {
            dkh.c(5, "SFInventoryManagerClient", "handleChangeSlotRequest() CanPerformInventoryOperations is false.");
            bl2 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else {
            object = this.ade.e(isl2.Mb);
            if (object == null) {
                dkh.c(5, "SFInventoryManagerClient", "handleChangeSlotRequest() Could not find item " + isl2.Mb);
                bl2 = false;
            } else if (((buk)object).Xa()) {
                if (((buk)object).WS() == isl2.GU) {
                    dkh.c(5, "SFInventoryManagerClient", "handleChangeSlotRequest() Item " + isl2.Mb + " is already attached to slot " + isl2.GU);
                    bl2 = false;
                } else if (this.aKk()) {
                    dkh.c(5, "SFInventoryManagerClient", "handleChangeSlotRequest() Paperdoll inventory operation is blocked.");
                    bl2 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_PAPERDOLL_BLOCKED;
                } else {
                    this.fGV = this.MessageDelegator.yx().TotalTime;
                }
            } else if (((buk)object).Xb()) {
                if (((buk)object).WR() == isl2.GU) {
                    dkh.c(5, "SFInventoryManagerClient", "handleChangeSlotRequest() Item " + isl2.Mb + " is already deposited to slot " + isl2.GU);
                    bl2 = false;
                } else if (this.aKj()) {
                    dkh.c(5, "SFInventoryManagerClient", "handleChangeSlotRequest() General inventory operation is blocked.");
                    bl2 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                } else {
                    this.fGU = this.MessageDelegator.yx().TotalTime;
                }
            }
        }
        if (bl2) {
            isl2.l(this.GUID);
            isl2.hD(((jdv)this.fGQ).atH());
            this.MessageDelegator.w(isl2);
        } else {
            object = (drc)this.MessageDelegator.a(7986, this.GUID, isl2.cC());
            ((drc)object).eAN = false;
            ((drc)object).Mb = isl2.Mb;
            this.MessageDelegator.w((SFMessageBase)object);
            if (this.dQd && sFChatConstants$ChatNotificationType != null) {
                this.d(sFChatConstants$ChatNotificationType, new hbe[0]);
            }
        }
    }

    private void a(drc drc2) {
        if (drc2.Mb == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleChangeSlotResponse() ItemGUID is null.");
            return;
        }
        drc2.Mb = this.eI(drc2.Mb);
        if (this.dQd) {
            buk buk2 = this.ade.e(drc2.Mb);
            hqm hqm2 = (hqm)this.MessageDelegator.a(7961, this.GUID, bvd.cXH);
            hqm2.eAN = drc2.eAN;
            hqm2.dZf = buk2.rL();
            hqm2.dZg = drc2.Mb;
            hqm2.dZi = hqm2.dZf;
            this.MessageDelegator.w(hqm2);
            if (!drc2.eAN && drc2.Ch() != null) {
                this.d(drc2.Ch(), new hbe[0]);
            }
        }
    }

    private void a(fdz fdz2) {
        if (fdz2.Mb == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleInventoryItemActivateMessage() ItemGUID is null.");
            return;
        }
        if (fdz2.Mb.equals(this.ade.getGUID())) {
            this.ade.hy(fdz2.Mb);
            return;
        }
        jyq jyq2 = this.rK().fo(fdz2.Mb);
        if (jyq2 == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleInventoryItemActivateMessage() Item " + fdz2.Mb + " was not found.");
            return;
        }
        if (jyq2 instanceof buk) {
            this.a((buk)jyq2);
        } else if (jyq2 instanceof lbi) {
            this.ade.hz(jyq2.getGUID());
        } else {
            this.ade.hy(jyq2.getGUID());
        }
    }

    private void a(ctc ctc2) {
        if (ctc2.dZf == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() SourceContainerItemGUID is null.");
            return;
        }
        if (ctc2.dZg == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() SourceItemGUID is null.");
            return;
        }
        if (ctc2.dZh != null && ctc2.dZi == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() TargetContainerItemGUID is null.");
            return;
        }
        boolean bl2 = false;
        boolean bl3 = false;
        buk buk2 = null;
        jyq jyq2 = null;
        boolean bl4 = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.bro) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() CanPerformInventoryOperations is false.");
            bl4 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else if (ctc2.dZh == null) {
            bl4 = this.gz(ctc2.dZg);
            if (!bl4) {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
            } else if (this.aKi()) {
                dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() Delete inventory operation is blocked.");
                bl4 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DELETE_BLOCKED;
            } else {
                this.fGT = this.MessageDelegator.yx().TotalTime;
            }
        } else if (ctc2.dZh.equals(this.ade.getGUID())) {
            int n2;
            if (ctc2.dZf.equals(ctc2.dZi)) {
                if (this.ade.ccW().w(ctc2.dZf, ctc2.dZg)) {
                    isl isl2 = (isl)this.MessageDelegator.a(7985, this.GUID, this.GUID);
                    isl2.Mb = ctc2.dZg;
                    isl2.GU = ctc2.GU;
                    this.a(isl2);
                    return;
                }
                dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() SourceContainerItemGUID == TargetContainerItemGUID.");
                bl4 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NEVER_MOVED;
            } else if (this.ade.W(ctc2.dZi, ctc2.dZg)) {
                dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() SourceItem is child of TargetContainerItem.");
                bl4 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_CYCLIC_TREE_NOT_ALLOWED;
            } else {
                int n3;
                buk2 = this.ade.e(ctc2.dZg);
                jyq2 = this.ade.fo(ctc2.dZi);
                if (buk2 == null) {
                    dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() SourceItem " + ctc2.dZg + " was not found.");
                    bl4 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                } else if (jyq2 == null) {
                    dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() TargetContainerItem " + ctc2.dZi + " was not found.");
                    bl4 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                } else if (buk2.zv() && (n2 = jyq2.bVU().getDepth()) + (n3 = buk2.bVU().xF()) > 5) {
                    dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() Max depth of subtree is exceeded.");
                    dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() TargetContainerDepth=" + n2 + " DepthOfSubTree=" + n3);
                    bl4 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_DEPTH_EXCEEDED;
                }
            }
            if (bl4) {
                n2 = this.D(ctc2.dZf, ctc2.dZi);
                if (n2 != 0) {
                    if (this.aKk()) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() Paperdoll inventory operation is blocked.");
                        bl4 = false;
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_PAPERDOLL_BLOCKED;
                    } else {
                        this.fGV = this.MessageDelegator.yx().TotalTime;
                        if (this.fGR != null && buk2 != null && lft.Kw(buk2.br())) {
                            if (buk2.Xa()) {
                                if (this.fGR.c(buk2)) {
                                    bl3 = true;
                                } else {
                                    dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() Item can't be detached.");
                                    bl4 = false;
                                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DETACH_ARMOR_BLOCKED;
                                }
                            } else if (jyq2 instanceof ewq) {
                                if (this.fGR.b(buk2)) {
                                    bl2 = true;
                                } else {
                                    dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() Item can't be attached.");
                                    bl4 = false;
                                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_ATTACH_ARMOR_BLOCKED;
                                }
                            }
                        }
                    }
                } else if (this.aKj()) {
                    dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() General inventory operation is blocked.");
                    bl4 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                } else {
                    this.fGU = this.MessageDelegator.yx().TotalTime;
                }
            }
        } else {
            bl4 = this.gz(ctc2.dZg);
            if (!bl4) {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
            } else if (this.aKj()) {
                dkh.c(5, "SFInventoryManagerClient", "handleItemMoveRequest() General inventory operation is blocked.");
                bl4 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
            } else {
                this.fGU = this.MessageDelegator.yx().TotalTime;
            }
        }
        if (bl2) {
            this.fGR.a(ctc2, buk2);
        } else if (bl3) {
            this.fGR.b(ctc2, buk2);
        }
        if (!bl4) {
            hqm hqm2 = (hqm)this.MessageDelegator.a(7961, this.GUID, ctc2.cC());
            hqm2.eAN = false;
            hqm2.dZf = ctc2.dZf;
            hqm2.dZg = ctc2.dZg;
            hqm2.dZi = ctc2.dZi;
            hqm2.bu = ctc2.bu;
            this.MessageDelegator.w(hqm2);
            if (this.dQd && sFChatConstants$ChatNotificationType != null) {
                this.d(sFChatConstants$ChatNotificationType, new hbe[0]);
            }
            return;
        }
        this.t(ctc2);
        ctc2.l(this.GUID);
        ctc2.hD(((jdv)this.fGQ).atH());
        this.MessageDelegator.w(ctc2);
    }

    private void a(hqm hqm2) {
        if (hqm2.dZf == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemMoveResponse() SourceContainerItemGUID is null.");
            return;
        }
        if (hqm2.dZg == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemMoveResponse() SourceItemGUID is null.");
            return;
        }
        hqm2.dZf = this.eI(hqm2.dZf);
        hqm2.dZg = this.eI(hqm2.dZg);
        if (hqm2.dZi != null) {
            hqm2.dZi = this.eI(hqm2.dZi);
        }
        if (this.u(hqm2)) {
            hqm2.l(this.GUID);
            this.MessageDelegator.w(hqm2);
        }
        if (this.dQd && !hqm2.eAN && hqm2.Ch() != null) {
            this.d(hqm2.Ch(), new hbe[0]);
        }
    }

    private void a(ivt ivt2) {
        if (ivt2.dZf == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() SourceContainerItemGUID is null.");
            return;
        }
        if (ivt2.dZg == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() SourceItemGUID is null.");
            return;
        }
        buk buk2 = (buk)this.ade.fo(ivt2.dZg);
        boolean bl2 = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.bro) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() CanPerformInventoryOperations is false.");
            bl2 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else if (buk2 == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() SourceItem " + ivt2.dZg + " was not found.");
            bl2 = false;
        } else if (!buk2.zu()) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() Item " + ivt2.dZg + " is not stackable.");
            bl2 = false;
        } else {
            switch (ivt2.FO) {
                case 1: {
                    if (ivt2.dZh == null) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE) TargetInventoryGUID is null.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.dZi == null) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE) TargetContainerItemGUID is null.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.jjm == null) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE) TargetItemGUID is null.");
                        bl2 = false;
                        break;
                    }
                    if (!ivt2.jjm.equals(ivt2.dZg)) break;
                    dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE) SourceItem and TargetItem are the same.");
                    bl2 = false;
                    break;
                }
                case 2: {
                    if (ivt2.jjl <= 0) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) SourceItemNewQuantity is invalid.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.jjl >= buk2.eo()) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) SourceItemNewQuantity >= SourceItem.Quantity.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.eKO <= 0) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) SplitQuantity is invalid.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.eKO >= buk2.eo()) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) SplitQuantity is invalid.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.dZh == null) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) TargetInventoryGUID is null.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.dZi == null) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) TargetContainerItemGUID is null.");
                        bl2 = false;
                        break;
                    }
                    if (!this.ade.getGUID().equals(ivt2.dZh)) break;
                    if (this.ade.ccW().fr(ivt2.dZi) && ivt2.GU < 0) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) SlotNumber is not specified.");
                        bl2 = false;
                        break;
                    }
                    if (this.ade.ccW().aoX().size() >= 2000) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) Max number of items in inventory is reached.");
                        bl2 = false;
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_NUMBER_OF_ITEMS_EXCEEDED;
                        break;
                    }
                    if (this.ade.ccY().gK(ivt2.dZg) < 999) break;
                    dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) Max number of equal items in inventory is reached.");
                    bl2 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_NUMBER_OF_EQUAL_ITEMS_EXCEEDED;
                    break;
                }
                case 4: {
                    if (ivt2.jjl <= 0) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_DROP) SourceItemNewQuantity is invalid.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.jjl < buk2.eo()) break;
                    dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_DROP) SourceItemNewQuantity >= SourceItem.Quantity.");
                    bl2 = false;
                    break;
                }
                case 8: {
                    if (ivt2.jjl <= 0) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItemNewQuantity is invalid.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.jjl >= buk2.eo()) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItemNewQuantity >= SourceItem.Quantity.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.eKO <= 0) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SplitQuantity is invalid.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.eKO >= buk2.eo()) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SplitQuantity is invalid.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.dZh == null) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetInventoryGUID is null.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.dZi == null) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetContainerItemGUID is null.");
                        bl2 = false;
                        break;
                    }
                    if (ivt2.jjm == null) {
                        dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetItemGUID is null.");
                        bl2 = false;
                        break;
                    }
                    if (!ivt2.jjm.equals(ivt2.dZg)) break;
                    dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItem and TargetItem are the same.");
                    bl2 = false;
                    break;
                }
                default: {
                    dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() Invalid operationtype provided: " + ivt2.FO);
                    bl2 = false;
                }
            }
        }
        switch (ivt2.FO) {
            case 1: 
            case 2: 
            case 8: {
                if (this.aKj()) {
                    dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() General inventory operation is blocked.");
                    bl2 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                    break;
                }
                this.fGU = this.MessageDelegator.yx().TotalTime;
                break;
            }
            case 4: {
                if (this.aKi()) {
                    dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() Delete inventory operation is blocked.");
                    bl2 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DELETE_BLOCKED;
                    break;
                }
                this.fGT = this.MessageDelegator.yx().TotalTime;
                break;
            }
            default: {
                dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() Invalid operationtype provided: " + ivt2.FO);
                bl2 = false;
            }
        }
        if (bl2) {
            ivt2.l(this.GUID);
            ivt2.hD(((jdv)this.fGQ).atH());
            this.MessageDelegator.w(ivt2);
        } else {
            jvs jvs2 = (jvs)this.MessageDelegator.a(7970, this.GUID, ivt2.cC());
            this.MessageDelegator.a(ivt2, jvs2);
            jvs2.FO = ivt2.FO;
            jvs2.eAN = false;
            jvs2.dZf = ivt2.dZf;
            jvs2.dZg = ivt2.dZg;
            jvs2.dZi = ivt2.dZi;
            jvs2.jjm = ivt2.jjm;
            this.MessageDelegator.w(jvs2);
            if (this.dQd && sFChatConstants$ChatNotificationType != null) {
                this.d(sFChatConstants$ChatNotificationType, new hbe[0]);
            }
        }
    }

    private void a(jvs jvs2) {
        SFGUID sFGUID;
        SFGUID sFGUID2;
        if (jvs2.FO <= 0) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeResponse() OperationType is invalid.");
            return;
        }
        if (jvs2.dZf == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeResponse() SourceContainerItemGUID is null.");
            return;
        }
        if (jvs2.dZg == null) {
            dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeResponse() SourceItemGUID is null.");
            return;
        }
        jvs2.dZf = sFGUID2 = this.eI(jvs2.dZf);
        jvs2.dZg = sFGUID = this.eI(jvs2.dZg);
        if (jvs2.jjm != null) {
            SFGUID sFGUID3;
            SFGUID sFGUID4;
            if (jvs2.dZi == null) {
                dkh.c(5, "SFInventoryManagerClient", "handleItemSplitAndMergeResponse() TargetContainerItemGUID is null.");
                return;
            }
            jvs2.dZi = sFGUID4 = this.eI(jvs2.dZi);
            jvs2.jjm = sFGUID3 = this.eI(jvs2.jjm);
        }
        if (this.dQd) {
            jvs2.l(this.GUID);
            jvs2.hD(bvd.cXH);
            this.MessageDelegator.w(jvs2);
            if (!jvs2.eAN && jvs2.Ch() != null) {
                this.d(jvs2.Ch(), new hbe[0]);
            }
        }
    }

    private boolean c(cex cex2) {
        if (this.fGS) {
            return false;
        }
        switch (cex2.acX()) {
            case ACTIVATABLE_ACTION_NONE: 
            case ACTIVATABLE_ACTION_OPEN: {
                return false;
            }
            case ACTIVATABLE_ACTION_ATTACH: 
            case ACTIVATABLE_ACTION_BIND: 
            case ACTIVATABLE_ACTION_CONSUME: 
            case ACTIVATABLE_ACTION_READ: 
            case ACTIVATABLE_ACTION_START_CONQUEST: 
            case ACTIVATABLE_ACTION_START_CRAFTING: 
            case ACTIVATABLE_ACTION_TELEPORT: 
            case ACTIVATABLE_ACTION_USE: {
                return true;
            }
        }
        dkh.c(5, "SFInventoryManagerClient", "isActivatableActionBlocked() Resource '" + cex2.getName() + "' has invalid ActivatableAction.");
        dkh.c(5, "SFInventoryManagerClient", "isActivatableActionBlocked() " + (Object)((Object)cex2.acX()));
        return true;
    }

    private void d(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        assert (sFChatConstants$ChatNotificationType != null);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, bvd.cXO);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void t(SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof hbm) {
            ++this.dyK;
            this.dQe.put(this.dyK, new awb(sFMessageBase.cC(), ((hbm)((Object)sFMessageBase)).ac()));
            ((hbm)((Object)sFMessageBase)).j(this.dyK);
        }
    }

    private awb lX(int n2) {
        return (awb)this.dQe.remove(n2);
    }

    private boolean u(SFMessageBase sFMessageBase) {
        awb awb2;
        int n2;
        if (sFMessageBase instanceof hbm && (n2 = ((hbm)((Object)sFMessageBase)).ac()) != -1 && (awb2 = (awb)this.dQe.remove(n2)) != null) {
            sFMessageBase.hD(awb2.bmg);
            ((hbm)((Object)sFMessageBase)).j(awb2.bmh);
            return true;
        }
        return false;
    }
}


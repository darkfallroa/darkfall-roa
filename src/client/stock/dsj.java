// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dsj
extends dsw {
    private drp zbl = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fuo fuo2 = (fuo)this.MessageDelegator.aap(11782, this.GUID, this.zco.yzh);
        fuo2.blt(this.zco.nhn);
        fuo2.aigr = bl;
        if (!bl) {
            if (this.hcf == null) {
                fuo2.aak(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                fuo2.aak(this.hcf);
            }
        }
        return fuo2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7965: {
                this.aac((fwr)sFMessageBase);
                break;
            }
            case 7972: {
                this.aaa((fwn)sFMessageBase);
                break;
            }
            case 7998: {
                this.aaa((fxm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.zcp && this.zbl.yzz != null) {
            int n = this.zbl.yzz.length;
            for (int i = 0; i < n; ++i) {
                this.aaa(this.zbl.odg, this.zbl.yzz[i]);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, "SFAddStartingWeaponInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
        switch (gxy2.akci) {
            case 7964: 
            case 7971: 
            case 7997: {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
                this.zcn.aab(this);
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(gxy2);
            }
        }
    }

    @Override
    protected void jnh() {
        this.zbl = (drp)this.zco.yzi;
        this.bcu(this.zbl.odg);
    }

    private void aaa(fwn fwn2) {
        if (fwn2.aijt == null) {
            nhv.aav(5, "SFAddStartingWeaponInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (fwn2.ahvi <= 0) {
            nhv.aav(5, "SFAddStartingWeaponInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.zbl.yzt = fwn2.ahvi;
        this.acn(this.zbl.odg, this.zbl.yzx);
    }

    private void aaa(fxm fxm2) {
        if (fxm2.ailr) {
            this.aaa(this.zbl.odg, new int[]{SFResourceConstants.ukv}, new int[]{(int)this.zbl.yzy}, true);
        } else {
            this.hcf = !fxm2.ails ? SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_STARTING_WEAPON_SLOT_COUNT_CHANGE_NOT_ALLOWED : SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_BUY_EXTRA_SLOTS;
            this.zcn.aab(this);
        }
    }

    private void aac(fwr fwr2) {
        if (fwr2.ResourceTypes == null) {
            nhv.aav(5, "SFAddStartingWeaponInfoAssembler", "handleQueryInfoResponse() ResourceTypes array is null.");
            return;
        }
        if (fwr2.ahtg == null) {
            nhv.aav(5, "SFAddStartingWeaponInfoAssembler", "handleQueryInfoResponse() Quantities array is null.");
            return;
        }
        if (fwr2.aike) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD;
            this.zcn.aab(this);
            return;
        }
        if (fwr2.aikf == null) {
            nhv.aav(5, "SFAddStartingWeaponInfoAssembler", "handleQueryInfoResponse() ResourceQueryInfos array is null.");
            return;
        }
        assert (fwr2.aikf.length == 1);
        cey cey2 = fwr2.aikf[0];
        if (cey2 == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD;
            this.zcn.aab(this);
            return;
        }
        assert (cey2.fqw() != null);
        assert (cey2.fqw().length > 0);
        assert (cey2.ftl() != null);
        assert (cey2.fqw().length == cey2.ftl().length);
        int n = cey2.byd();
        cej[] cejArray = cey2.fqw();
        ngg[] nggArray = cey2.ftl();
        dse[] dseArray = new dse[cey2.fqw().length];
        int n2 = cey2.fqw().length;
        for (int i = 0; i < n2; ++i) {
            dseArray[i] = new dse();
            dseArray[i].GUID = cejArray[i].GUID;
            dseArray[i].odl = nggArray[i];
            dseArray[i].gjm = n >= cejArray[i].gjm ? cejArray[i].gjm : n;
            n -= dseArray[i].gjm;
        }
        assert (n == 0);
        this.zbl.yzz = dseArray;
        this.zcn.aaa(this);
    }

    private void acn(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        assert (n > 0);
        fxl fxl2 = (fxl)this.MessageDelegator.aap(7997, this.GUID, sFGUID);
        fxl2.acom = true;
        fxl2.ailq = 1;
        fxl2.yzx = n;
        this.MessageDelegator.abd(fxl2);
    }
}


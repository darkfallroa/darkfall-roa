// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class dsn
extends dsw {
    private drs zbu = null;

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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.zcp) {
            if (this.zbu.yzz != null) {
                int n = this.zbu.yzz.length;
                for (int i = 0; i < n; ++i) {
                    this.aaa(this.zbu.odg, this.zbu.yzz[i]);
                }
            }
            if (this.zbu.zai != null && this.zbu.zai.odl != null) {
                this.aaa(this.zbu.odg, this.zbu.zai);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, "SFChangeStartingWeaponInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
        switch (gxy2.akci) {
            case 7964: 
            case 7971: {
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
        this.zbu = (drs)this.zco.yzi;
        this.bcu(this.zbu.odg);
    }

    private void aaa(fwn fwn2) {
        if (fwn2.aijt == null) {
            nhv.aav(5, "SFChangeStartingWeaponInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (fwn2.ahvi <= 0) {
            nhv.aav(5, "SFChangeStartingWeaponInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.zbu.yzt = fwn2.ahvi;
        int[] nArray = new int[]{SFResourceConstants.ukv, this.zbu.zah};
        int[] nArray2 = new int[]{(int)this.zbu.yzy, 1};
        this.aaa(this.zbu.odg, nArray, nArray2, true);
    }

    private void aac(fwr fwr2) {
        if (fwr2.ResourceTypes == null) {
            nhv.aav(5, "SFChangeStartingWeaponInfoAssembler", "handleQueryInfoResponse() ResourceTypes array is null.");
            return;
        }
        if (fwr2.ahtg == null) {
            nhv.aav(5, "SFChangeStartingWeaponInfoAssembler", "handleQueryInfoResponse() Quantities array is null.");
            return;
        }
        if (fwr2.aike) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD;
            this.zcn.aab(this);
            return;
        }
        if (fwr2.aikf == null) {
            nhv.aav(5, "SFChangeStartingWeaponInfoAssembler", "handleQueryInfoResponse() ResourceQueryInfos array is null.");
            return;
        }
        assert (fwr2.aikf.length == 2);
        cey cey2 = fwr2.aikf[0];
        if (cey2 == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD;
            this.zcn.aab(this);
            return;
        }
        cey cey3 = fwr2.aikf[1];
        if (cey3 == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OLD_STARTING_WEAPON_NOT_AVAILABLE;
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
        this.zbu.yzz = dseArray;
        assert (cey3.fqw() != null);
        assert (cey3.fqw().length == 1);
        assert (cey3.ftl() != null);
        assert (cey3.fqw().length == cey3.ftl().length);
        cej cej2 = cey3.fqw()[0];
        dsd dsd2 = new dsd();
        dsd2.GUID = cey3.fqw()[0].GUID;
        dsd2.odl = cey3.ftl()[0];
        this.zbu.zai = dsd2;
        this.zcn.aaa(this);
    }
}


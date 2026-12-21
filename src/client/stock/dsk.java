// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dsk
extends dsw {
    private drq zbn = null;
    private boolean zbo = false;
    private boolean zbp = false;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fwc fwc2 = (fwc)this.MessageDelegator.aap(7970, this.GUID, this.zco.yzh);
        fwc2.nhn = this.zco.nhn;
        fwc2.rjq = 32;
        fwc2.aigw = bl;
        fwc2.zbe = this.zbn.zab;
        fwc2.aigu = this.zbn.zac.fux;
        fwc2.zbf = this.zbn.zae;
        fwc2.aiip = this.zbn.zaf.GUID;
        if (!bl) {
            if (this.hcf == null) {
                fwc2.aak(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                fwc2.aak(this.hcf);
            }
        }
        return fwc2;
    }

    @Override
    protected void jnh() {
        this.zbn = (drq)this.zco.yzi;
        this.bcu(this.zbn.zad);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7951: {
                this.aab((fvv)sFMessageBase);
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

    private void aaa(fwn fwn2) {
        if (fwn2.aijt == null) {
            nhv.aav(5, "SFMergeInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (fwn2.ahvi <= 0) {
            nhv.aav(5, "SFMergeInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.zbn.yzt = fwn2.ahvi;
        SFGUID[] sFGUIDArray = new SFGUID[this.zbn.zac.fux.length];
        this.zbn.zac.yzn = new ngg[this.zbn.zac.fux.length];
        for (int i = 0; i < this.zbn.zac.fux.length; ++i) {
            sFGUIDArray[i] = this.zbn.zac.fux[i];
        }
        this.aab(this.zbn.zaa, sFGUIDArray);
    }

    private void aab(fvv fvv2) {
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFMergeAllInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        assert (fvv2.aihv.length == 1);
        if (fvv2.osj == null) {
            this.zcn.aab(this);
            return;
        }
        if (!this.zbp) {
            for (int i = 0; i < fvv2.aihv.length; ++i) {
                if (fvv2.aej().equals(this.zbn.zaa) && this.zbn.zac.yzn[i] == null) {
                    if (!fvv2.aihv[i].equals(this.zbn.zac.fux[i])) {
                        nhv.aav(5, "SFMergeAllInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectAItemGUID=" + String.valueOf(this.zbn.zac.fux[i]) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
                        return;
                    }
                    if (fvv2.osj == null) {
                        nhv.aav(1, "SFMergeInfoAssembler", "handleItemLockResponse() ObjectAItem " + String.valueOf(this.zbn.zac.fux[i]) + " could not be locked.");
                        this.zcn.aab(this);
                        return;
                    }
                    assert (fvv2.osj.length == 1);
                    assert (fvv2.osj[0] != null);
                    this.zbn.zac.yzn[i] = fvv2.osj[i];
                    cdb cdb2 = this.zcn.jmw().fgb();
                    if (cdb2 == null) {
                        nhv.aav(5, "SFMergeAllInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
                        this.zcn.aab(this);
                        return;
                    }
                    cdi cdi2 = (cdi)cdb2.ary(this.zbn.zac.fux[i]);
                    if (cdi2 != null) continue;
                    nhv.aav(5, "SFMergeAllInfoAssembler", "handleItemLockResponse() Item " + String.valueOf(this.zbn.zac.fux[i]) + " was not found.");
                    this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_MERGE_COULD_NOT_BE_LOCKED;
                    this.zcn.aab(this);
                    return;
                }
                nhv.aav(5, "SFMergeAllInfoAssembler", "handleItemLockResponse() Received message from unknown inventory: " + String.valueOf(fvv2.aej()));
                nhv.aav(5, "SFMergeAllInfoAssembler", "handleItemLockResponse() ObjectAInventoryGUID=" + String.valueOf(this.zbn.zaa) + " ObjectBInventoryGUID=" + String.valueOf(this.zbn.zad));
                this.zcn.aab(this);
            }
            this.zbp = true;
            this.ach(this.zbn.zad, this.zbn.zaf.GUID);
        } else if (fvv2.aej().equals(this.zbn.zad) && this.zbn.zaf.odl == null) {
            if (!fvv2.aihv[0].equals(this.zbn.zaf.GUID)) {
                nhv.aav(5, "SFMergeAllInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectBItemGUID=" + String.valueOf(this.zbn.zaf.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
                return;
            }
            if (fvv2.osj == null) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_BE_MERGED_COULD_NOT_BE_LOCKED;
                this.zcn.aab(this);
                return;
            }
            assert (fvv2.osj.length == 1);
            assert (fvv2.osj[0] != null);
            this.zbn.zaf.odl = fvv2.osj[0];
            this.zcn.aaa(this);
        } else {
            nhv.aav(5, "SFMergeAllInfoAssembler", "handleItemLockResponse() Received message from unknown inventory: " + String.valueOf(fvv2.aej()));
            nhv.aav(5, "SFMergeAllInfoAssembler", "handleItemLockResponse() ObjectAInventoryGUID=" + String.valueOf(this.zbn.zaa) + " ObjectBInventoryGUID=" + String.valueOf(this.zbn.zad));
            this.zcn.aab(this);
        }
    }
}


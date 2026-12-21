// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class eln
extends cb {
    private bkl fqW = null;

    @Override
    public SFMessageBase a(boolean bl2) {
        assert (this.df != null);
        assert (this.df.efv != null);
        ard ard2 = (ard)this.MessageDelegator.a(11782, this.GUID, this.df.efv);
        ard2.j(this.df.bu);
        ard2.aXH = bl2;
        if (!bl2) {
            if (this.bG == null) {
                ard2.b(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                ard2.b(this.bG);
            }
        }
        return ard2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7965: {
                this.a((csc)sFMessageBase);
                break;
            }
            case 7972: {
                this.a((gou)sFMessageBase);
                break;
            }
            case 7998: {
                this.a((ehr)sFMessageBase);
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
        if (this.dg && this.fqW.cxG != null) {
            int n2 = this.fqW.cxG.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.a(this.fqW.aNO, this.fqW.cxG[i2]);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        dkh.c(5, "SFAddStartingWeaponInfoAssembler", "handleSystemMessageSendingErrorMessage() " + lpv2);
        switch (lpv2.lqO) {
            case 7964: 
            case 7971: 
            case 7997: {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
                this.de.b(this);
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(lpv2);
            }
        }
    }

    @Override
    protected void f() {
        this.fqW = (bkl)this.df.efw;
        this.f(this.fqW.aNO);
    }

    private void a(gou gou2) {
        if (gou2.hxc == null) {
            dkh.c(5, "SFAddStartingWeaponInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (gou2.eIf <= 0) {
            dkh.c(5, "SFAddStartingWeaponInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.fqW.hqy = gou2.eIf;
        this.t(this.fqW.aNO, this.fqW.cxE);
    }

    private void a(ehr ehr2) {
        if (ehr2.fmO) {
            this.a(this.fqW.aNO, new int[]{lft.las}, new int[]{(int)this.fqW.cxF}, true);
        } else {
            this.bG = !ehr2.lIc ? SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_STARTING_WEAPON_SLOT_COUNT_CHANGE_NOT_ALLOWED : SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_BUY_EXTRA_SLOTS;
            this.de.b(this);
        }
    }

    private void a(csc csc2) {
        if (csc2.ResourceTypes == null) {
            dkh.c(5, "SFAddStartingWeaponInfoAssembler", "handleQueryInfoResponse() ResourceTypes array is null.");
            return;
        }
        if (csc2.aMt == null) {
            dkh.c(5, "SFAddStartingWeaponInfoAssembler", "handleQueryInfoResponse() Quantities array is null.");
            return;
        }
        if (csc2.dYw) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD;
            this.de.b(this);
            return;
        }
        if (csc2.dYx == null) {
            dkh.c(5, "SFAddStartingWeaponInfoAssembler", "handleQueryInfoResponse() ResourceQueryInfos array is null.");
            return;
        }
        assert (csc2.dYx.length == 1);
        iup iup2 = csc2.dYx[0];
        if (iup2 == null) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD;
            this.de.b(this);
            return;
        }
        assert (iup2.apb() != null);
        assert (iup2.apb().length > 0);
        assert (iup2.bKv() != null);
        assert (iup2.apb().length == iup2.bKv().length);
        int n2 = iup2.eo();
        gkw[] gkwArray = iup2.apb();
        ajo[] ajoArray = iup2.bKv();
        ban[] banArray = new ban[iup2.apb().length];
        int n3 = iup2.apb().length;
        for (int i2 = 0; i2 < n3; ++i2) {
            banArray[i2] = new ban();
            banArray[i2].GUID = gkwArray[i2].GUID;
            banArray[i2].rZ = ajoArray[i2];
            banArray[i2].jW = n2 >= gkwArray[i2].jW ? gkwArray[i2].jW : n2;
            n2 -= banArray[i2].jW;
        }
        assert (n2 == 0);
        this.fqW.cxG = banArray;
        this.de.a(this);
    }

    private void t(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        fvw fvw2 = (fvw)this.MessageDelegator.a(7997, this.GUID, sFGUID);
        fvw2.jse = true;
        fvw2.cOj = 1;
        fvw2.cxE = n2;
        this.MessageDelegator.w(fvw2);
    }
}


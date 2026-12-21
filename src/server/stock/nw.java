// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class nw
extends cb {
    private igw HT = null;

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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.dg) {
            if (this.HT.cxG != null) {
                int n2 = this.HT.cxG.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    this.a(this.HT.aNO, this.HT.cxG[i2]);
                }
            }
            if (this.HT.iRZ != null && this.HT.iRZ.rZ != null) {
                this.a(this.HT.aNO, this.HT.iRZ);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        dkh.c(5, "SFChangeStartingWeaponInfoAssembler", "handleSystemMessageSendingErrorMessage() " + lpv2);
        switch (lpv2.lqO) {
            case 7964: 
            case 7971: {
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
        this.HT = (igw)this.df.efw;
        this.f(this.HT.aNO);
    }

    private void a(gou gou2) {
        if (gou2.hxc == null) {
            dkh.c(5, "SFChangeStartingWeaponInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (gou2.eIf <= 0) {
            dkh.c(5, "SFChangeStartingWeaponInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.HT.hqy = gou2.eIf;
        int[] nArray = new int[]{lft.las, this.HT.hnF};
        int[] nArray2 = new int[]{(int)this.HT.cxF, 1};
        this.a(this.HT.aNO, nArray, nArray2, true);
    }

    private void a(csc csc2) {
        if (csc2.ResourceTypes == null) {
            dkh.c(5, "SFChangeStartingWeaponInfoAssembler", "handleQueryInfoResponse() ResourceTypes array is null.");
            return;
        }
        if (csc2.aMt == null) {
            dkh.c(5, "SFChangeStartingWeaponInfoAssembler", "handleQueryInfoResponse() Quantities array is null.");
            return;
        }
        if (csc2.dYw) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD;
            this.de.b(this);
            return;
        }
        if (csc2.dYx == null) {
            dkh.c(5, "SFChangeStartingWeaponInfoAssembler", "handleQueryInfoResponse() ResourceQueryInfos array is null.");
            return;
        }
        assert (csc2.dYx.length == 2);
        iup iup2 = csc2.dYx[0];
        if (iup2 == null) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD;
            this.de.b(this);
            return;
        }
        iup iup3 = csc2.dYx[1];
        if (iup3 == null) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OLD_STARTING_WEAPON_NOT_AVAILABLE;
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
        this.HT.cxG = banArray;
        assert (iup3.apb() != null);
        assert (iup3.apb().length == 1);
        assert (iup3.bKv() != null);
        assert (iup3.apb().length == iup3.bKv().length);
        gkw gkw2 = iup3.apb()[0];
        lm lm2 = new lm();
        lm2.GUID = iup3.apb()[0].GUID;
        lm2.rZ = iup3.bKv()[0];
        this.HT.iRZ = lm2;
        this.de.a(this);
    }
}


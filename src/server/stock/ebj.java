// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ebj
extends bnh {
    public static final int cJl = 3;
    public static final int cJo = 4;
    private static final int cJp = 10;
    private igw HT = null;
    private boolean[] cJr = null;
    private int cJs = -1;
    private boolean cJt = false;
    private buk exc = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7946: {
                this.a((kvq)sFMessageBase);
                break;
            }
            case 9219: {
                this.a((aw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void vw() {
        ft ft2;
        int n2;
        ban[] banArray;
        int n3;
        assert (this.State != 2);
        if (hyk.iFV) {
            hyk.iFV = false;
        }
        if (this.cJs > 0) {
            n3 = 0;
            banArray = this.HT.cxG;
            n2 = banArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (i2 >= this.cJs) continue;
                n3 += banArray[i2].jW;
            }
            ft2 = new ft();
            ft2.ResourceType = lft.las;
            ft2.jW = n3;
            this.a(this.HT.aNO, ft2);
        }
        if (this.State >= 3) {
            n3 = 0;
            banArray = this.HT.cxG;
            n2 = banArray.length;
            for (int i3 = 0; i3 < n2; ++i3) {
                n3 += banArray[i3].jW;
            }
            ft2 = new ft();
            ft2.ResourceType = lft.las;
            ft2.jW = n3;
            this.a(this.HT.aNO, ft2);
        }
        if (this.State >= 4) {
            assert (this.exc != null);
            this.dv(this.exc.getGUID());
        }
        ban[] banArray2 = this.HT.cxG;
        int n4 = banArray2.length;
        for (int i4 = 0; i4 < n4; ++i4) {
            this.a(this.HT.aNO, (lm)banArray2[i4]);
        }
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        ban[] banArray = this.HT.cxG;
        int n2 = banArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a(this.HT.aNO, (lm)banArray[i2]);
        }
    }

    @Override
    protected void a(int n2, int n3, SFGUID sFGUID, SFGUID sFGUID2) {
        if (n3 == 7953) {
            dkh.c(5, "SFChangeStartingWeaponPerformer", "handleMessageSendingFailed() Decreasing of one or more currency items failed.");
            int n4 = n2 - 10;
            this.cJr[n4] = true;
            if (this.cJs < 0 && n4 > 0) {
                this.cJs = n4;
            }
            if (this.Ui()) {
                this.cFv.b(this, this.cFw);
            }
        } else if (n3 == 7996) {
            assert (this.State == 4);
            dkh.c(5, "SFChangeStartingWeaponPerformer", "handleMessageSendingFailed() Starting weapon could not be updated.");
            this.cFv.b(this, this.cFw);
        } else {
            super.a(n2, n3, sFGUID, sFGUID2);
        }
    }

    @Override
    protected void vy() {
        this.HT = (igw)this.cFw;
        ban[] banArray = this.HT.cxG;
        this.cJr = new boolean[banArray.length];
        int n2 = banArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a(this.HT.aNO, 10 + i2, banArray[i2], false);
        }
    }

    private buk g(SFGUID sFGUID, int n2) {
        cex cex2 = (cex)hsj.bvJ().pi(n2);
        assert (cex2 != null);
        int n3 = lft.Jm(n2);
        float f2 = lft.yb(n2);
        efr efr2 = new efr();
        efr2.setType(1104);
        efr2.cL((float)n3 * f2);
        buk buk2 = new buk();
        buk2.setGUID(sFGUID);
        buk2.S(n2);
        buk2.aa(n3);
        buk2.a(cex2.zr());
        buk2.c((dsy)efr2);
        return buk2;
    }

    private void a(aw aw2) {
        if (aw2.bt <= 0) {
            dkh.c(5, "SFChangeStartingWeaponPerformer", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (aw2.bs && aw2.TargetObjectGUID == null) {
            dkh.c(5, "SFChangeStartingWeaponPerformer", "handleFunctionCompletionResultMessage() TargeObjectGUID is null.");
            return;
        }
        if (!aw2.bs) {
            dkh.c(5, "SFChangeStartingWeaponPerformer", "handleFunctionCompletionResultMessage() Resource '" + this.HT.Ph() + "' could not be created.");
            this.cFv.b(this, this.cFw);
            return;
        }
        this.State = 4;
        this.exc = this.g(aw2.TargetObjectGUID, this.HT.cxE);
        if (hyk.iFV) {
            this.cFy = true;
        }
        this.m(this.exc);
    }

    private void a(kvq kvq2) {
        switch (kvq2.FO) {
            case 7: {
                if (kvq2.ac() == -1) {
                    dkh.c(5, "SFChangeStartingWeaponPerformer", "handleInventoryOperationReceiptMessage() MessageTag is invalid.");
                    return;
                }
                int n2 = kvq2.ac() - 10;
                this.cJr[n2] = true;
                if (!kvq2.fm) {
                    dkh.c(5, "SFChangeStartingWeaponPerformer", "handleInventoryOperationReceiptMessage() Quantity decrease failed for a currencyitem.");
                    dkh.c(5, "SFChangeStartingWeaponPerformer", "handleInventoryOperationReceiptMessage() " + this.HT.cxG[n2]);
                    this.cJt = true;
                }
                if (!this.Ui()) {
                    return;
                }
                if (this.cJt) {
                    this.cFv.b(this, this.cFw);
                    break;
                }
                this.State = 3;
                this.p(this.HT.aNO, this.HT.cxE);
                break;
            }
            case 17: {
                if (kvq2.fm) {
                    this.State = 2;
                    this.cFv.a(this, this.cFw);
                    break;
                }
                this.cFv.b(this, this.cFw);
                break;
            }
            default: {
                dkh.c(5, "SFChangeStartingWeaponPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
                return;
            }
        }
    }

    private boolean Ui() {
        int n2 = this.cJr.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.cJr[i2]) continue;
            return false;
        }
        return true;
    }

    private void p(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        mg mg2 = (mg)this.MessageDelegator.a(9243, this.GUID, sFGUID.getOSGUID());
        mg2.aYS = 8;
        mg2.bt = lmr.lnT;
        mg2.SourceObjectGUID = this.GUID;
        mg2.TargetObjectGUID = sFGUID;
        mg2.ResourceType = n2;
        this.MessageDelegator.w(mg2);
    }

    private void m(buk buk2) {
        assert (buk2 != null);
        eww eww2 = (eww)this.MessageDelegator.a(7996, this.GUID, this.HT.aNO);
        eww2.jse = true;
        eww2.RV = 2;
        eww2.GU = this.HT.GU;
        eww2.fGp = this.HT.iRZ.GUID;
        eww2.fGq = this.HT.iRZ.rZ;
        eww2.fGr = buk2;
        this.MessageDelegator.w(eww2);
    }
}


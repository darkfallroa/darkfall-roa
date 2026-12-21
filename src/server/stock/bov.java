// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bov
extends bnh {
    public static final int cJl = 3;
    public static final int cJm = 4;
    public static final int cJn = 5;
    public static final int cJo = 6;
    private static final int cJp = 10;
    private igz cJq = null;
    private boolean[] cJr = null;
    private int cJs = -1;
    private boolean cJt = false;
    private jzy cJu = null;
    private boolean[] cJv = null;
    private boolean cJw = false;
    private buk[] cJx = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7946: {
                this.a((kvq)sFMessageBase);
                break;
            }
            case 7954: {
                this.a((fad)sFMessageBase);
                break;
            }
            case 7994: {
                this.a((bpj)sFMessageBase);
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
            banArray = this.cJq.iSd;
            n2 = banArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (i2 >= this.cJs) continue;
                n3 += banArray[i2].jW;
            }
            ft2 = new ft();
            ft2.ResourceType = lft.las;
            ft2.jW = n3;
            this.a(this.cJq.cRL, ft2);
        }
        if (this.State >= 3) {
            n3 = 0;
            banArray = this.cJq.iSd;
            n2 = banArray.length;
            for (int i3 = 0; i3 < n2; ++i3) {
                n3 += banArray[i3].jW;
            }
            ft2 = new ft();
            ft2.ResourceType = lft.las;
            ft2.jW = n3;
            this.a(this.cJq.cRL, ft2);
        }
        if (this.State >= 6) {
            int n4 = this.cJx.length;
            for (n3 = 0; n3 < n4; ++n3) {
                if (this.cJx[n3] == null) continue;
                this.dv(this.cJx[n3].getGUID());
            }
        }
        this.a(this.cJq.cRI, this.cJq.iSb);
        this.a(this.cJq.cRI, this.cJq.iSc);
        ban[] banArray2 = this.cJq.iSd;
        int n5 = banArray2.length;
        for (int i4 = 0; i4 < n5; ++i4) {
            this.a(this.cJq.cRL, (lm)banArray2[i4]);
        }
    }

    @Override
    protected void vx() {
        assert (this.State == 2);
        this.a(this.cJq.cRI, this.cJq.iSb);
        this.a(this.cJq.cRI, this.cJq.iSc);
        ban[] banArray = this.cJq.iSd;
        int n2 = banArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a(this.cJq.cRL, (lm)banArray[i2]);
        }
    }

    @Override
    protected void a(int n2, int n3, SFGUID sFGUID, SFGUID sFGUID2) {
        if (n3 == 7953) {
            if (this.State == 1) {
                dkh.c(5, "SFSellToPlayerPerformer", "handleMessageSendingFailed() Decreasing of one or more of ObjectB's currency items failed.");
                int n4 = n2 - 10;
                this.cJr[n4] = true;
                if (this.cJs < 0 && n4 > 0) {
                    this.cJs = n4;
                }
                if (this.Ui()) {
                    this.cFv.b(this, this.cFw);
                }
            } else if (this.State == 4) {
                dkh.c(5, "SFSellToPlayerPerformer", "handleMessageSendingFailed() Retrieving the sold item from ObjectA failed.");
                this.cFv.b(this, this.cFw);
            }
        } else if (n3 == 7939) {
            assert (this.State == 3);
            dkh.c(5, "SFSellToPlayerPerformer", "handleMessageSendingFailed() Increasing ObjectA's currency item failed.");
            this.cFv.b(this, this.cFw);
        } else if (n3 == 7993) {
            assert (this.State == 5);
            dkh.c(5, "SFSellToPlayerPerformer", "handleMessageSendingFailed() Sold item could not be autostacked.");
            this.cFv.b(this, this.cFw);
        } else if (n3 == 7974) {
            assert (this.State == 6);
            dkh.c(5, "SFSellToPlayerPerformer", "handleMessageSendingFailed() Sold item could not be delivered.");
            this.cFv.b(this, this.cFw);
        } else {
            super.a(n2, n3, sFGUID, sFGUID2);
        }
    }

    @Override
    protected void vy() {
        this.cJq = (igz)this.cFw;
        ban[] banArray = this.cJq.iSd;
        this.cJr = new boolean[banArray.length];
        int n2 = banArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a(this.cJq.cRL, 10 + i2, banArray[i2], false);
        }
    }

    private buk g(SFGUID sFGUID, int n2) {
        cex cex2 = (cex)hsj.bvJ().pi(n2);
        assert (cex2 != null);
        int n3 = lft.Jm(n2);
        if (lft.Kr(n2)) {
            n3 *= this.cJq.iSb.jW;
        }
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
        if (aw2.bu == -1) {
            dkh.c(5, "SFSellToPlayerPerformer", "handleFunctionCompletionResultMessage() MessageTag is invalid.");
            return;
        }
        if (aw2.bt <= 0) {
            dkh.c(5, "SFSellToPlayerPerformer", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (aw2.bs && aw2.TargetObjectGUID == null) {
            dkh.c(5, "SFSellToPlayerPerformer", "handleFunctionCompletionResultMessage() TargeObjectGUID is null.");
            return;
        }
        int n2 = aw2.ac() - 10;
        this.cJv[n2] = aw2.bs;
        if (aw2.bs) {
            this.cJx[n2] = this.g(aw2.TargetObjectGUID, this.cJu.br());
        } else {
            dkh.c(5, "SFSellToPlayerPerformer", "handleFunctionCompletionResultMessage() Resource '" + this.cJu.getResourceName() + "' with index " + n2 + " could not be created.");
            this.cJw = true;
        }
        if (!this.Uj()) {
            return;
        }
        if (this.cJw) {
            this.cFv.b(this, this.cFw);
        } else {
            this.State = 6;
            if (hyk.iFV) {
                this.cFy = true;
            }
            ng[] ngArray = new ng[this.cJx.length];
            int n3 = ngArray.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                ngArray[i2] = new ng();
                ngArray[i2].GT = this.cJx[i2];
            }
            this.a(this.cJq.cRL, this.cJq.cRM, ngArray);
        }
    }

    private void a(kvq kvq2) {
        switch (kvq2.FO) {
            case 7: {
                if (this.State == 1) {
                    if (kvq2.ac() == -1) {
                        dkh.c(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() MessageTag is invalid.");
                        return;
                    }
                    int n2 = kvq2.ac() - 10;
                    this.cJr[n2] = true;
                    if (!kvq2.fm) {
                        dkh.c(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() Quantity decrease failed for a currencyitem.");
                        dkh.c(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() " + this.cJq.iSd[n2]);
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
                    this.a(this.cJq.cRI, this.cJq.iSc, (int)this.cJq.iSb.oM);
                    break;
                }
                if (kvq2.fm) break;
                dkh.c(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() Sold item could not be removed.");
                dkh.c(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() " + this.cJq.iSb);
                this.cFv.b(this, this.cFw);
                break;
            }
            case 15: {
                if (kvq2.fm) {
                    this.State = 4;
                    this.a(this.cJq.cRI, this.cJq.iSb, this.cJq.iSb.jW, true);
                    break;
                }
                dkh.c(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() Quantity of currencyitem " + this.cJq.iSc.GUID + " could not be changed.");
                dkh.c(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() " + this.cJq.iSc);
                this.cFv.b(this, this.cFw);
                break;
            }
            case 1: {
                if (kvq2.fm) {
                    this.State = 2;
                    this.cFv.a(this, this.cFw);
                    break;
                }
                this.cFv.b(this, this.cFw);
                break;
            }
            default: {
                dkh.c(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
                return;
            }
        }
    }

    private void a(bpj bpj2) {
        if (bpj2.cKw) {
            this.State = 2;
            this.cFv.a(this, this.cFw);
            return;
        }
        this.cJv = new boolean[1];
        this.cJx = new buk[1];
        int n2 = lft.Jm(this.cJu.br()) * this.cJq.iSb.jW;
        this.a(10, this.cJq.cRL, this.cJu.br(), n2);
    }

    private void a(fad fad2) {
        if (fad2.GT == null) {
            dkh.c(5, "SFSellToPlayerPerformer", "handleItemQuantityDecreaseResponse() ItemBase is null.");
            return;
        }
        this.State = 5;
        this.cJu = (jzy)fad2.GT;
        if (hyk.iFV) {
            this.cFy = true;
        }
        if (lft.Kr(this.cJu.br())) {
            int n2 = lft.Jm(this.cJu.br()) * this.cJq.iSb.jW;
            this.d(this.cJq.cRL, this.cJu.br(), n2);
        } else {
            this.cJv = new boolean[this.cJq.iSb.jW];
            this.cJx = new buk[this.cJq.iSb.jW];
            int n3 = this.cJv.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                this.a(10 + i2, this.cJq.cRL, this.cJu.br(), 1);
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

    private boolean Uj() {
        int n2 = this.cJv.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.cJv[i2]) continue;
            return false;
        }
        return true;
    }

    private void a(int n2, SFGUID sFGUID, int n3, int n4) {
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (n3 > 0);
        assert (n4 > 0);
        mg mg2 = (mg)this.MessageDelegator.a(9243, this.GUID, sFGUID.getOSGUID());
        mg2.bu = n2;
        mg2.aYS = 8;
        mg2.bt = lmr.lnT;
        mg2.SourceObjectGUID = this.GUID;
        mg2.TargetObjectGUID = this.cJq.cRL;
        mg2.ResourceType = n3;
        mg2.jW = n4;
        this.MessageDelegator.w(mg2);
    }
}


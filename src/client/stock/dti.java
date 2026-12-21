// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class dti
extends dtq {
    public static final int zdw = 3;
    public static final int zdx = 4;
    public static final int zdy = 5;
    public static final int zdz = 6;
    private static final int zea = 10;
    private drv zca = null;
    private boolean[] zcz = null;
    private int zda = -1;
    private boolean zdb = false;
    private cen zeb = null;
    private boolean[] zec = null;
    private boolean zed = false;
    private cdi[] nre = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            case 7954: {
                this.aaa((fvz)sFMessageBase);
                break;
            }
            case 7994: {
                this.aab((fwv)sFMessageBase);
                break;
            }
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void jnm() {
        ddr ddr2;
        int n;
        dse[] dseArray;
        int n2;
        assert (this.State != 2);
        if (drg.yzd) {
            drg.yzd = false;
        }
        if (this.zda > 0) {
            n2 = 0;
            dseArray = this.zca.zas;
            n = dseArray.length;
            for (int i = 0; i < n; ++i) {
                if (i >= this.zda) continue;
                n2 += dseArray[i].gjm;
            }
            ddr2 = new ddr();
            ddr2.ResourceType = SFResourceConstants.ukv;
            ddr2.gjm = n2;
            this.aaa(this.zca.zam, ddr2);
        }
        if (this.State >= 3) {
            n2 = 0;
            dseArray = this.zca.zas;
            n = dseArray.length;
            for (int i = 0; i < n; ++i) {
                n2 += dseArray[i].gjm;
            }
            ddr2 = new ddr();
            ddr2.ResourceType = SFResourceConstants.ukv;
            ddr2.gjm = n2;
            this.aaa(this.zca.zam, ddr2);
        }
        if (this.State >= 6) {
            int n3 = this.nre.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (this.nre[n2] == null) continue;
                this.bcv(this.nre[n2].getGUID());
            }
        }
        this.aab(this.zca.zaj, this.zca.zaq);
        this.aab(this.zca.zaj, this.zca.zar);
        dse[] dseArray2 = this.zca.zas;
        int n4 = dseArray2.length;
        for (int i = 0; i < n4; ++i) {
            this.aab(this.zca.zam, dseArray2[i]);
        }
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zca.zaj, this.zca.zaq);
        this.aab(this.zca.zaj, this.zca.zar);
        dse[] dseArray = this.zca.zas;
        int n = dseArray.length;
        for (int i = 0; i < n; ++i) {
            this.aab(this.zca.zam, dseArray[i]);
        }
    }

    @Override
    protected void aad(int n, int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        if (n2 == 7953) {
            if (this.State == 1) {
                nhv.aav(5, "SFSellToPlayerPerformer", "handleMessageSendingFailed() Decreasing of one or more of ObjectB's currency items failed.");
                int n3 = n - 10;
                this.zcz[n3] = true;
                if (this.zda < 0 && n3 > 0) {
                    this.zda = n3;
                }
                if (this.jnp()) {
                    this.zfb.aab(this, this.zfc);
                }
            } else if (this.State == 4) {
                nhv.aav(5, "SFSellToPlayerPerformer", "handleMessageSendingFailed() Retrieving the sold item from ObjectA failed.");
                this.zfb.aab(this, this.zfc);
            }
        } else if (n2 == 7939) {
            assert (this.State == 3);
            nhv.aav(5, "SFSellToPlayerPerformer", "handleMessageSendingFailed() Increasing ObjectA's currency item failed.");
            this.zfb.aab(this, this.zfc);
        } else if (n2 == 7993) {
            assert (this.State == 5);
            nhv.aav(5, "SFSellToPlayerPerformer", "handleMessageSendingFailed() Sold item could not be autostacked.");
            this.zfb.aab(this, this.zfc);
        } else if (n2 == 7974) {
            assert (this.State == 6);
            nhv.aav(5, "SFSellToPlayerPerformer", "handleMessageSendingFailed() Sold item could not be delivered.");
            this.zfb.aab(this, this.zfc);
        } else {
            super.aad(n, n2, sFGUID, sFGUID2);
        }
    }

    @Override
    protected void jno() {
        this.zca = (drv)this.zfc;
        dse[] dseArray = this.zca.zas;
        this.zcz = new boolean[dseArray.length];
        int n = dseArray.length;
        for (int i = 0; i < n; ++i) {
            this.aaa(this.zca.zam, 10 + i, dseArray[i], false);
        }
    }

    private cdi abf(SFGUID sFGUID, int n) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
        assert (njb2 != null);
        int n2 = SFResourceConstants.brr(n);
        if (SFResourceConstants.buv(n)) {
            n2 *= this.zca.zaq.gjm;
        }
        float f = SFResourceConstants.bcp(n);
        afu afu2 = new afu();
        afu2.setType(1104);
        afu2.aak((float)n2 * f);
        cdi cdi2 = new cdi();
        cdi2.ath(sFGUID);
        cdi2.aai(n);
        cdi2.akx(n2);
        cdi2.aac(njb2.fnn());
        cdi2.aag(afu2);
        return cdi2;
    }

    private void aaa(fnl fnl2) {
        if (fnl2.nhn == -1) {
            nhv.aav(5, "SFSellToPlayerPerformer", "handleFunctionCompletionResultMessage() MessageTag is invalid.");
            return;
        }
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFSellToPlayerPerformer", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (fnl2.ahuc && fnl2.TargetObjectGUID == null) {
            nhv.aav(5, "SFSellToPlayerPerformer", "handleFunctionCompletionResultMessage() TargeObjectGUID is null.");
            return;
        }
        int n = fnl2.hqo() - 10;
        this.zec[n] = fnl2.ahuc;
        if (fnl2.ahuc) {
            this.nre[n] = this.abf(fnl2.TargetObjectGUID, this.zeb.getResourceType());
        } else {
            nhv.aav(5, "SFSellToPlayerPerformer", "handleFunctionCompletionResultMessage() Resource '" + this.zeb.getResourceName() + "' with index " + n + " could not be created.");
            this.zed = true;
        }
        if (!this.jnq()) {
            return;
        }
        if (this.zed) {
            this.zfb.aab(this, this.zfc);
        } else {
            this.State = 6;
            if (drg.yzd) {
                this.zfe = true;
            }
            ceo[] ceoArray = new ceo[this.nre.length];
            int n2 = ceoArray.length;
            for (int i = 0; i < n2; ++i) {
                ceoArray[i] = new ceo();
                ceoArray[i].orf = this.nre[i];
            }
            this.aaa(this.zca.zam, this.zca.zan, ceoArray);
        }
    }

    private void aaa(fwl fwl2) {
        switch (fwl2.rjq) {
            case 7: {
                if (this.State == 1) {
                    if (fwl2.hqo() == -1) {
                        nhv.aav(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() MessageTag is invalid.");
                        return;
                    }
                    int n = fwl2.hqo() - 10;
                    this.zcz[n] = true;
                    if (!fwl2.agf) {
                        nhv.aav(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() Quantity decrease failed for a currencyitem.");
                        nhv.aav(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() " + String.valueOf(this.zca.zas[n]));
                        this.zdb = true;
                    }
                    if (!this.jnp()) {
                        return;
                    }
                    if (this.zdb) {
                        this.zfb.aab(this, this.zfc);
                        break;
                    }
                    this.State = 3;
                    this.aaa(this.zca.zaj, this.zca.zar, (int)this.zca.zaq.gpi);
                    break;
                }
                if (fwl2.agf) break;
                nhv.aav(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() Sold item could not be removed.");
                nhv.aav(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() " + String.valueOf(this.zca.zaq));
                this.zfb.aab(this, this.zfc);
                break;
            }
            case 15: {
                if (fwl2.agf) {
                    this.State = 4;
                    this.aaa(this.zca.zaj, this.zca.zaq, this.zca.zaq.gjm, true);
                    break;
                }
                nhv.aav(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() Quantity of currencyitem " + String.valueOf(this.zca.zar.GUID) + " could not be changed.");
                nhv.aav(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() " + String.valueOf(this.zca.zar));
                this.zfb.aab(this, this.zfc);
                break;
            }
            case 1: {
                if (fwl2.agf) {
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFSellToPlayerPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
                return;
            }
        }
    }

    private void aab(fwv fwv2) {
        if (fwv2.aikm) {
            this.State = 2;
            this.zfb.aaa(this, this.zfc);
            return;
        }
        this.zec = new boolean[1];
        this.nre = new cdi[1];
        int n = SFResourceConstants.brr(this.zeb.getResourceType()) * this.zca.zaq.gjm;
        this.aac(10, this.zca.zam, this.zeb.getResourceType(), n);
    }

    private void aaa(fvz fvz2) {
        if (fvz2.orf == null) {
            nhv.aav(5, "SFSellToPlayerPerformer", "handleItemQuantityDecreaseResponse() ItemBase is null.");
            return;
        }
        this.State = 5;
        this.zeb = (cen)fvz2.orf;
        if (drg.yzd) {
            this.zfe = true;
        }
        if (SFResourceConstants.buv(this.zeb.getResourceType())) {
            int n = SFResourceConstants.brr(this.zeb.getResourceType()) * this.zca.zaq.gjm;
            this.aah(this.zca.zam, this.zeb.getResourceType(), n);
        } else {
            this.zec = new boolean[this.zca.zaq.gjm];
            this.nre = new cdi[this.zca.zaq.gjm];
            int n = this.zec.length;
            for (int i = 0; i < n; ++i) {
                this.aac(10 + i, this.zca.zam, this.zeb.getResourceType(), 1);
            }
        }
    }

    private boolean jnp() {
        int n = this.zcz.length;
        for (int i = 0; i < n; ++i) {
            if (this.zcz[i]) continue;
            return false;
        }
        return true;
    }

    private boolean jnq() {
        int n = this.zec.length;
        for (int i = 0; i < n; ++i) {
            if (this.zec[i]) continue;
            return false;
        }
        return true;
    }

    private void aac(int n, SFGUID sFGUID, int n2, int n3) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (n3 > 0);
        fno fno2 = (fno)this.MessageDelegator.aap(9243, this.GUID, sFGUID.getOSGUID());
        fno2.nhn = n;
        fno2.ahvp = 8;
        fno2.hig = SFFunctionConstants.nio;
        fno2.SourceObjectGUID = this.GUID;
        fno2.TargetObjectGUID = this.zca.zam;
        fno2.ResourceType = n2;
        fno2.gjm = n3;
        this.MessageDelegator.abd(fno2);
    }
}


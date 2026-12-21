// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class dte
extends dtq {
    public static final int zdm = 3;
    public static final int zdn = 4;
    private static final int zdo = 10;
    private drs zbu = null;
    private boolean[] zcz = null;
    private int zda = -1;
    private boolean zdb = false;
    private cdi xkk = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7946: {
                this.aaa((fwl)sFMessageBase);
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
            dseArray = this.zbu.yzz;
            n = dseArray.length;
            for (int i = 0; i < n; ++i) {
                if (i >= this.zda) continue;
                n2 += dseArray[i].gjm;
            }
            ddr2 = new ddr();
            ddr2.ResourceType = SFResourceConstants.ukv;
            ddr2.gjm = n2;
            this.aaa(this.zbu.odg, ddr2);
        }
        if (this.State >= 3) {
            n2 = 0;
            dseArray = this.zbu.yzz;
            n = dseArray.length;
            for (int i = 0; i < n; ++i) {
                n2 += dseArray[i].gjm;
            }
            ddr2 = new ddr();
            ddr2.ResourceType = SFResourceConstants.ukv;
            ddr2.gjm = n2;
            this.aaa(this.zbu.odg, ddr2);
        }
        if (this.State >= 4) {
            assert (this.xkk != null);
            this.bcv(this.xkk.getGUID());
        }
        dse[] dseArray2 = this.zbu.yzz;
        int n3 = dseArray2.length;
        for (int i = 0; i < n3; ++i) {
            this.aab(this.zbu.odg, dseArray2[i]);
        }
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        dse[] dseArray = this.zbu.yzz;
        int n = dseArray.length;
        for (int i = 0; i < n; ++i) {
            this.aab(this.zbu.odg, dseArray[i]);
        }
    }

    @Override
    protected void aad(int n, int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        if (n2 == 7953) {
            nhv.aav(5, "SFChangeStartingWeaponPerformer", "handleMessageSendingFailed() Decreasing of one or more currency items failed.");
            int n3 = n - 10;
            this.zcz[n3] = true;
            if (this.zda < 0 && n3 > 0) {
                this.zda = n3;
            }
            if (this.jnp()) {
                this.zfb.aab(this, this.zfc);
            }
        } else if (n2 == 7996) {
            assert (this.State == 4);
            nhv.aav(5, "SFChangeStartingWeaponPerformer", "handleMessageSendingFailed() Starting weapon could not be updated.");
            this.zfb.aab(this, this.zfc);
        } else {
            super.aad(n, n2, sFGUID, sFGUID2);
        }
    }

    @Override
    protected void jno() {
        this.zbu = (drs)this.zfc;
        dse[] dseArray = this.zbu.yzz;
        this.zcz = new boolean[dseArray.length];
        int n = dseArray.length;
        for (int i = 0; i < n; ++i) {
            this.aaa(this.zbu.odg, 10 + i, dseArray[i], false);
        }
    }

    private cdi abf(SFGUID sFGUID, int n) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
        assert (njb2 != null);
        int n2 = SFResourceConstants.brr(n);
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
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFChangeStartingWeaponPerformer", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (fnl2.ahuc && fnl2.TargetObjectGUID == null) {
            nhv.aav(5, "SFChangeStartingWeaponPerformer", "handleFunctionCompletionResultMessage() TargeObjectGUID is null.");
            return;
        }
        if (!fnl2.ahuc) {
            nhv.aav(5, "SFChangeStartingWeaponPerformer", "handleFunctionCompletionResultMessage() Resource '" + this.zbu.jnc() + "' could not be created.");
            this.zfb.aab(this, this.zfc);
            return;
        }
        this.State = 4;
        this.xkk = this.abf(fnl2.TargetObjectGUID, this.zbu.yzx);
        if (drg.yzd) {
            this.zfe = true;
        }
        this.aco(this.xkk);
    }

    private void aaa(fwl fwl2) {
        switch (fwl2.rjq) {
            case 7: {
                if (fwl2.hqo() == -1) {
                    nhv.aav(5, "SFChangeStartingWeaponPerformer", "handleInventoryOperationReceiptMessage() MessageTag is invalid.");
                    return;
                }
                int n = fwl2.hqo() - 10;
                this.zcz[n] = true;
                if (!fwl2.agf) {
                    nhv.aav(5, "SFChangeStartingWeaponPerformer", "handleInventoryOperationReceiptMessage() Quantity decrease failed for a currencyitem.");
                    nhv.aav(5, "SFChangeStartingWeaponPerformer", "handleInventoryOperationReceiptMessage() " + String.valueOf(this.zbu.yzz[n]));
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
                this.aco(this.zbu.odg, this.zbu.yzx);
                break;
            }
            case 17: {
                if (fwl2.agf) {
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFChangeStartingWeaponPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
                return;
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

    private void aco(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        assert (n > 0);
        fno fno2 = (fno)this.MessageDelegator.aap(9243, this.GUID, sFGUID.getOSGUID());
        fno2.ahvp = 8;
        fno2.hig = SFFunctionConstants.nio;
        fno2.SourceObjectGUID = this.GUID;
        fno2.TargetObjectGUID = sFGUID;
        fno2.ResourceType = n;
        this.MessageDelegator.abd(fno2);
    }

    private void aco(cdi cdi2) {
        assert (cdi2 != null);
        fxn fxn2 = (fxn)this.MessageDelegator.aap(7996, this.GUID, this.zbu.odg);
        fxn2.acom = true;
        fxn2.afnn = 2;
        fxn2.ork = this.zbu.ork;
        fxn2.ailv = this.zbu.zai.GUID;
        fxn2.ailw = this.zbu.zai.odl;
        fxn2.ailx = cdi2;
        this.MessageDelegator.abd(fxn2);
    }
}

